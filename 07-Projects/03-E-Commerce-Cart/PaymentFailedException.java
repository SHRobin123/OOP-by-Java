// =============================================================
// Project 03 · E-Commerce Cart
// PaymentFailedException.java: thrown when a payment method
// refuses to pay (low wallet balance, amount over a limit, ...)
// =============================================================

// Also a CHECKED exception: checkout code must decide what to do
// when a payment fails (for example, ask for another payment method).
public class PaymentFailedException extends Exception {

    // Every Exception is Serializable; this version number just keeps
    // the compiler's -Xlint warning quiet. You can ignore it for now.
    private static final long serialVersionUID = 1L;

    public PaymentFailedException(String message) {
        super(message);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PaymentFailedException.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PaymentFailedException
 *
 *  That is NOT a bug. This is an exception class with no main(). The
 *  payment classes throw it; Main.java and Practice.java catch it. Run
 *  one of them instead (from this folder):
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
 *  It prints NOTHING itself. It only carries the message that the
 *  payment class wrote.
 *
 *  java Main.java, section 9, thrown by CashOnDelivery.pay():
 *     [ERROR] Cash on Delivery: Only orders up to Tk 10,000.00 can be paid in cash. Please pay by card or bKash.
 *  java Main.java, section 9, thrown by BkashPayment.pay():
 *     [ERROR] bKash 017*****678: bKash balance too low: need Tk 14,450.00, wallet has Tk 1,584.00.
 *  java Practice.java, the failed bKash checkout:
 *     [ERROR] Payment failed: bKash balance too low: need Tk 5,050.00, wallet has Tk 5,000.00. Your cart is unchanged.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The constructor just passes the text to super(message). Each
 *     payment class writes its own reason; the catch block adds the
 *     parts around it ("[ERROR] Payment failed: ", " Your cart is
 *     unchanged.").
 *     বাংলায়: এই ক্লাস শুধু message বহন করে; কারণটা লেখে payment ক্লাস,
 *     আর আশেপাশের লেখা যোগ করে catch ব্লক।
 *
 *  2. After each failure Main prints "Saree stock is still 3, cart still
 *     has 3 items." Shop.checkout() takes the payment BEFORE it reduces
 *     the stock or clears the cart, so a failed payment changes nothing.
 *     বাংলায়: পেমেন্ট সফল হওয়ার আগে স্টক বা কার্ট বদলায় না, তাই ব্যর্থ
 *     পেমেন্টে কিছুই বদলায় না।
 *
 *  3. It is CHECKED: calling pay() through a PaymentMethod variable
 *     without try/catch gives:
 *         error: unreported exception PaymentFailedException; must be caught or declared to be thrown
 *     বাংলায়: এটা checked exception, তাই try/catch লাগবেই।
 */
