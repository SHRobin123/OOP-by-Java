// =============================================================
// CardPayment.java (used by Practice.java, Example 5)
// A child of Payment. It may override getMethodName(), but NOT
// the final method calculateServiceFee().
// =============================================================

public class CardPayment extends Payment {

    private final String lastFourDigits;

    public CardPayment(double amount, String lastFourDigits) {
        super(amount);
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public String getMethodName() {           // allowed: the parent's method is not final
        return "Card ending " + lastFourDigits;
    }

    // NOT allowed (compile error if you remove the comment marks):
    // @Override
    // public double calculateServiceFee() {
    //     return 0.0;
    // }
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
 *  That is NOT a bug. CardPayment is a blueprint with no main() method.
 *  Practice.java uses it (Example 5), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CardPayment একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java (Example 5) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 5 of  java Practice.java)
 * =====================================================================
 *
 *  CardPayment has no println of its own. The line comes from
 *  printReceipt(), which it INHERITS from Payment:
 *
 *  payments[1].printReceipt()  (new CardPayment(2500.0, "4321")) prints:
 *     Card ending 4321 | Amount: 2500.0 | Fee: 50.0
 *
 *  "Card ending 4321" is the value returned by THIS class's
 *  getMethodName(). "Amount: 2500.0 | Fee: 50.0" comes from Payment's
 *  code: 2500.0 * 0.02 = 50.0.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. printReceipt() is written in Payment, but it calls
 *     getMethodName(). The object is a CardPayment, so Java runs the
 *     CHILD's version and prints "Card ending 4321" instead of "Cash".
 *     This is overriding + polymorphism.
 *     বাংলায়: printReceipt() Payment-এ লেখা, কিন্তু এটা getMethodName()
 *     ডাকে। অবজেক্টটা CardPayment, তাই Java child-এর ভার্সন চালায়, আর
 *     "Cash"-এর বদলে "Card ending 4321" ছাপা হয়।
 *
 *  2. If you remove the // marks at the bottom of the class, so that it
 *     overrides the final method calculateServiceFee(), you get:
 *         error: calculateServiceFee() in CardPayment cannot override calculateServiceFee() in Payment
 *           overridden method is final
 *     That is why the card fee is still 2% (50.0), not 0.0.
 *     বাংলায়: নিচের // সরিয়ে final মেথড calculateServiceFee() override
 *     করতে চাইলে ওপরের compile error আসে। তাই কার্ডের ফি-ও সেই 2%
 *     (50.0) থাকে, 0.0 হয় না।
 *
 *  3. super(amount) sends 2500.0 up to Payment's constructor. The amount
 *     is stored in Payment's private final field, which is why the
 *     parent's code can print it.
 *     বাংলায়: super(amount) দিয়ে 2500.0 Payment-এর কনস্ট্রাক্টরে যায়।
 *     amount রাখা থাকে Payment-এর private final ফিল্ডে, তাই parent-এর
 *     কোড সেটা ছাপতে পারে।
 */
