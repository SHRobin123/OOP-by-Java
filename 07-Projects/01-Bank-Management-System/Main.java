// =============================================================
// Project 01 · Bank Management System
// Main.java: a scripted demo of every feature (no input needed)
//
// How to run (from this folder):
//   java Main.java
// Java compiles the other .java files in this folder automatically.
// =============================================================

import java.util.List;

public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank("Java Bank Ltd.");
        System.out.println("##### " + bank.getBankName() + ": Bank Management System demo #####");

        // ---------- 1. Opening accounts ----------
        System.out.println();
        System.out.println("=== 1. Opening accounts ===");
        SavingsAccount rahim = bank.openSavingsAccount("Rahim Uddin", 5000);
        SavingsAccount robin = bank.openSavingsAccount("Sabbir Hossain Robin", 20000);
        CurrentAccount karim = bank.openCurrentAccount("Karim Traders", 15000);
        printOpened(rahim);
        printOpened(robin);
        printOpened(karim);
        System.out.println();
        printAccounts(bank.getAllAccounts());

        // ---------- 2. Deposits ----------
        System.out.println();
        System.out.println("=== 2. Deposits ===");
        bank.deposit("ACC-1001", 2500);                 // through the Bank, by account number
        System.out.println("[OK] Deposited Tk 2,500.00 into ACC-1001. Balance: "
                + money(rahim.getBalance()));
        robin.deposit(30000, "Salary for November");    // directly on the object, with a note
        System.out.println("[OK] Salary of Tk 30,000.00 credited to ACC-1002. Balance: "
                + money(robin.getBalance()));

        // ---------- 3. Withdrawals from a savings account ----------
        System.out.println();
        System.out.println("=== 3. Withdrawals from a savings account ===");
        try {
            rahim.withdraw(3000, "ATM withdrawal");
            System.out.println("[OK] Withdrew Tk 3,000.00 from ACC-1001. Balance: "
                    + money(rahim.getBalance()));

            System.out.println("Trying to withdraw Tk 4,000.00 from ACC-1001 (minimum balance "
                    + money(SavingsAccount.MINIMUM_BALANCE) + ")...");
            rahim.withdraw(4000);                       // breaks the minimum-balance rule
            System.out.println("This line is never reached.");
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
            System.out.println("        Short by " + money(e.getShortfall())
                    + ". Balance is still " + money(rahim.getBalance()));
        }

        // ---------- 4. Overdraft on a current account ----------
        System.out.println();
        System.out.println("=== 4. Overdraft on a current account ===");
        System.out.println("Karim Traders: balance " + money(karim.getBalance())
                + ", overdraft limit " + money(karim.getOverdraftLimit()));
        try {
            karim.withdraw(20000, "Supplier payment");  // more than the balance, within the overdraft
            System.out.println("[OK] Paid a supplier Tk 20,000.00. Balance: " + money(karim.getBalance())
                    + " (overdrawn: " + karim.isOverdrawn() + ")");

            System.out.println("Trying to withdraw Tk 8,000.00 more...");
            karim.withdraw(8000);
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        karim.setOverdraftLimit(20000);                 // setter with validation
        System.out.println("The bank raises the overdraft limit to " + money(karim.getOverdraftLimit()) + ".");
        try {
            karim.withdraw(8000);
            System.out.println("[OK] Withdrew Tk 8,000.00. Balance: " + money(karim.getBalance()));
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        karim.deposit(25000, "Daily sales");
        System.out.println("[OK] Deposited Tk 25,000.00 of daily sales. Balance: " + money(karim.getBalance())
                + " (overdrawn: " + karim.isOverdrawn() + ")");

        // ---------- 5. Invalid input is rejected ----------
        // Each bad value throws an IllegalArgumentException (unchecked).
        System.out.println();
        System.out.println("=== 5. Invalid input is rejected ===");
        try {
            bank.deposit("ACC-1002", -500);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            bank.openSavingsAccount("Sadia Islam", 500);   // below the minimum balance
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            bank.openCurrentAccount("   ", 1000);           // blank name
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            bank.findAccount("ACC-9999");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            karim.setOverdraftLimit(500000);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        SavingsAccount sadia = bank.openSavingsAccount("Sadia Islam", 3000);
        System.out.println("[OK] Opened " + sadia.getAccountNumber() + " for " + sadia.getHolderName()
                + ": the failed attempts did not use up any account number.");

        // ---------- 6. Polymorphism: one loop, different rules ----------
        System.out.println();
        System.out.println("=== 6. Polymorphism: one loop, different rules ===");
        for (Account account : bank.getAllAccounts()) {
            // The variable type is Account, but Java calls the version of
            // getAvailableToWithdraw() that belongs to the REAL object.
            System.out.println(account.getAccountNumber() + "  " + account.getAccountType()
                    + "  can withdraw up to " + money(account.getAvailableToWithdraw()));
        }

        // ---------- 7. Monthly interest ----------
        System.out.println();
        System.out.println("=== 7. Monthly interest ===");
        InterestBearing saver = robin;                  // an interface type can hold the object too
        System.out.println("Savings interest rate: " + (saver.getAnnualInterestRate() * 100) + "% per year");
        double interestPaid = bank.addMonthlyInterestToAll();
        System.out.println("[OK] Interest paid this month: " + money(interestPaid)
                + " (current accounts earn none)");
        printAccounts(bank.getAllAccounts());

        // ---------- 8. Statement of one account ----------
        System.out.println();
        System.out.println("=== 8. Statement of ACC-1001 (" + rahim.getHolderName() + ") ===");
        for (Transaction transaction : rahim.getTransactions()) {
            System.out.println(transaction);
        }
        try {
            rahim.getTransactions().clear();            // try to erase the history...
        } catch (UnsupportedOperationException e) {
            System.out.println("[ERROR] The history is read-only: clear() threw UnsupportedOperationException.");
        }

        // ---------- 9. Reports ----------
        System.out.println();
        System.out.println("=== 9. Reports ===");
        System.out.println("Sorted by balance (highest first):");
        printAccounts(bank.getAccountsSortedByBalance());
        System.out.println();
        System.out.println("Sorted by holder name (A-Z):");
        printAccounts(bank.getAccountsSortedByName());
        System.out.println();
        System.out.println("Savings accounts : " + bank.countByType("Savings"));
        System.out.println("Current accounts : " + bank.countByType("Current"));
        System.out.println("Total money held : " + money(bank.getTotalBalance()));

        // ---------- 10. The static account-number generator ----------
        System.out.println();
        System.out.println("=== 10. Static counter ===");
        // A static method is called on the CLASS, not on an object
        System.out.println("Accounts opened so far: " + Account.getTotalAccountsOpened());
    }

    // ---------- small helper methods ----------

    // Formats money the same way everywhere: Tk 12,500.00
    private static String money(double amount) {
        return String.format("Tk %,.2f", amount);
    }

    private static void printOpened(Account account) {
        System.out.println("[OK] Opened " + account.getAccountNumber() + " ("
                + account.getAccountType() + ") for " + account.getHolderName());
    }

    // Prints a table; each row comes from Account.toString()
    private static void printAccounts(List<Account> accounts) {
        System.out.println("Account   Type     Holder                 Balance");
        System.out.println("--------- -------- ------------------ --------------");
        for (Account account : accounts) {
            System.out.println(account);
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     ##### Java Bank Ltd.: Bank Management System demo #####
 *
 *     === 1. Opening accounts ===
 *     [OK] Opened ACC-1001 (Savings) for Rahim Uddin
 *     [OK] Opened ACC-1002 (Savings) for Sabbir Hossain Robin
 *     [OK] Opened ACC-1003 (Current) for Karim Traders
 *
 *     Account   Type     Holder                 Balance
 *     --------- -------- ------------------ --------------
 *     ACC-1001  Savings  Rahim Uddin            Tk    5,000.00
 *     ACC-1002  Savings  Sabbir Hossain Robin   Tk   20,000.00
 *     ACC-1003  Current  Karim Traders          Tk   15,000.00
 *
 *     === 2. Deposits ===
 *     [OK] Deposited Tk 2,500.00 into ACC-1001. Balance: Tk 7,500.00
 *     [OK] Salary of Tk 30,000.00 credited to ACC-1002. Balance: Tk 50,000.00
 *
 *     === 3. Withdrawals from a savings account ===
 *     [OK] Withdrew Tk 3,000.00 from ACC-1001. Balance: Tk 4,500.00
 *     Trying to withdraw Tk 4,000.00 from ACC-1001 (minimum balance Tk 1,000.00)...
 *     [ERROR] Cannot withdraw Tk 4,000.00 from ACC-1001. Available to withdraw: Tk 3,500.00
 *             Short by Tk 500.00. Balance is still Tk 4,500.00
 *
 *     === 4. Overdraft on a current account ===
 *     Karim Traders: balance Tk 15,000.00, overdraft limit Tk 10,000.00
 *     [OK] Paid a supplier Tk 20,000.00. Balance: Tk -5,000.00 (overdrawn: true)
 *     Trying to withdraw Tk 8,000.00 more...
 *     [ERROR] Cannot withdraw Tk 8,000.00 from ACC-1003. Available to withdraw: Tk 5,000.00
 *     The bank raises the overdraft limit to Tk 20,000.00.
 *     [OK] Withdrew Tk 8,000.00. Balance: Tk -13,000.00
 *     [OK] Deposited Tk 25,000.00 of daily sales. Balance: Tk 12,000.00 (overdrawn: false)
 *
 *     === 5. Invalid input is rejected ===
 *     [ERROR] Deposit amount must be greater than zero.
 *     [ERROR] Opening deposit must be at least Tk 1,000.00.
 *     [ERROR] Holder name cannot be empty.
 *     [ERROR] No account found with number ACC-9999.
 *     [ERROR] Overdraft limit must be between Tk 0.00 and Tk 100,000.00.
 *     [OK] Opened ACC-1004 for Sadia Islam: the failed attempts did not use up any account number.
 *
 *     === 6. Polymorphism: one loop, different rules ===
 *     ACC-1001  Savings  can withdraw up to Tk 3,500.00
 *     ACC-1002  Savings  can withdraw up to Tk 49,000.00
 *     ACC-1003  Current  can withdraw up to Tk 32,000.00
 *     ACC-1004  Savings  can withdraw up to Tk 2,000.00
 *
 *     === 7. Monthly interest ===
 *     Savings interest rate: 6.0% per year
 *     [OK] Interest paid this month: Tk 287.50 (current accounts earn none)
 *     Account   Type     Holder                 Balance
 *     --------- -------- ------------------ --------------
 *     ACC-1001  Savings  Rahim Uddin            Tk    4,522.50
 *     ACC-1002  Savings  Sabbir Hossain Robin   Tk   50,250.00
 *     ACC-1003  Current  Karim Traders          Tk   12,000.00
 *     ACC-1004  Savings  Sadia Islam            Tk    3,015.00
 *
 *     === 8. Statement of ACC-1001 (Rahim Uddin) ===
 *     T0001  DEPOSIT     Tk   5,000.00  balance Tk   5,000.00  Opening deposit
 *     T0004  DEPOSIT     Tk   2,500.00  balance Tk   7,500.00  Cash deposit
 *     T0006  WITHDRAWAL  Tk   3,000.00  balance Tk   4,500.00  ATM withdrawal
 *     T0011  INTEREST    Tk      22.50  balance Tk   4,522.50  Monthly interest
 *     [ERROR] The history is read-only: clear() threw UnsupportedOperationException.
 *
 *     === 9. Reports ===
 *     Sorted by balance (highest first):
 *     Account   Type     Holder                 Balance
 *     --------- -------- ------------------ --------------
 *     ACC-1002  Savings  Sabbir Hossain Robin   Tk   50,250.00
 *     ACC-1003  Current  Karim Traders          Tk   12,000.00
 *     ACC-1001  Savings  Rahim Uddin            Tk    4,522.50
 *     ACC-1004  Savings  Sadia Islam            Tk    3,015.00
 *
 *     Sorted by holder name (A-Z):
 *     Account   Type     Holder                 Balance
 *     --------- -------- ------------------ --------------
 *     ACC-1003  Current  Karim Traders          Tk   12,000.00
 *     ACC-1001  Savings  Rahim Uddin            Tk    4,522.50
 *     ACC-1002  Savings  Sabbir Hossain Robin   Tk   50,250.00
 *     ACC-1004  Savings  Sadia Islam            Tk    3,015.00
 *
 *     Savings accounts : 3
 *     Current accounts : 1
 *     Total money held : Tk 69,787.50
 *
 *     === 10. Static counter ===
 *     Accounts opened so far: 4
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Every amount goes through money(), which uses "Tk %,.2f": a comma
 *     every 3 digits and ALWAYS 2 decimals. So 2500 prints "Tk 2,500.00"
 *     and -5000 prints "Tk -5,000.00". The interest rate is NOT formatted
 *     (just + in a String), so 0.06 * 100 prints as "6.0", not "6.00".
 *     বাংলায়: সব টাকার অঙ্ক money() দিয়ে ছাপা হয়: প্রতি ৩ অঙ্কে কমা আর
 *     সবসময় দশমিকের পরে ২ অঙ্ক। তাই 2500 হয় "Tk 2,500.00"। কিন্তু সুদের
 *     হার ফরম্যাট করা হয়নি, তাই সেটা "6.0" দেখায়, "6.00" নয়।
 *
 *  2. Section 3: Rahim has 4,500 and must keep 1,000, so he can take out
 *     only 3,500. Asking for 4,000 throws an exception, the try block
 *     stops there, and "This line is never reached." is never printed.
 *     Short by 4,000 - 3,500 = 500, and the balance stays 4,500.00.
 *     বাংলায়: রহিমের 4,500 আছে, 1,000 রেখে দিতে হবে, তাই তোলা যায় মাত্র
 *     3,500। 4,000 চাইলে exception হয়, try ব্লক সেখানেই থেমে যায়, তাই
 *     "This line is never reached." কখনো ছাপা হয় না। ব্যালান্স 4,500-ই থাকে।
 *
 *  3. Section 4: a current account may use balance + overdraft limit.
 *     15,000 + 10,000 = 25,000, so paying 20,000 works (balance -5,000).
 *     Then only -5,000 + 10,000 = 5,000 is left, so 8,000 is refused.
 *     After the limit becomes 20,000, the 8,000 works (-13,000), and the
 *     25,000 deposit brings it back to 12,000 (overdrawn: false).
 *     বাংলায়: কারেন্ট অ্যাকাউন্টে ব্যালান্স + ওভারড্রাফট সীমা পর্যন্ত তোলা
 *     যায়। 20,000 দেওয়ার পর ব্যালান্স -5,000, তখন আর মাত্র 5,000 বাকি,
 *     তাই 8,000 বাতিল। সীমা 20,000 করার পর 8,000 তোলা যায়।
 *
 *  4. Section 5: five bad requests are refused, yet Sadia still gets
 *     ACC-1004, the very next number. The constructor checks everything
 *     BEFORE it takes a number, so a rejected account wastes no number.
 *     That is also why section 10 says 4 accounts, not 6.
 *     বাংলায়: পাঁচটা ভুল অনুরোধ বাতিল হলেও সাদিয়া ঠিক পরের নম্বর
 *     ACC-1004 পায়, কারণ constructor আগে সব যাচাই করে, তারপর নম্বর নেয়।
 *     তাই সেকশন ১০-এ ৪টা অ্যাকাউন্ট দেখায়, ৬টা নয়।
 *
 *  5. Section 7: interest = balance x 0.06 / 12. Rahim 22.50 + Robin
 *     250.00 + Sadia 15.00 = 287.50. Karim gets nothing: a current account
 *     is not InterestBearing. Section 8: Rahim's IDs are T0001, T0004,
 *     T0006, T0011 because ONE static counter numbers the transactions of
 *     ALL accounts. The refused 4,000 is not listed: it never happened.
 *     বাংলায়: সুদ = ব্যালান্স x 0.06 / 12, মোট 287.50; করিমের কারেন্ট
 *     অ্যাকাউন্ট সুদ পায় না। লেনদেনের নম্বরে ফাঁক আছে, কারণ সব
 *     অ্যাকাউন্ট একটাই static কাউন্টার শেয়ার করে। বাতিল উত্তোলন তালিকায় নেই।
 *
 *  6. Section 9 prints the SAME four accounts in two orders: by balance
 *     (highest first) and by name (A-Z). The total is 50,250 + 12,000 +
 *     4,522.50 + 3,015 = 69,787.50.
 *     বাংলায়: সেকশন ৯-এ একই চারটা অ্যাকাউন্ট দুইভাবে সাজানো: ব্যালান্স
 *     অনুযায়ী (বড় থেকে ছোট) আর নাম অনুযায়ী (A-Z)। মোট 69,787.50।
 */
