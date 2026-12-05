// =============================================================
// Project 01 · Bank Management System
// CurrentAccount.java: a business account with an overdraft limit
// =============================================================

// CurrentAccount IS-A Account. Shops and companies use it for daily
// payments, so it allows an OVERDRAFT: the balance may go below zero,
// down to a limit the bank agrees to. It earns no interest, so it does
// NOT implement InterestBearing.
public class CurrentAccount extends Account {

    public static final double DEFAULT_OVERDRAFT_LIMIT = 10000.0;
    public static final double MAX_OVERDRAFT_LIMIT = 100000.0;

    private double overdraftLimit;   // not final: the bank may change it, through the setter

    public CurrentAccount(String holderName, double openingDeposit) {
        super(holderName, openingDeposit, 0);   // no minimum deposit to open
        this.overdraftLimit = DEFAULT_OVERDRAFT_LIMIT;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // A setter WITH validation: the only way to change the limit
    public void setOverdraftLimit(double overdraftLimit) {
        if (!Double.isFinite(overdraftLimit) || overdraftLimit < 0
                || overdraftLimit > MAX_OVERDRAFT_LIMIT) {
            throw new IllegalArgumentException(String.format(
                    "Overdraft limit must be between Tk 0.00 and Tk %,.2f.", MAX_OVERDRAFT_LIMIT));
        }
        this.overdraftLimit = overdraftLimit;
    }

    // Current rule: you may use your balance PLUS the overdraft limit.
    // Math.max keeps the answer from going negative if the limit is lowered
    // while the account is already overdrawn.
    @Override
    public double getAvailableToWithdraw() {
        return Math.max(0, getBalance() + overdraftLimit);
    }

    @Override
    public String getAccountType() {
        return "Current";
    }

    // true while the account is below zero (using the overdraft)
    public boolean isOverdrawn() {
        return getBalance() < 0;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CurrentAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CurrentAccount
 *
 *  That is NOT a bug. CurrentAccount is a blueprint with no main().
 *  Karim Traders has a current account in both of these files, so run
 *  one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CurrentAccount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। দুটো ফাইলেই করিমের কারেন্ট অ্যাকাউন্ট আছে, তাই সেগুলো রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  CurrentAccount prints NOTHING itself. Its return values appear in
 *  Main's lines (sections 4 and 6):
 *
 *  getOverdraftLimit() returns 10000.0:
 *     Karim Traders: balance Tk 15,000.00, overdraft limit Tk 10,000.00
 *  isOverdrawn() returns true after the 20,000 payment:
 *     [OK] Paid a supplier Tk 20,000.00. Balance: Tk -5,000.00 (overdrawn: true)
 *  getAvailableToWithdraw() returns 5000.0, so 8,000 is refused:
 *     [ERROR] Cannot withdraw Tk 8,000.00 from ACC-1003. Available to withdraw: Tk 5,000.00
 *  setOverdraftLimit(500000) throws; Main prints:
 *     [ERROR] Overdraft limit must be between Tk 0.00 and Tk 100,000.00.
 *  getAvailableToWithdraw() in section 6 (12,000 + 20,000):
 *     ACC-1003  Current  can withdraw up to Tk 32,000.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Available = balance + overdraft limit. 15,000 + 10,000 = 25,000,
 *     so 20,000 works and leaves -5,000. Then -5,000 + 10,000 = 5,000,
 *     so 8,000 is refused. With a 20,000 limit, 8,000 works (-13,000).
 *     বাংলায়: তোলা যায় = ব্যালান্স + সীমা। 20,000 দেওয়ার পর -5,000, তখন
 *     বাকি মাত্র 5,000, তাই 8,000 বাতিল; সীমা 20,000 করলে তোলা যায়।
 *
 *  2. A negative balance prints as "Tk -5,000.00": money() writes "Tk "
 *     first, then the formatted number with its minus sign.
 *     বাংলায়: ঋণাত্মক ব্যালান্স "Tk -5,000.00" দেখায়, কারণ আগে "Tk " লেখা
 *     হয়, তারপর মাইনাসসহ সংখ্যা।
 *
 *  3. setOverdraftLimit() exists only in CurrentAccount. Through an
 *     Account variable ( Account a = karim; a.setOverdraftLimit(5000); )
 *     javac says:
 *         error: cannot find symbol
 *           symbol:   method setOverdraftLimit(int)
 *           location: variable a of type Account
 *     That is why Practice checks  instanceof CurrentAccount  first.
 *     বাংলায়: এই মেথড শুধু CurrentAccount-এ আছে; Account টাইপের ভেরিয়েবল
 *     দিয়ে কল করলে ওপরের error আসে। তাই Practice আগে instanceof দিয়ে দেখে।
 *
 *  4. CurrentAccount does not implement InterestBearing, so Karim's
 *     balance is still 12,000.00 after the monthly interest.
 *     বাংলায়: CurrentAccount সুদ পায় না, তাই সুদের পরেও করিমের ব্যালান্স
 *     12,000.00-ই থাকে।
 */
