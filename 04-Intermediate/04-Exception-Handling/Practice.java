// =============================================================
// Topic 04-04: Exception Handling (more practice examples)
// Uses: Student.java, InvalidMarksException.java, Product.java,
//       OutOfStockException.java, InvalidPostException.java,
//       ChatConnection.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    private static final int MAX_POST_LENGTH = 40;   // for Example 4

    public static void main(String[] args) {

        // ---------- Example 1: Common built-in exceptions ----------
        // Each problem is caught, so the program keeps going.
        System.out.println("=== Example 1: Built-in exceptions ===");
        int[] marks = {78, 85, 91};

        try {
            System.out.println("Fourth student's marks: " + marks[3]);   // only indexes 0..2 exist
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        int totalMarks = 0;
        int studentCount = 0;
        try {
            int average = totalMarks / studentCount;                     // whole-number division by zero
            System.out.println("Average: " + average);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }

        String idText = "2024A";
        try {
            int id = Integer.parseInt(idText);                           // "A" is not a digit
            System.out.println("ID: " + id);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        }

        String nickname = null;                                          // no String object at all
        try {
            System.out.println("Nickname length: " + nickname.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: nickname is null, so it has no length()");
        }
        System.out.println();

        // ---------- Example 2: Student management (custom UNCHECKED exception) ----------
        // The teacher typed two impossible marks. setMarks() refuses them.
        System.out.println("=== Example 2: Entering marks ===");
        String[] names = {"Nusrat", "Arif", "Mitu"};
        int[] enteredMarks = {88, 105, -5};
        for (int i = 0; i < names.length; i++) {
            Student student = new Student(names[i]);
            try {
                student.setMarks(enteredMarks[i]);
                System.out.println(student.getName() + ": " + student.getMarks() + " saved");
            } catch (InvalidMarksException e) {
                System.out.println("Rejected -> " + e.getMessage());
            }
        }
        System.out.println();

        // ---------- Example 3: E-commerce cart (CHECKED exception, multiple catch, finally) ----------
        System.out.println("=== Example 3: Online shop orders ===");
        Product keyboard = new Product("Keyboard", 1500.0, 5);
        Product monitor = new Product("Monitor", 18000.0, 2);

        Product[] orderedProducts = {keyboard, monitor, keyboard};
        int[] orderedQuantities = {2, 3, 0};
        for (int i = 0; i < orderedProducts.length; i++) {
            Product product = orderedProducts[i];
            int quantity = orderedQuantities[i];
            try {
                double cost = product.buy(quantity);
                System.out.println("Bought " + quantity + " x " + product.getName() + " = " + cost);
            } catch (OutOfStockException e) {
                System.out.println("Out of stock: " + e.getMessage()
                        + " (you can order up to " + e.getAvailable() + ")");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid order: " + e.getMessage());
            } finally {
                System.out.println("  " + product.getName() + " stock now: " + product.getStock());
            }
        }
        System.out.println();

        // ---------- Example 4: Social media (an exception travels up the call stack) ----------
        // validatePost() THROWS, publishPost() passes it on, main() CATCHES it.
        System.out.println("=== Example 4: Publishing posts ===");
        String[] posts = {
            "Learning exceptions today!",
            "   ",
            "This post is far too long for our tiny demo app."
        };
        for (int i = 0; i < posts.length; i++) {
            try {
                publishPost("Rafi", posts[i]);
            } catch (InvalidPostException e) {
                System.out.println("  main: could not publish: " + e.getMessage());
            }
        }
        System.out.println();

        // ---------- Example 5: try-with-resources ----------
        // ChatConnection implements AutoCloseable, so Java closes it for us,
        // even when an exception happens inside the try block.
        System.out.println("=== Example 5: try-with-resources ===");
        try (ChatConnection chat = new ChatConnection("Mitu")) {
            chat.send("Hi everyone!");
            chat.send("Is the lab test on Sunday?");
        }                                            // chat.close() runs here automatically

        try (ChatConnection chat = new ChatConnection("Arif")) {
            chat.send("Hello!");
            chat.send("   ");                        // throws IllegalArgumentException
            chat.send("This is never sent.");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
    }

    // Level 2: does NOT handle the problem, just declares it with "throws"
    private static void publishPost(String author, String text) throws InvalidPostException {
        System.out.println("  publishPost: checking " + author + "'s post...");
        validatePost(text);                          // may throw
        System.out.println("  publishPost: published -> " + author + ": " + text);   // skipped if it throws
    }

    // Level 3: finds the problem and THROWS the exception
    private static void validatePost(String text) throws InvalidPostException {
        if (text.isBlank()) {
            throw new InvalidPostException("A post cannot be empty.");
        }
        if (text.length() > MAX_POST_LENGTH) {
            throw new InvalidPostException("A post can have at most " + MAX_POST_LENGTH
                    + " characters, but this one has " + text.length() + ".");
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Built-in exceptions ===
 *     ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
 *     ArithmeticException: / by zero
 *     NumberFormatException: For input string: "2024A"
 *     NullPointerException: nickname is null, so it has no length()
 *
 *     === Example 2: Entering marks ===
 *     Nusrat: 88 saved
 *     Rejected -> Marks for Arif must be between 0 and 100, but got 105
 *     Rejected -> Marks for Mitu must be between 0 and 100, but got -5
 *
 *     === Example 3: Online shop orders ===
 *     Bought 2 x Keyboard = 3000.0
 *       Keyboard stock now: 3
 *     Out of stock: Only 2 Monitor(s) left, but 3 were ordered (you can order up to 2)
 *       Monitor stock now: 2
 *     Invalid order: Quantity must be at least 1, but was 0
 *       Keyboard stock now: 3
 *
 *     === Example 4: Publishing posts ===
 *       publishPost: checking Rafi's post...
 *       publishPost: published -> Rafi: Learning exceptions today!
 *       publishPost: checking Rafi's post...
 *       main: could not publish: A post cannot be empty.
 *       publishPost: checking Rafi's post...
 *       main: could not publish: A post can have at most 40 characters, but this one has 48.
 *
 *     === Example 5: try-with-resources ===
 *       [open]  Chat connection for Mitu
 *       Mitu says: Hi everyone!
 *       Mitu says: Is the lab test on Sunday?
 *       [close] Chat connection for Mitu closed
 *       [open]  Chat connection for Arif
 *       Arif says: Hello!
 *       [close] Chat connection for Arif closed
 *       Caught: Cannot send an empty message.
 *
 *  (All of this is normal output. Nothing goes to stderr and there is
 *  no stack trace, because every exception is caught.)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: the lines "Fourth student's marks: ...", "Average: ..."
 *     and "ID: ..." never appear: each statement threw before it could
 *     print. The text after the colon is e.getMessage(), written by
 *     Java: "Index 3 out of bounds for length 3", "/ by zero",
 *     'For input string: "2024A"'.
 *     বাংলায়: Example 1-এ "Fourth student's marks", "Average", "ID" লাইন
 *     কখনো ছাপা হয় না, কারণ ছাপার আগেই exception হয়েছে। কোলনের পরের
 *     লেখাটা Java-র নিজের e.getMessage()।
 *
 *  2. The NullPointerException line does not use e.getMessage(); it
 *     prints its own sentence. With "java Practice.java" the real
 *     message would be:
 *         Cannot invoke "String.length()" because "<local5>" is null
 *     (Java did not keep the variable's name here, so it says
 *     "<local5>" instead of "nickname".) Also: only WHOLE-number
 *     division by zero throws; with doubles, 0.0 / 0 gives NaN and no
 *     exception.
 *     বাংলায়: NullPointerException লাইনে e.getMessage() ব্যবহার না করে
 *     নিজের বাক্য ছাপা হয়েছে। আর মনে রেখো: শুধু int-কে 0 দিয়ে ভাগ করলে
 *     ArithmeticException হয়; double হলে exception হয় না, ফল আসে NaN।
 *
 *  3. Example 2: the try/catch is INSIDE the loop, so after Arif is
 *     rejected the loop goes on to Mitu. Only Nusrat's 88 is saved.
 *     বাংলায়: try/catch লুপের ভেতরে, তাই Arif বাতিল হওয়ার পরেও লুপ Mitu-তে
 *     যায়। শুধু Nusrat-এর 88 সংরক্ষণ হয়।
 *
 *  4. Example 3: "stock now" appears after EVERY order because it is in
 *     finally. The stock only drops when buy() succeeds: Keyboard
 *     5 - 2 = 3, and it is still 3 after the failed order of 0.
 *     বাংলায়: "stock now" প্রতিটি অর্ডারের পরে আসে, কারণ এটা finally-তে।
 *     কেনা সফল হলেই শুধু স্টক কমে (5 - 2 = 3)।
 *
 *  5. Example 4: for each post you see "checking" first. Then either
 *     publishPost prints "published", or the exception travels up and
 *     main prints "could not publish". The long post has 48 characters,
 *     more than MAX_POST_LENGTH (40).
 *     বাংলায়: প্রতিটি পোস্টে আগে "checking" আসে। তারপর হয় "published",
 *     নয়তো exception main পর্যন্ত গিয়ে "could not publish" ছাপে। লম্বা
 *     পোস্টে 48টা অক্ষর, সীমা 40।
 *
 *  6. Example 5: "[close] Chat connection for Arif closed" comes BEFORE
 *     "Caught: ...". try-with-resources closes the resource first, then
 *     runs catch. "This is never sent." never appears.
 *     বাংলায়: Example 5-এ "[close]" লাইনটা "Caught:"-এর আগে আসে;
 *     try-with-resources আগে resource বন্ধ করে, তারপর catch চালায়।
 */
