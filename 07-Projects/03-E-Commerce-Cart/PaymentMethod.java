// =============================================================
// Project 03 · E-Commerce Cart
// PaymentMethod.java: the abstract parent of every way to pay
// (card, bKash, cash on delivery)
// =============================================================

// abstract: "a payment method" on its own is just an idea, so nobody can
// write new PaymentMethod(). Only the concrete children can be created.
// We use an abstract CLASS (not an interface) because the children SHARE
// some real code: checkAmount() and isDigits() below.
public abstract class PaymentMethod {

    // Every child MUST say what it is called...
    public abstract String getName();

    // ...and HOW it takes the money. Returns a short confirmation line,
    // or throws PaymentFailedException if the payment is refused.
    public abstract String pay(double amount) throws PaymentFailedException;

    // true = the money is taken right now (card, bKash).
    // Cash on Delivery overrides this to return false.
    public boolean isPrepaid() {
        return true;
    }

    // Shared rule for all children: you cannot pay zero or a negative amount
    protected void checkAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than 0.");
        }
    }

    // Shared helper: true if text has exactly 'length' characters, all digits.
    // Used by CardPayment (16 digits) and BkashPayment (11 digits).
    protected static boolean isDigits(String text, int length) {
        if (text == null || text.length() != length) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PaymentMethod.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PaymentMethod
 *
 *  That is NOT a bug. PaymentMethod is an abstract class with no
 *  main(). Main.java (section 7) and Practice.java (checkout) use it,
 *  so run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PaymentMethod একটা abstract ক্লাস, এতে
 *  main() নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  PaymentMethod prints NOTHING itself. In section 7 one loop calls
 *  getName() and isPrepaid() through a PaymentMethod variable, and
 *  each child answers in its own way:
 *     bKash 017*****678         (pay now)
 *     Card **** **** **** 1111  (pay now)
 *     Cash on Delivery          (pay at the door)
 *  isDigits() (a shared helper here) rejects the 10-digit number:
 *     [ERROR] A bKash number must have 11 digits and start with 01.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The same call, method.getName(), gives three different answers:
 *     Java runs the version of the REAL object (polymorphism).
 *     বাংলায়: একই কল, তিনটা আলাদা উত্তর: Java আসল অবজেক্টের মেথড চালায়।
 *
 *  2. isPrepaid() returns true here. Only CashOnDelivery overrides it,
 *     so only it says "(pay at the door)".
 *     বাংলায়: isPrepaid() এখানে true; শুধু CashOnDelivery এটা override
 *     করে false দেয়।
 *
 *  3. PaymentMethod is abstract.  new PaymentMethod()  gives:
 *         error: PaymentMethod is abstract; cannot be instantiated
 *     বাংলায়: abstract ক্লাসের অবজেক্ট বানানো যায় না।
 */
