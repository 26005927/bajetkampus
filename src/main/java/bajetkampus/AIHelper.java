package bajetkampus;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Handles reading AI settings, sending prompts to the AI service,
 * extracting the reply from JSON without external libraries, and logging replies.
 */
public class AIHelper {

    public static String CONFIG_FILE = "config.txt";
    public static String LOG_FILE = "ai_log.txt";

    /**
     * Reads one setting value (e.g. AI_API_KEY) from config.txt.
     * Returns null if the file or setting is not found.
     */
    public static String readConfig(String name) {
        try {
            Scanner in = new Scanner(new File(CONFIG_FILE));
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.startsWith(name + "=")) {
                    in.close();
                    return line.substring(name.length() + 1).trim();
                }
            }
            in.close();
        } catch (FileNotFoundException ex) {
            // no config.txt - handled by the caller
        }
        return null;
    }

    /**
     * Escapes special characters so text can safely sit inside a JSON string.
     */
    public static String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "")
                .replace("\t", "\\t");
    }

    /**
     * Builds a chat-completions JSON request body by hand.
     */
    public static String buildRequestJson(String model, String prompt) {
        return "{\"model\":\"" + escapeJson(model) + "\","
                + "\"messages\":[{\"role\":\"user\",\"content\":\""
                + escapeJson(prompt) + "\"}],"
                + "\"max_tokens\":300}";
    }

    /**
     * Extracts the assistant's reply text from the "content" field in a JSON response.
     */
    public static String extractContent(String json) {
        if (json == null) {
            return null;
        }
        int key = json.indexOf("\"content\"");
        if (key < 0) {
            return null;
        }
        int colon = json.indexOf(':', key);
        if (colon < 0) {
            return null;
        }
        int i = colon + 1;
        while (i < json.length() && Character.isWhitespace(json.charAt(i))) {
            i++; // skip spaces after the colon
        }
        if (i >= json.length() || json.charAt(i) != '"') {
            return null; // e.g. "content": null
        }
        i++; // step past the opening quote

        StringBuilder reply = new StringBuilder();
        while (i < json.length()) {
            char c = json.charAt(i);
            if (c == '"') {
                return reply.toString(); // closing quote: done
            }
            if (c == '\\' && i + 1 < json.length()) {
                char next = json.charAt(i + 1);
                if (next == 'n') {
                    reply.append('\n');
                } else if (next == 't') {
                    reply.append('\t');
                } else if (next == 'r') {
                    // ignore
                } else if (next == 'u' && i + 5 < json.length()) {
                    reply.append((char) Integer.parseInt(json.substring(i + 2, i + 6), 16));
                    i += 4;
                } else {
                    reply.append(next); // \" \\ \/
                }
                i += 2;
            } else {
                reply.append(c);
                i++;
            }
        }
        return null; // no closing quote: broken JSON
    }

    /**
     * Sends a prompt to the configured AI endpoint and returns the reply.
     * Throws AIServiceException if config is missing, offline, or the reply is unreadable.
     */
    public static String ask(String prompt) throws AIServiceException {
        String key = readConfig("AI_API_KEY");
        String url = readConfig("AI_API_URL");
        String model = readConfig("AI_MODEL");

        if (key == null || key.isEmpty() || key.startsWith("PASTE")) {
            throw new AIServiceException("No API key found in config.txt.");
        }
        if (url == null || url.isEmpty() || model == null || model.isEmpty()) {
            throw new AIServiceException("AI_API_URL or AI_MODEL is missing in config.txt.");
        }

        try {
            HttpURLConnection con = (HttpURLConnection) URI.create(url).toURL().openConnection();
            con.setRequestMethod("POST");
            con.setConnectTimeout(5000); // give up after 5 s if there is no internet
            con.setReadTimeout(20000);   // wait at most 20 s for the answer
            con.setDoOutput(true);
            con.setRequestProperty("Content-Type", "application/json");
            con.setRequestProperty("Authorization", "Bearer " + key);

            OutputStream out = con.getOutputStream();
            out.write(buildRequestJson(model, prompt).getBytes(StandardCharsets.UTF_8));
            out.close();

            int status = con.getResponseCode();
            if (status != 200) {
                throw new AIServiceException("The AI server answered with error code "
                        + status + ". Check the key, URL and model in config.txt.");
            }

            String reply = extractContent(readAll(con.getInputStream()));
            if (reply == null || reply.trim().isEmpty()) {
                throw new AIServiceException("The AI reply could not be read.");
            }

            reply = reply.trim();
            logReply(prompt, reply);
            return reply;
        } catch (IOException | IllegalArgumentException ex) {
            throw new AIServiceException("Cannot reach the AI service ("
                    + ex.getClass().getSimpleName() + "). Check your internet connection.");
        }
    }

    /**
     * Reads all text from an InputStream as UTF-8.
     */
    private static String readAll(InputStream stream) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }
        return sb.toString();
    }

    /**
     * Appends one timestamped line to ai_log.txt for each successful AI reply.
     */
    public static void logReply(String prompt, String reply) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        try {
            PrintWriter out = new PrintWriter(new FileWriter(LOG_FILE, true));
            out.println("[" + time + "] PROMPT: " + prompt.replace("\n", " / ")
                    + " | REPLY: " + reply.replace("\n", " / "));
            out.close();
        } catch (IOException ex) {
            System.out.println("Warning: could not write " + LOG_FILE); // logging must never stop the app
        }
    }
}
