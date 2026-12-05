// =============================================================
// Payment.java (used by Practice.java, Example 5)
// The parent class of a payment system. The service fee rule is
// a FINAL method: every kind of payment must use the same rule.
// =============================================================

public class Payment {

    public static final double FEE_RATE = 0.02;   // 2% service fee

    private final double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    // NOT final: a child class may override this
    public String getMethodName() {
        return "Cash";
    }

    // final: no child class can change how the fee is calculated
    public final double calculateServiceFee() {
        return amount * FEE_RATE;
    }

    public void printReceipt() {
        System.out.println(getMethodName() + " | Amount: " + amount
                + " | Fee: " + calculateServiceFee());
    }

    public double getAmount() {
        return amount;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Payment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Payment
 *
 *  That is NOT a bug. Payment is a blueprint with no main() method.
 *  Practice.java uses it (Example 5), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Payment একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java (Example 5) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 5 of  java Practice.java)
 * =====================================================================
 *
 *  payments[0].printReceipt()  (a plain Payment of 1000.0) prints:
 *     Cash | Amount: 1000.0 | Fee: 20.0
 *  payments[1].printReceipt()  (a CardPayment of 2500.0) prints:
 *     Card ending 4321 | Amount: 2500.0 | Fee: 50.0
 *
 *  calculateServiceFee() and getMethodName() print nothing; they return
 *  values that printReceipt() puts into the line. The last line of the
 *  example, "Fee rate for every payment: 0.02", is printed by Practice
 *  using the constant Payment.FEE_RATE.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The SAME printReceipt() code prints "Cash" for one object and
 *     "Card ending 4321" for the other. getMethodName() is NOT final,
 *     so CardPayment overrides it, and Java calls the version that
 *     belongs to the real object.
 *     বাংলায়: একই printReceipt() কোড একবার "Cash" আর একবার
 *     "Card ending 4321" ছাপে। getMethodName() final নয়, তাই
 *     CardPayment এটা override করেছে, আর Java আসল অবজেক্টের ভার্সনটাই
 *     চালায়।
 *
 *  2. calculateServiceFee() IS final, so every payment uses the same 2%
 *     rule: 1000.0 * 0.02 = 20.0 and 2500.0 * 0.02 = 50.0. A child that
 *     tries to override it does not compile (the real error is shown in
 *     CardPayment.java).
 *     বাংলায়: calculateServiceFee() final, তাই সব পেমেন্টে একই 2% নিয়ম।
 *     কোনো child class এটা override করতে চাইলে compile error হয়
 *     (CardPayment.java-তে আসল error দেখানো আছে)।
 *
 *  3. FEE_RATE is "static final": one shared constant. It prints as
 *     "0.02", exactly as written.
 *     বাংলায়: FEE_RATE হলো static final, মানে সবার জন্য একটাই স্থির মান;
 *     যেমন লেখা তেমনই "0.02" ছাপা হয়।
 */
