// =============================================================
// Project 01 · Bank Management System
// Practice.java: an interactive bank menu (you type the input)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

import java.util.List;
import java.util.Scanner;

public class Practice {

    // One Scanner and one Bank for the whole program
    private static final Scanner scanner = new Scanner(System.in);
    private static final Bank bank = new Bank("Java Bank Ltd.");

    public static void main(String[] args) {
        // Sample data, so the menu is useful straight away
        bank.openSavingsAccount("Rahim Uddin", 5000);
        bank.openCurrentAccount("Karim Traders", 15000);

        System.out.println("##### Welcome to " + bank.getBankName() + " #####");
        System.out.println("Sample accounts ready: ACC-1001 (Savings) and ACC-1002 (Current).");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = readLine("Choose an option: ");

            // Arrow-style switch (Java 14+): no "break" needed, no fall-through
            switch (choice) {
                case "1" -> openAccount(true);
                case "2" -> openAccount(false);
                case "3" -> deposit();
                case "4" -> withdraw();
                case "5" -> showStatement();
                case "6" -> listAccounts();
                case "7" -> addInterest();
                case "8" -> changeOverdraftLimit();
                case "0" -> running = false;
                default -> System.out.println("[ERROR] \"" + choice + "\" is not on the menu. Choose 0-8.");
            }
        }
        System.out.println("Thank you for banking with us. Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("-------------------- MENU --------------------");
        System.out.println("1. Open savings account   2. Open current account");
        System.out.println("3. Deposit                4. Withdraw");
        System.out.println("5. Account statement      6. List accounts");
        System.out.println("7. Add monthly interest   8. Change overdraft limit");
        System.out.println("0. Exit");
    }

    // ---------- menu actions ----------

