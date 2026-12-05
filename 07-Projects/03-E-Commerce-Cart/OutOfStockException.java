// =============================================================
// Project 03 · E-Commerce Cart
// OutOfStockException.java: thrown when a customer wants more
// units than the shop has in stock
// =============================================================

// "extends Exception" makes this a CHECKED exception: the compiler forces
// every caller to either catch it or declare "throws OutOfStockException".
// That is what we want: running out of stock is a normal business event
// that the shop MUST handle (show a message, suggest a smaller quantity).
public class OutOfStockException extends Exception {

    // Every Exception is Serializable; this version number just keeps
    // the compiler's -Xlint warning quiet. You can ignore it for now.
    private static final long serialVersionUID = 1L;

    private final String productName;
    private final int requested;    // how many the customer wanted
    private final int available;    // how many the shop actually has

    public OutOfStockException(String productName, int requested, int available) {
        // super(...) stores the message that getMessage() will return
        super(String.format("Not enough stock for %s: requested %d, available %d.",
                productName, requested, available));
        this.productName = productName;
        this.requested = requested;
        this.available = available;
    }

    public String getProductName() {
        return productName;
    }

    public int getRequested() {
        return requested;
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
 *  That is NOT a bug. This is an exception class with no main(). Cart,
 *  Product and Shop throw it; Main.java and Practice.java catch it.
 *  Run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। এটা একটা exception ক্লাস, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces
 * =====================================================================
 *
 *  It prints NOTHING itself. The constructor builds the message, and the
 *  catch block prints e.getMessage() after "[ERROR] ".
 *
 *  java Main.java, section 4 (3 watches, only 2 in stock):
 *     [ERROR] Not enough stock for Smart Watch: requested 3, available 2.
 *  e.getAvailable() returns 2, used in the next line:
 *             You can add at most 2.
 *  java Main.java, section 10 (checkout after Karim took the last 2):
 *     [ERROR] Sadia's checkout: Not enough stock for Smart Watch: requested 1, available 0.
 *  java Practice.java, option 4 with P103 and 3:
 *     [ERROR] Not enough stock for Smart Watch: requested 3, available 2.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The extra fields (productName, requested, available) let the
 *     catch block give helpful advice, like "You can add at most 2."
 *     বাংলায়: অতিরিক্ত ফিল্ডগুলোর কারণে catch ব্লক কাজের পরামর্শ দিতে
 *     পারে, যেমন "You can add at most 2."।
 *
 *  2. It extends Exception, so it is CHECKED. Calling cart.addItem(...)
 *     without try/catch gives:
 *         error: unreported exception OutOfStockException; must be caught or declared to be thrown
 *     বাংলায়: এটা checked exception, তাই try/catch ছাড়া addItem() কল
 *     করলে কম্পাইল হয় না।
 */
