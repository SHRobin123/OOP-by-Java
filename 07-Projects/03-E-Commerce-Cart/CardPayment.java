// =============================================================
// Project 03 · E-Commerce Cart
// CardPayment.java: pay with a debit/credit card (16 digits)
// =============================================================

public class CardPayment extends PaymentMethod {

    private final String holderName;
    private final String cardNumber;   // kept private; only the MASKED form is ever printed

    public CardPayment(String holderName, String cardNumber) {
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Card holder name cannot be empty.");
        }
        // People type "4111 1111 1111 1111" or "4111-1111-...": remove spaces and dashes first
        String digits = (cardNumber == null) ? "" : cardNumber.replace(" ", "").replace("-", "");
        if (!isDigits(digits, 16)) {
            throw new IllegalArgumentException("Card number must have exactly 16 digits.");
        }
        this.holderName = holderName.trim();
        this.cardNumber = digits;
    }

    // "**** **** **** 1111": show only the last 4 digits, like real receipts
    public String getMaskedNumber() {
        return "**** **** **** " + cardNumber.substring(12);
    }

    @Override
    public String getName() {
        return "Card " + getMaskedNumber();
    }

    // No "throws PaymentFailedException" here: in this demo a valid card always
    // succeeds. An overriding method may throw FEWER checked exceptions than the parent.
    @Override
    public String pay(double amount) {
        checkAmount(amount);
        return String.format("Tk %,.2f charged to %s's card %s.", amount, holderName, getMaskedNumber());
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CardPayment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CardPayment
 *
 *  That is NOT a bug. CardPayment is a blueprint with no main().
 *  Main.java (sections 7 and 9) and Practice.java (payment method 1)
 *  use it, so run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CardPayment একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  CardPayment prints NOTHING itself. It returns Strings:
 *
 *  getName(), section 7:
 *     Card **** **** **** 1111  (pay now)
 *  getName() after a successful checkout, section 9:
 *     [OK] Paid with Card **** **** **** 1111.
 *  pay(14450.0) returns the note on Robin's receipt:
 *       Note     :  Tk 14,450.00 charged to Sabbir Hossain Robin's card **** **** **** 1111.
 *  java Practice.java (name Rahim Uddin, total 5,050):
 *       Note     :  Tk 5,050.00 charged to Rahim Uddin's card **** **** **** 1111.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Spaces and dashes are removed first, so "4111 1111 1111 1111"
 *     counts as 16 digits. Only the last 4 digits are ever printed.
 *     বাংলায়: আগে স্পেস আর ড্যাশ সরানো হয়, তাই স্পেসসহ লিখলেও ১৬ অঙ্ক
 *     ধরা হয়। শুধু শেষ ৪টা অঙ্ক দেখানো হয়।
 *
 *  2. pay() here has no "throws PaymentFailedException": an overriding
 *     method may throw FEWER checked exceptions than the parent. With a
 *     CardPayment variable, p.pay(10) needs no try/catch; through a
 *     PaymentMethod variable it does:
 *         error: unreported exception PaymentFailedException; must be caught or declared to be thrown
 *     বাংলায়: override করা মেথড parent-এর চেয়ে কম checked exception
 *     দিতে পারে। CardPayment টাইপে try/catch লাগে না, PaymentMethod
 *     টাইপে লাগে।
 *
 *  3. In this demo a valid card always succeeds. That is why it is the
 *     LAST method Main tries in section 9.
 *     বাংলায়: এই ডেমোতে কার্ড সবসময় সফল, তাই সেকশন ৯-এ এটা সবার শেষে
 *     চেষ্টা করা হয়।
 */
