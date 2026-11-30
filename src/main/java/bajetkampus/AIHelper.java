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
 * AIHelper - the ONLY class that talks to the AI service.
 * Owner: P3 (AI Feature)
 *
 * Rules from the brief:
 *  - every AI request goes through ask(String prompt)
 *  - uses java.net.HttpURLConnection
 *  - JSON is built and read with String methods (indexOf, substring) - no libraries
 *  - the API key is read from config.txt, never written in the code
 *  - any problem throws AIServiceException
 *  - every reply shown to the user is saved in ai_log.txt
 *
 * config.txt (in the project folder, NOT shared, NOT on GitHub) has three lines:
 *   AI_API_KEY=your-real-key
 *   AI_API_URL=https://.../chat/completions
 *   AI_MODEL=the-model-name
 */
public class AIHelper {

    // Not final, so SelfTest can point them at test files.
    public static String CONFIG_FILE = "config.txt";
    public static String LOG_FILE = "ai_log.txt";

    /**
     * Reads one setting from config.txt, e.g. readConfig("AI_MODEL").
     * @return the value after the = sign, or null if the file or the setting is missing
     */
    public static String readConfig(String name) {
        // TODO P3.1: open CONFIG_FILE with Scanner, find the line starting with name + "=", return the text after =
        return null;
    }

    /**
     * Makes text safe to put inside JSON quotes: \ becomes \\, " becomes \", new lines become \n.
     */
    public static String escapeJson(String text) {
        // TODO P3.2: use replace(...) for backslash FIRST, then quote, new line, carriage return and tab
        return text;
    }

    /**
     * Builds the request body in the common "chat completions" format.
     */
    public static String buildRequestJson(String model, String prompt) {
        // TODO P3.2: join the JSON text shown in the guide, passing model and prompt through escapeJson
        return "{}";
    }

    /**
     * Finds the reply text inside the server's JSON answer, using indexOf and charAt only.
     * Looks for the first "content":"..." and decodes \n, \", \\ and \\uXXXX.
     * @return the reply, or null if no text reply was found
     */
    public static String extractContent(String json) {
        // TODO P3.3: find "content", skip to the opening quote, copy characters until the closing quote, decoding escapes
        return null;
    }

    /**
     * Sends the prompt to the AI and returns its reply.
     * @throws AIServiceException if config.txt or the key is missing, the internet is down,
     *         the server returns an error, or the reply cannot be read
     */
    public static String ask(String prompt) throws AIServiceException {
        // TODO P3.4: read the 3 settings, POST with HttpURLConnection, check the status, extract the reply, log it
        throw new AIServiceException("TODO: AIHelper.ask is not written yet.");
    }

    /** Reads everything from a stream into one String (already written for you). */
    private static String readAll(InputStream stream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
        StringBuilder text = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            text.append(line).append('\n');
        }
        reader.close();
        return text.toString();
    }

    /**
     * Appends one line to ai_log.txt:
     * [2026-12-08 14:03] PROMPT: ... | REPLY: ...
     * New lines are turned into " / " so each entry stays on one line.
     */
    public static void logReply(String prompt, String reply) {
        // TODO P3.4: open new FileWriter(LOG_FILE, true), print timestamp + prompt + reply on one line
    }
}