    // true = savings, false = current
    private static void openAccount(boolean savings) {
        String name = readLine("Holder name: ");
        double deposit = readAmount("Opening deposit (Tk): ");
        try {
            Account account;
            if (savings) {
                account = bank.openSavingsAccount(name, deposit);
            } else {
                account = bank.openCurrentAccount(name, deposit);
            }
            System.out.println("[OK] Opened " + account.getAccountNumber() + " (" + account.getAccountType()
                    + ") for " + account.getHolderName() + ". Balance: " + money(account.getBalance()));
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void deposit() {
        try {
            Account account = bank.findAccount(readLine("Account number: "));
            double amount = readAmount("Amount to deposit (Tk): ");
            account.deposit(amount);
            System.out.println("[OK] New balance of " + account.getAccountNumber() + ": "
                    + money(account.getBalance()));
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    // Two different exceptions can happen here, so there are two catch blocks
    private static void withdraw() {
        try {
            Account account = bank.findAccount(readLine("Account number: "));
            System.out.println("You can withdraw up to " + money(account.getAvailableToWithdraw()) + ".");
            double amount = readAmount("Amount to withdraw (Tk): ");
            account.withdraw(amount);
            System.out.println("[OK] New balance of " + account.getAccountNumber() + ": "
                    + money(account.getBalance()));
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void showStatement() {
        try {
            Account account = bank.findAccount(readLine("Account number: "));
            System.out.println("--- Statement: " + account.getAccountNumber() + " ("
                    + account.getAccountType() + "), " + account.getHolderName() + " ---");
            for (Transaction transaction : account.getTransactions()) {
                System.out.println(transaction);
            }
            System.out.println("Current balance: " + money(account.getBalance()));
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void listAccounts() {
        List<Account> sorted = bank.getAccountsSortedByBalance();
        System.out.println("Account   Type     Holder                 Balance");
        System.out.println("--------- -------- ------------------ --------------");
        for (Account account : sorted) {
            System.out.println(account);
        }
        System.out.println("Total money held: " + money(bank.getTotalBalance()));
    }

    private static void addInterest() {
        double paid = bank.addMonthlyInterestToAll();
        System.out.println("[OK] Monthly interest added. Total paid: " + money(paid));
    }

    private static void changeOverdraftLimit() {
        try {
            Account account = bank.findAccount(readLine("Account number: "));
            // Only a CurrentAccount has an overdraft limit
            if (account instanceof CurrentAccount current) {
                System.out.println("Current limit: " + money(current.getOverdraftLimit()));
                current.setOverdraftLimit(readAmount("New overdraft limit (Tk): "));
                System.out.println("[OK] Overdraft limit is now " + money(current.getOverdraftLimit()));
            } else {
                System.out.println("[ERROR] " + account.getAccountNumber() + " is a "
                        + account.getAccountType() + " account. Only current accounts have an overdraft.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    // ---------- input helpers: invalid input never crashes the program ----------

    // Reads one whole line. If the input has run out (for example, piped
    // input has ended), says goodbye and stops the program cleanly.
    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("No more input. Goodbye!");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    // Keeps asking until the user types a valid number
    private static double readAmount(String prompt) {
        while (true) {
            String text = readLine(prompt);
            try {
                return Double.parseDouble(text);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] \"" + text + "\" is not a number. Type digits only, e.g. 2500");
            }
        }
    }

    private static String money(double amount) {
        return String.format("Tk %,.2f", amount);
    }
}

/*
 * =====================================================================
 *  SAMPLE RUN 1   (run from this folder:  java Practice.java)
 *  (you type the values after the prompts)
 * =====================================================================
 *
 *     ##### Welcome to Java Bank Ltd. #####
 *     Sample accounts ready: ACC-1001 (Savings) and ACC-1002 (Current).
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 1
 *     Holder name: Sadia Islam
 *     Opening deposit (Tk): abc
 *     [ERROR] "abc" is not a number. Type digits only, e.g. 2500
 *     Opening deposit (Tk): 3000
 *     [OK] Opened ACC-1003 (Savings) for Sadia Islam. Balance: Tk 3,000.00
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 2
 *     Holder name: Rupa Fashion
 *     Opening deposit (Tk): 0
 *     [OK] Opened ACC-1004 (Current) for Rupa Fashion. Balance: Tk 0.00
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 4
 *     Account number: ACC-1001
 *     You can withdraw up to Tk 4,000.00.
 *     Amount to withdraw (Tk): 4500
 *     [ERROR] Cannot withdraw Tk 4,500.00 from ACC-1001. Available to withdraw: Tk 4,000.00
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 4
 *     Account number: acc-1002
 *     You can withdraw up to Tk 25,000.00.
 *     Amount to withdraw (Tk): 20000
 *     [OK] New balance of ACC-1002: Tk -5,000.00
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 3
 *     Account number: ACC-9999
 *     [ERROR] No account found with number ACC-9999.
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 3
 *     Account number: ACC-1001
 *     Amount to deposit (Tk): 2000
 *     [OK] New balance of ACC-1001: Tk 7,000.00
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 8
 *     Account number: ACC-1001
 *     [ERROR] ACC-1001 is a Savings account. Only current accounts have an overdraft.
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 8
 *     Account number: ACC-1002
 *     Current limit: Tk 10,000.00
 *     New overdraft limit (Tk): 25000
 *     [OK] Overdraft limit is now Tk 25,000.00
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 7
 *     [OK] Monthly interest added. Total paid: Tk 50.00
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 5
 *     Account number: ACC-1001
 *     --- Statement: ACC-1001 (Savings), Rahim Uddin ---
 *     T0001  DEPOSIT     Tk   5,000.00  balance Tk   5,000.00  Opening deposit
 *     T0005  DEPOSIT     Tk   2,000.00  balance Tk   7,000.00  Cash deposit
 *     T0006  INTEREST    Tk      35.00  balance Tk   7,035.00  Monthly interest
 *     Current balance: Tk 7,035.00
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 6
 *     Account   Type     Holder                 Balance
 *     --------- -------- ------------------ --------------
 *     ACC-1001  Savings  Rahim Uddin            Tk    7,035.00
 *     ACC-1003  Savings  Sadia Islam            Tk    3,015.00
 *     ACC-1004  Current  Rupa Fashion           Tk        0.00
 *     ACC-1002  Current  Karim Traders          Tk   -5,000.00
 *     Total money held: Tk 5,050.00
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 9
 *     [ERROR] "9" is not on the menu. Choose 0-8.
 *
 *     -------------------- MENU --------------------
 *     1. Open savings account   2. Open current account
 *     3. Deposit                4. Withdraw
 *     5. Account statement      6. List accounts
 *     7. Add monthly interest   8. Change overdraft limit
 *     0. Exit
 *     Choose an option: 0
 *     Thank you for banking with us. Goodbye!
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Before the menu, main() opens two sample accounts: ACC-1001
 *     (Rahim, savings, 5,000) and ACC-1002 (Karim, current, 15,000). So
 *     the accounts you open start at ACC-1003. Nothing is saved to a
 *     file: every run starts again with only these two accounts.
 *     বাংলায়: মেনুর আগেই দুটো নমুনা অ্যাকাউন্ট খোলা হয়, তাই তোমার খোলা
 *     অ্যাকাউন্ট ACC-1003 থেকে শুরু হয়। কিছুই ফাইলে সেভ হয় না; প্রতিবার
 *     রান করলে আবার শুধু এই দুটো অ্যাকাউন্ট দিয়ে শুরু হয়।
 *
 *  2. Bad input never crashes the program. "abc" is not a number, so
 *     readAmount() asks again. "9" goes to the default branch of the
 *     switch. For ACC-9999 there is no "Amount" prompt at all, because
 *     findAccount() throws first. Lower-case "acc-1002" still works.
 *     বাংলায়: ভুল ইনপুটে প্রোগ্রাম ক্র্যাশ করে না। "abc" দিলে আবার জিজ্ঞেস
 *     করে, "9" দিলে switch-এর default চলে। ACC-9999-এর বেলায় টাকার অঙ্ক
 *     জিজ্ঞেসই করে না, কারণ findAccount() আগেই exception দেয়।
 *
 *  3. "You can withdraw up to" follows each account's own rule:
 *     savings 5,000 - 1,000 = 4,000; current 15,000 + 10,000 = 25,000.
 *     A current account may open with Tk 0 (Rupa), a savings one may not.
 *     বাংলায়: সেভিংসে ব্যালান্স - 1,000, কারেন্টে ব্যালান্স + সীমা পর্যন্ত
 *     তোলা যায়। কারেন্ট অ্যাকাউন্ট 0 টাকা দিয়েও খোলা যায়, সেভিংস নয়।
 *
 *  4. Interest Tk 50.00 = Rahim 7,000 x 0.06 / 12 = 35.00 + Sadia
 *     3,000 x 0.06 / 12 = 15.00. Karim and Rupa have current accounts,
 *     so they get nothing. Rahim's statement jumps T0001 -> T0005 ->
 *     T0006 because all accounts share one transaction counter.
 *     বাংলায়: সুদ রহিমের 35.00 + সাদিয়ার 15.00 = 50.00; কারেন্ট অ্যাকাউন্ট
 *     সুদ পায় না। স্টেটমেন্টের নম্বরে ফাঁক আছে, কারণ সব অ্যাকাউন্টের
 *     লেনদেন একটাই কাউন্টার দিয়ে গোনা হয়।
 *
 *  5. Option 6 sorts by balance, highest first, so Karim's negative
 *     balance comes last. Total = 7,035 + 3,015 + 0 - 5,000 = 5,050.
 *     বাংলায়: অপশন ৬ ব্যালান্স অনুযায়ী বড় থেকে ছোট সাজায়, তাই করিমের
 *     ঋণাত্মক ব্যালান্স সবার শেষে। মোট 5,050।
 *
 *  6. If you PIPE the input (printf '...' | java Practice.java), the
 *     typed text is not shown on screen, and when the input runs out the
 *     program prints "No more input. Goodbye!" and stops.
 *     বাংলায়: ইনপুট pipe করে দিলে টাইপ করা লেখা স্ক্রিনে দেখা যায় না,
 *     আর ইনপুট শেষ হয়ে গেলে প্রোগ্রাম "No more input. Goodbye!" ছেপে থামে।
 */
