// =============================================================
// BankAccount: abstract product for Practice.java (Example 2).
// A product can be an abstract class instead of an interface.
// =============================================================

public abstract class BankAccount {

    private String holder;
    private double balance;

    // protected: only subclasses (and classes in this folder) call it
    protected BankAccount(String holder, double balance) {
        this.holder = holder;
        this.balance = balance;
    }

    public abstract String getType();

    public abstract double getYearlyInterestRate();   // 0.06 means 6%

    public void printSummary() {
        double interest = balance * getYearlyInterestRate();
        System.out.println(getType() + " account of " + holder
                + " | balance " + String.format("%.2f", balance)
                + " | interest per year " + String.format("%.2f", interest));
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java BankAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: BankAccount
 *
 *  That is NOT a bug. BankAccount is an abstract class with no main()
 *  method. Practice.java uses it (Example 2), so run that instead
 *  (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BankAccount একটা abstract ক্লাস, এতে
 *  main() নেই। Practice.java (Example 2) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  rahim.printSummary()  prints:
 *     Savings account of Rahim Uddin | balance 20000.00 | interest per year 1200.00
 *  karim.printSummary()  prints:
 *     Current account of Karim Traders | balance 150000.00 | interest per year 0.00
 *
 *  The words "Savings" / "Current" and the rates 0.06 / 0.0 are not in
 *  this file: they come from getType() and getYearlyInterestRate() in
 *  SavingsAccount and CurrentAccount.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. An abstract class cannot be created with "new":
 *         new BankAccount("Rahim Uddin", 20000.0)
 *     gives
 *         error: BankAccount is abstract; cannot be instantiated
 *     The real objects are SavingsAccount and CurrentAccount, made by
 *     AccountFactory.
 *     বাংলায়: abstract ক্লাস new দিয়ে বানানো যায় না, লিখলে ওপরের error
 *     আসে। আসল অবজেক্ট হলো SavingsAccount আর CurrentAccount, যেগুলো
 *     AccountFactory বানায়।
 *
 *  2. printSummary() is written ONCE, here, but it calls the abstract
 *     methods getType() and getYearlyInterestRate(). Java runs the
 *     version of the REAL object, so one line says "Savings" and the
 *     other "Current". interest = balance x rate:
 *     20000 x 0.06 = 1200.00 and 150000 x 0.0 = 0.00.
 *     বাংলায়: printSummary() একবারই লেখা, কিন্তু এর ভেতরে abstract
 *     মেথডগুলো আসল অবজেক্টের ভার্সন অনুযায়ী চলে; তাই একবার "Savings",
 *     একবার "Current"। সুদ = ব্যালান্স x হার।
 *
 *  3. String.format("%.2f", ...) is why the balance shows 20000.00, not
 *     20000.0.
 *     বাংলায়: %.2f-এর কারণে ব্যালান্স 20000.0 না দেখিয়ে 20000.00
 *     দেখায়।
 */
