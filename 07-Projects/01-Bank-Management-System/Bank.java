// =============================================================
// Project 01 · Bank Management System
// Bank.java: the service class that manages all the accounts
// =============================================================

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// The Bank owns every account and is the one place where the rest of the
// program opens, finds and uses them. Main and Practice talk to the Bank;
// the Bank talks to the accounts.
public class Bank {

    private final String bankName;

    // Map<accountNumber, Account>: find any account in one step by its number.
    // LinkedHashMap (not HashMap) also remembers the order in which accounts
    // were opened, so every listing comes out in the same order.
    private final Map<String, Account> accounts = new LinkedHashMap<>();

    public Bank(String bankName) {
        if (bankName == null || bankName.isBlank()) {
            throw new IllegalArgumentException("Bank name cannot be empty.");
        }
        this.bankName = bankName.trim();
    }

    public String getBankName() {
        return bankName;
    }

    // ---------- opening accounts ----------

    // Accepts ANY kind of Account: Savings, Current, or a type written later.
    // The parameter type is the parent class: that is polymorphism.
    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }
        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException(
                    "Account " + account.getAccountNumber() + " is already in this bank.");
        }
        accounts.put(account.getAccountNumber(), account);
    }

    // Shortcut: create a SavingsAccount AND add it, in one call
    public SavingsAccount openSavingsAccount(String holderName, double openingDeposit) {
        SavingsAccount account = new SavingsAccount(holderName, openingDeposit);
        addAccount(account);
        return account;
    }

    // Shortcut: create a CurrentAccount AND add it, in one call
    public CurrentAccount openCurrentAccount(String holderName, double openingDeposit) {
        CurrentAccount account = new CurrentAccount(holderName, openingDeposit);
        addAccount(account);
        return account;
    }

    // ---------- finding an account ----------

    // Never returns null: an unknown number throws an exception with a clear message.
    // trim() + toUpperCase() let the user type " acc-1001 " for "ACC-1001".
    public Account findAccount(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        String key = accountNumber.trim().toUpperCase();
        Account account = accounts.get(key);
        if (account == null) {
            throw new IllegalArgumentException("No account found with number " + key + ".");
        }
        return account;
    }

    // ---------- money operations: find the account, then let it do the work ----------

    public void deposit(String accountNumber, double amount) {
        findAccount(accountNumber).deposit(amount);
    }

    // We don't catch InsufficientBalanceException here: the Bank can't decide
    // what to tell the customer, so "throws" passes it on to the caller.
    public void withdraw(String accountNumber, double amount) throws InsufficientBalanceException {
        findAccount(accountNumber).withdraw(amount);
    }

    // Adds one month of interest to every account that earns interest.
    // Returns the total interest the bank paid.
    public double addMonthlyInterestToAll() {
        double totalPaid = 0;
        for (Account account : accounts.values()) {
            // Pattern matching instanceof: "if this account is InterestBearing,
            // let me use it as an InterestBearing variable called saver"
            if (account instanceof InterestBearing saver) {
                totalPaid += saver.addMonthlyInterest();
            }
        }
        return totalPaid;
    }

    // ---------- reports: collections, streams and lambdas ----------

    // A COPY of the accounts, so callers can't add or remove accounts
    // behind the bank's back.
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    public int getAccountCount() {
        return accounts.size();
    }

    // Highest balance first. comparingDouble builds a Comparator from a getter
    // (a method reference); reversed() turns it into descending order.
    public List<Account> getAccountsSortedByBalance() {
        return accounts.values().stream()
                .sorted(Comparator.comparingDouble(Account::getBalance).reversed())
                .toList();
    }

    // A-Z by holder name, written as a lambda Comparator: (a, b) -> ...
    public List<Account> getAccountsSortedByName() {
        return accounts.values().stream()
                .sorted((a, b) -> a.getHolderName().compareToIgnoreCase(b.getHolderName()))
                .toList();
    }

    // Total money in all accounts (an overdrawn account counts as negative)
    public double getTotalBalance() {
        return accounts.values().stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }

    // How many accounts of one type, for example countByType("Savings")
    public long countByType(String accountType) {
        return accounts.values().stream()
                .filter(account -> account.getAccountType().equalsIgnoreCase(accountType))
                .count();
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Bank.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Bank
 *
 *  That is NOT a bug. Bank is a service class with no main() method.
 *  Main.java and Practice.java each create a Bank("Java Bank Ltd."), so
 *  run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Bank একটা সার্ভিস ক্লাস, এতে main() নেই।
 *  Main.java আর Practice.java দুটোই Bank তৈরি করে, তাই সেগুলো রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Bank prints NOTHING itself. It returns data, and Main prints it.
 *
 *  getBankName() returns "Java Bank Ltd.":
 *     ##### Java Bank Ltd.: Bank Management System demo #####
 *  findAccount("ACC-9999") throws; Main's catch block prints:
 *     [ERROR] No account found with number ACC-9999.
 *  addMonthlyInterestToAll() returns 287.5:
 *     [OK] Interest paid this month: Tk 287.50 (current accounts earn none)
 *  getAccountsSortedByBalance() decides this order (section 9):
 *     ACC-1002  Savings  Sabbir Hossain Robin   Tk   50,250.00
 *     ACC-1003  Current  Karim Traders          Tk   12,000.00
 *     ACC-1001  Savings  Rahim Uddin            Tk    4,522.50
 *     ACC-1004  Savings  Sadia Islam            Tk    3,015.00
 *  countByType(...) and getTotalBalance() give:
 *     Savings accounts : 3
 *     Current accounts : 1
 *     Total money held : Tk 69,787.50
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The accounts live in a LinkedHashMap, which remembers the order
 *     they were added. That is why getAllAccounts() always lists
 *     ACC-1001, 1002, 1003, 1004 in that order. A HashMap would not
 *     promise any order.
 *     বাংলায়: LinkedHashMap যোগ করার ক্রম মনে রাখে, তাই তালিকা সবসময়
 *     ACC-1001, 1002, 1003, 1004 ক্রমে আসে। HashMap কোনো ক্রমের নিশ্চয়তা দেয় না।
 *
 *  2. findAccount() trims and upper-cases the number first. In Practice,
 *     typing "acc-1002" still finds ACC-1002, and the error message shows
 *     the cleaned key, "ACC-9999".
 *     বাংলায়: findAccount() আগে নম্বর থেকে বাড়তি স্পেস সরিয়ে বড় হাতের
 *     করে নেয়, তাই "acc-1002" লিখলেও ACC-1002 পাওয়া যায়।
 *
 *  3. addMonthlyInterestToAll() pays only accounts that are
 *     InterestBearing (pattern matching instanceof). Karim's current
 *     account is skipped: 22.50 + 250.00 + 15.00 = 287.50.
 *     বাংলায়: শুধু InterestBearing অ্যাকাউন্টই সুদ পায়; করিমের কারেন্ট
 *     অ্যাকাউন্ট বাদ যায়, তাই মোট 287.50।
 */
