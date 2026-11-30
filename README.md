# BajetKampus — Team Jom Kira

Weekly budget tracker for UM students (Track 8, Fintech & Personal Finance; SDG 12 food-waste tracking).
Java 17+, NetBeans, Swing. Package `bajetkampus`.

## Open and run in NetBeans
1. Unzip this folder somewhere simple, e.g. `Documents/BajetKampus`.
2. NetBeans: **File > Open Project**, choose the `BajetKampus` folder (it has a Maven `pom.xml`, shown with a small "m" icon).
3. The first build needs internet once (NetBeans downloads Maven's build tools).
4. **Run > Run Project** (F6). In the Output window type `1` for the text menu or `2` for the window.
   You can type into the NetBeans Output window like a console.
5. To run the automatic checks: right-click `SelfTest.java` > **Run File**.

**If the Maven project will not open or build:** make a new project with **File > New Project > Java with Ant >
Java Application**, name it `BajetKampus`, untick "Create Main Class", then copy the `bajetkampus` folder from
`src/main/java/` into the new project's `src` folder. Put `config_example.txt` in the project folder.

## AI setup (for the evaluator)
The app works without any AI key: the "AI tips" option then shows a clear message and offline tips.
To enable real AI tips:
1. Copy `config_example.txt` to a new file named `config.txt` in the project folder (next to `pom.xml`).
2. Replace the three values with your provider's API key, chat-completions URL and model name.
3. Run the app and choose "Get AI spending tips". Every reply shown is saved in `ai_log.txt`.

`config.txt` is listed in `.gitignore` and is **not** included in the submission.

## Files the app creates
`budget.txt`, `expenses.txt` (rewritten on save), `summary.txt` (weekly reports, appended), `ai_log.txt` (AI replies).
Formats are documented in `CLASS_CONTRACT.md`, section 5.
