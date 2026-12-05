// =============================================================
// AccountFactory: a factory WITH PARAMETERS and RULES
// (Practice.java, Example 2).
// The bank's opening rules live here, in ONE place, instead of
// being repeated in every branch's code.
// =============================================================

public class AccountFactory {

    private static final double MIN_SAVINGS_DEPOSIT = 500.0;
    private static final double MIN_CURRENT_DEPOSIT = 5000.0;

    private AccountFactory() {
    }

    public static BankAccount open(String type, String holder, double firstDeposit) {
        switch (type.trim().toUpperCase()) {
            case "SAVINGS":
                checkMinimum(firstDeposit, MIN_SAVINGS_DEPOSIT, "savings");
                return new SavingsAccount(holder, firstDeposit);
            case "CURRENT":
                checkMinimum(firstDeposit, MIN_CURRENT_DEPOSIT, "current");
                return new CurrentAccount(holder, firstDeposit);
            default:
                throw new IllegalArgumentException("Unknown account type: " + type);
        }
    }

    // A private helper: the factory can validate before it creates
    private static void checkMinimum(double deposit, double minimum, String typeName) {
        if (deposit < minimum) {
            throw new IllegalArgumentException("A " + typeName + " account needs at least "
                    + String.format("%.2f", minimum) + " Tk to open");
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java AccountFactory.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: AccountFactory
 *
 *  That is NOT a bug. AccountFactory has no main() method. Practice.java
 *  uses it (Example 2), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। AccountFactory-তে main() নেই।
 *  Practice.java (Example 2) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING. open(...) either RETURNS a new account or
 *  THROWS an exception:
 *     open("SAVINGS", "Rahim Uddin", 20000.0)     returns a SavingsAccount
 *     open("current", "Karim Traders", 150000.0)  returns a CurrentAccount
 *     open("SAVINGS", "Sabbir Ahmed", 200.0)      throws; Practice prints:
 *        Rejected: A savings account needs at least 500.00 Tk to open
 *     open("CRYPTO", "Sabbir Ahmed", 9000.0)      throws; Practice prints:
 *        Rejected: Unknown account type: CRYPTO
 *
 *  The two "... account of ..." lines are printed later by
 *  printSummary() in BankAccount.java.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. checkMinimum() runs BEFORE "new", so a refused request never
 *     creates an account. The bank's rules (500 and 5000 Tk) live in
 *     this ONE place. "500.00" comes from String.format("%.2f", 500.0).
 *     বাংলায়: checkMinimum() চলে new-এর আগে, তাই নিয়ম না মানলে
 *     অ্যাকাউন্ট তৈরিই হয় না। ব্যাংকের নিয়ম (500 আর 5000 টাকা) এক
 *     জায়গাতেই লেখা। %.2f-এর কারণে 500.00 ছাপা হয়।
 *
 *  2. "current" (small letters) works because of trim().toUpperCase().
 *     This old-style switch needs no break: each case ends with return
 *     or throw, which leaves the method at once.
 *     বাংলায়: ছোট হাতের "current"-ও কাজ করে, কারণ আগে
 *     trim().toUpperCase() হয়। প্রতিটি case return বা throw দিয়ে শেষ
 *     হয়, তাই break লাগে না।
 *
 *  3. The constructor is private, so  new AccountFactory()  gives:
 *         error: AccountFactory() has private access in AccountFactory
 *     You never need a factory object: call AccountFactory.open(...)
 *     on the class itself.
 *     বাংলায়: কনস্ট্রাক্টর private, তাই new AccountFactory() লিখলে
 *     ওপরের error আসে। factory-র অবজেক্ট লাগে না; সরাসরি
 *     AccountFactory.open(...) কল করো।
 */
