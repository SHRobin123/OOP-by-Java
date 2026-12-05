// =============================================================
// Project 01 · Bank Management System
// SavingsAccount.java: earns interest, must keep a minimum balance
// =============================================================

// SavingsAccount IS-A Account (inheritance: "extends") and also signs the
// InterestBearing contract (interface: "implements").
public class SavingsAccount extends Account implements InterestBearing {

    // static final = constants: the same for every savings account, never change
    public static final double MINIMUM_BALANCE = 1000.0;      // must always stay in the account
    public static final double ANNUAL_INTEREST_RATE = 0.06;   // 6% per year

    public SavingsAccount(String holderName, double openingDeposit) {
        // super(...) runs Account's constructor first. We pass our own rule:
        // a savings account needs at least MINIMUM_BALANCE to open.
        super(holderName, openingDeposit, MINIMUM_BALANCE);
    }

    // Savings rule: the balance may never drop below MINIMUM_BALANCE
    @Override
    public double getAvailableToWithdraw() {
        return Math.max(0, getBalance() - MINIMUM_BALANCE);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public double getAnnualInterestRate() {
        return ANNUAL_INTEREST_RATE;
    }

    // One month of interest = balance x yearly rate / 12, rounded to paisa
    @Override
    public double addMonthlyInterest() {
        double interest = getBalance() * ANNUAL_INTEREST_RATE / 12;
        interest = Math.round(interest * 100) / 100.0;   // keep 2 decimal places
        addInterest(interest);                           // protected method from Account
        return interest;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java SavingsAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: SavingsAccount
 *
 *  That is NOT a bug. SavingsAccount is a blueprint with no main().
 *  Main.java uses it directly; Practice.java uses it through
 *  bank.openSavingsAccount(). Run one of them instead:
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SavingsAccount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  SavingsAccount prints NOTHING itself. Its return values appear in
 *  Main's lines:
 *
 *  getAccountType() returns "Savings":
 *     [OK] Opened ACC-1001 (Savings) for Rahim Uddin
 *  The constructor refuses 500 (less than MINIMUM_BALANCE):
 *     [ERROR] Opening deposit must be at least Tk 1,000.00.
 *  getAvailableToWithdraw() = balance - 1,000 (section 6):
 *     ACC-1001  Savings  can withdraw up to Tk 3,500.00
 *     ACC-1002  Savings  can withdraw up to Tk 49,000.00
 *     ACC-1004  Savings  can withdraw up to Tk 2,000.00
 *  addMonthlyInterest() adds 4,500 x 0.06 / 12 to Rahim (section 8):
 *     T0011  INTEREST    Tk      22.50  balance Tk   4,522.50  Monthly interest
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Interest: 4,500 x 0.06 / 12 = 22.5, 50,000 -> 250, 3,000 -> 15.
 *     Math.round(interest * 100) / 100.0 keeps 2 decimals. The ".0" in
 *     100.0 matters: Math.round() gives a long, and 2250 / 100 would be
 *     integer division (22), but 2250 / 100.0 is 22.5.
 *     বাংলায়: Math.round() একটা long দেয়; 100 দিয়ে ভাগ করলে integer
 *     division হয়ে দশমিক হারিয়ে যেত (22)। 100.0 দিয়ে ভাগ করায় 22.5 হয়।
 *
 *  2. The minimum-balance rule: Rahim had 4,500, could take 3,500, asked
 *     for 4,000, and was refused (section 3). In Practice he has 5,000,
 *     so the limit is 4,000.
 *     বাংলায়: সেভিংসে সবসময় 1,000 রেখে দিতে হয়: 4,500 থাকলে 3,500,
 *     5,000 থাকলে 4,000 পর্যন্ত তোলা যায়।
 *
 *  3. MINIMUM_BALANCE is a constant (static final). Writing
 *     SavingsAccount.MINIMUM_BALANCE = 0;  gives:
 *         error: cannot assign a value to static final variable MINIMUM_BALANCE
 *     বাংলায়: static final মানে constant; এর মান বদলানো যায় না।
 */
