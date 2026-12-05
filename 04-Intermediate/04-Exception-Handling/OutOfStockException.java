// =============================================================
// OutOfStockException.java (used by Practice.java, Example 3)
// A CHECKED exception for an online shop: the caller must decide
// what to do (show a message, suggest a smaller quantity, ...).
// =============================================================

public class OutOfStockException extends Exception {

    // Every exception class is Serializable; this version number stops
    // javac/VS Code from warning about it. You can ignore it for now.
    private static final long serialVersionUID = 1L;

    private final int available;   // how many items are actually left

    public OutOfStockException(String message, int available) {
        super(message);
        this.available = available;
    }

    public int getAvailable() {
        return available;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java OutOfStockException.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: OutOfStockException
 *
 *  That is NOT a bug. This is an exception class with no main() method.
 *  Practice.java uses it (Example 3), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। এটা একটা exception class, এতে main() নেই।
 *  Practice.java (Example 3) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING. When monitor.buy(3) fails, it carries
 *  the message and available = 2, and Practice prints:
 *     Out of stock: Only 2 Monitor(s) left, but 3 were ordered (you can order up to 2)
 *  "Only 2 Monitor(s) left, but 3 were ordered" is getMessage();
 *  the last "2" is getAvailable().
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. It extends Exception, so it is CHECKED: buy() must say
 *     "throws OutOfStockException", and callers must catch it.
 *     বাংলায়: এটা Exception-কে extend করে, তাই checked; buy()-তে throws
 *     লিখতে হয়, আর caller-কে catch করতে হয়।
 *
 *  2. The extra field available lets the shop say "you can order up to
 *     2", which a plain message could not give as a number.
 *     বাংলায়: available ফিল্ডের কারণে দোকান সংখ্যা দিয়ে বলতে পারে কতগুলো
 *     অর্ডার করা যাবে।
 *
 *  3. serialVersionUID only keeps  javac -Xlint:all  quiet. Without it:
 *         warning: [serial] serializable class OutOfStockException has no definition of serialVersionUID
 *     বাংলায়: serialVersionUID শুধু warning বন্ধ রাখে; আউটপুটে এর কোনো
 *     প্রভাব নেই।
 */
