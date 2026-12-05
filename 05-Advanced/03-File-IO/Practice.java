// =============================================================
// Topic 03 (Advanced): File I/O (more practice examples)
//
// Creates (in the folder you run from) and, at the end, DELETES:
//   bank-log.txt, receipt.txt, posts.txt, marks.txt, settings.txt
// Change KEEP_FILES to true if you want to open them afterwards.
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Practice {

    static final boolean KEEP_FILES = false;   // true = don't delete the files at the end

    public static void main(String[] args) {
        try {
            bankLog();
            receipt();
            socialMediaPosts();
            marksWithBadLines();
            appSettings();
        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        }
        cleanUp();
    }

    // ---------- Example 1: Bank transaction log (BufferedWriter, append mode) ----------
    static void bankLog() throws IOException {
        System.out.println("=== Example 1: Bank Transaction Log ===");

        // Start a fresh log (overwrite mode), so every run gives the same output
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("bank-log.txt"))) {
            writer.write("DEPOSIT,5000.0");
            writer.newLine();
        }

        // Later transactions are APPENDED: true = add to the end, keep old lines
        appendTransaction("WITHDRAW", 1200.0);
        appendTransaction("DEPOSIT", 750.5);
        appendTransaction("WITHDRAW", 300.0);

        // Read the log and work out the balance
        double balance = 0;
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("bank-log.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                double amount = Double.parseDouble(parts[1]);
                if (parts[0].equals("DEPOSIT")) {
                    balance = balance + amount;
                } else {
                    balance = balance - amount;
                }
                count++;
                System.out.println("  " + parts[0] + " " + amount);
            }
        }
        System.out.println("Transactions: " + count + ", balance: " + balance);
        System.out.println();
    }

    static void appendTransaction(String type, double amount) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("bank-log.txt", true))) {
            writer.write(type + "," + amount);
            writer.newLine();
        }
    }

    // ---------- Example 2: E-commerce receipt (PrintWriter.printf, Files.readAllLines) ----------
    static void receipt() throws IOException {
        System.out.println("=== Example 2: Shop Receipt ===");

        String[] items = {"Wireless Mouse", "USB Cable", "Keyboard"};
        int[] quantities = {1, 3, 1};
        double[] prices = {850.0, 250.0, 1500.0};

        // PrintWriter has println and printf, just like System.out
        try (PrintWriter out = new PrintWriter(new FileWriter("receipt.txt"))) {
            double total = 0;
            out.println("ORDER #1001");
            for (int i = 0; i < items.length; i++) {
                double lineTotal = quantities[i] * prices[i];
                // %-15s = text, left-aligned in 15 spaces; %8.2f = number with 2 decimals
                out.printf("%-15s x%d %8.2f%n", items[i], quantities[i], lineTotal);
                total = total + lineTotal;
            }
            out.printf("%-18s %8.2f%n", "TOTAL", total);
        }

        // java.nio.file.Files reads the WHOLE file into a List<String> in one call
        List<String> lines = Files.readAllLines(Path.of("receipt.txt"));
        for (String line : lines) {
            System.out.println("  " + line);
        }
        System.out.println("(receipt.txt has " + lines.size() + " lines)");
        System.out.println();
    }

    // ---------- Example 3: Social media posts (Files.writeString, APPEND) ----------
    static void socialMediaPosts() throws IOException {
        System.out.println("=== Example 3: Saved Posts (java.nio.file.Files) ===");
        Path file = Path.of("posts.txt");

        // writeString creates the file, or replaces everything in it
        Files.writeString(file, "Learning #java file handling today!\n");

        // With APPEND, the text is added to the end instead
        Files.writeString(file, "Exam tomorrow, wish me luck\n", StandardOpenOption.APPEND);
        Files.writeString(file, "Finished my #java project: a student manager\n", StandardOpenOption.APPEND);

        System.out.println("posts.txt exists? " + Files.exists(file));

        List<String> posts = Files.readAllLines(file);
        int javaPosts = 0;
        for (String post : posts) {
            if (post.contains("#java")) {
                javaPosts++;
            }
        }
        System.out.println("Posts saved      : " + posts.size());
        System.out.println("Posts with #java : " + javaPosts);
        System.out.println("Latest post      : " + posts.get(posts.size() - 1));
        System.out.println();
    }

    // ---------- Example 4: Handling bad data and missing files ----------
    static void marksWithBadLines() throws IOException {
        System.out.println("=== Example 4: Bad Lines and Missing Files ===");

        // A file typed by a human: one line has a mistake
        Files.writeString(Path.of("marks.txt"), "Rahim,78\nKarim,abc\nSumi,91\n");

        int total = 0;
        int good = 0;
        for (String line : Files.readAllLines(Path.of("marks.txt"))) {
            String[] parts = line.split(",");
            try {
                int mark = Integer.parseInt(parts[1]);   // "abc" -> NumberFormatException
                total = total + mark;
                good++;
            } catch (NumberFormatException e) {
                System.out.println("Skipped bad line: \"" + line + "\"");
            }
        }
        System.out.println("Valid marks: " + good + ", total: " + total);

        // Files.readAllLines on a missing file throws NoSuchFileException
        // (a subclass of IOException). We catch it so the program continues.
        try {
            Files.readAllLines(Path.of("missing-file.txt"));
        } catch (NoSuchFileException e) {
            System.out.println("NoSuchFileException: " + e.getMessage());
        }
        System.out.println();
    }

    // ---------- Example 5: Real software: an app settings file (key=value) ----------
    static void appSettings() throws IOException {
        System.out.println("=== Example 5: App Settings ===");

        try (PrintWriter out = new PrintWriter(new FileWriter("settings.txt"))) {
            out.println("# Settings for MyShop app");      // a comment line
            out.println("theme=dark");
            out.println("language=bn");
            out.println();                                  // an empty line
            out.println("notifications=on");
        }

        // LinkedHashMap keeps the settings in the order they appear in the file
        Map<String, String> settings = new LinkedHashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("settings.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank() || line.startsWith("#")) {
                    continue;                               // skip empty lines and comments
                }
                String[] parts = line.split("=");
                settings.put(parts[0], parts[1]);
            }
        }
        for (Map.Entry<String, String> entry : settings.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("Language setting: " + settings.get("language"));
        System.out.println();
    }

    // ---------- Clean up: delete the practice files ----------
    static void cleanUp() {
        if (KEEP_FILES) {
            System.out.println("KEEP_FILES is true: the practice files were kept.");
            return;
        }
        String[] names = {"bank-log.txt", "receipt.txt", "posts.txt", "marks.txt", "settings.txt"};
        int deleted = 0;
        for (String name : names) {
            try {
                if (Files.deleteIfExists(Path.of(name))) {   // true if a file was deleted
                    deleted++;
                }
            } catch (IOException e) {
                System.out.println("Could not delete " + name);
            }
        }
        System.out.println("Cleaned up " + deleted + " practice files.");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Bank Transaction Log ===
 *       DEPOSIT 5000.0
 *       WITHDRAW 1200.0
 *       DEPOSIT 750.5
 *       WITHDRAW 300.0
 *     Transactions: 4, balance: 4250.5
 *
 *     === Example 2: Shop Receipt ===
 *       ORDER #1001
 *       Wireless Mouse  x1   850.00
 *       USB Cable       x3   750.00
 *       Keyboard        x1  1500.00
 *       TOTAL               3100.00
 *     (receipt.txt has 5 lines)
 *
 *     === Example 3: Saved Posts (java.nio.file.Files) ===
 *     posts.txt exists? true
 *     Posts saved      : 3
 *     Posts with #java : 2
 *     Latest post      : Finished my #java project: a student manager
 *
 *     === Example 4: Bad Lines and Missing Files ===
 *     Skipped bad line: "Karim,abc"
 *     Valid marks: 2, total: 169
 *     NoSuchFileException: missing-file.txt
 *
 *     === Example 5: App Settings ===
 *       theme -> dark
 *       language -> bn
 *       notifications -> on
 *     Language setting: bn
 *
 *     Cleaned up 5 practice files.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. FILES: the program creates five files in the folder you run it
 *     FROM: bank-log.txt, receipt.txt, posts.txt, marks.txt and
 *     settings.txt. At the end cleanUp() deletes all five, which is the
 *     last line "Cleaned up 5 practice files." So after the run your
 *     folder looks the same as before.
 *     বাংলায়: প্রোগ্রামটি ৫টা ফাইল তৈরি করে, আর শেষে cleanUp() সবগুলো
 *     মুছে দেয়। তাই চালানোর পরে ফোল্ডারে নতুন কোনো ফাইল থাকে না।
 *
 *  2. SECOND RUN: exactly the same output. Every example starts by
 *     OVERWRITING its file (new FileWriter(...) without true, or
 *     Files.writeString(...) without APPEND), so old lines never pile up.
 *     With KEEP_FILES = true the five files stay, and the last line
 *     becomes:
 *         KEEP_FILES is true: the practice files were kept.
 *     Running it again then still prints the same examples, for the
 *     same overwrite reason.
 *     বাংলায়: প্রতিটি উদাহরণ শুরুতেই ফাইলটা নতুন করে লেখে (overwrite),
 *     তাই যতবার চালাও একই আউটপুট। KEEP_FILES = true করলে ফাইলগুলো থেকে
 *     যায়, আর শেষ লাইনটা ওপরের মতো বদলে যায়।
 *
 *  3. Example 1: one overwrite, then three APPENDS (true), so the log
 *     has 4 lines. Balance = 5000.0 - 1200.0 + 750.5 - 300.0 = 4250.5.
 *     The amounts print as 5000.0 because Double.parseDouble() turns the
 *     text into a double.
 *     বাংলায়: প্রথমবার overwrite, তারপর ৩ বার append, তাই ৪টা লেনদেন।
 *     ব্যালান্স 4250.5।
 *
 *  4. Example 2: %-15s pads the name with spaces to 15 characters (text
 *     on the left), and %8.2f prints the number with 2 decimals in 8
 *     characters (number on the right). "TOTAL" uses %-18s so its number
 *     starts in the same column as the others. printf follows your
 *     computer's language setting: here (English) it prints 850.00; with
 *     a Bangla setting (bn-BD) Java prints Bengali digits (৮৫০.০০).
 *     বাংলায়: %-15s নামটাকে ১৫ ঘরে বামে রাখে, %8.2f সংখ্যাটাকে ৮ ঘরে
 *     ডানে, ২ দশমিকে। তাই কলামগুলো সোজা দাঁড়ায়। কম্পিউটারের ভাষা
 *     বাংলা হলে printf বাংলা অঙ্কে ছাপতে পারে।
 *
 *  5. Example 4: Integer.parseInt("abc") throws NumberFormatException.
 *     The try/catch is INSIDE the loop, so only that one line is skipped
 *     and the loop goes on: 78 + 91 = 169 from 2 valid lines. For the
 *     missing file, NoSuchFileException's message is only the file name
 *     "missing-file.txt" (Main.java's FileNotFoundException message also
 *     adds "(No such file or directory)").
 *     বাংলায়: try/catch লুপের ভেতরে, তাই শুধু খারাপ লাইনটা বাদ যায়,
 *     বাকি লাইন চলতে থাকে। NoSuchFileException-এর message শুধু ফাইলের
 *     নাম।
 *
 *  6. Example 5: the "#" comment line and the empty line are skipped by
 *     continue. A LinkedHashMap keeps the file's order (theme, language,
 *     notifications); a plain HashMap would not promise any order.
 *     বাংলায়: # দিয়ে শুরু লাইন আর ফাঁকা লাইন continue দিয়ে বাদ যায়।
 *     LinkedHashMap ফাইলের ক্রমই ধরে রাখে, HashMap সেটা নিশ্চিত করে না।
 */
