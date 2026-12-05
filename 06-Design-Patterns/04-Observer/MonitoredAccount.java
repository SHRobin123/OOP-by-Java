// =============================================================
// MonitoredAccount: the subject (Practice.java, Example 1).
// A bank account that tells its listeners about every deposit
// and withdrawal.
// =============================================================

import java.util.ArrayList;
import java.util.List;

public class MonitoredAccount {

    private String accountNo;
    private double balance;
    private List<BalanceListener> listeners = new ArrayList<>();

    public MonitoredAccount(String accountNo, double openingBalance) {
        this.accountNo = accountNo;
        this.balance = openingBalance;
    }

    public void addListener(BalanceListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(BalanceListener listener) {
        listeners.remove(listener);
    }

    public void deposit(double amount) {
        balance += amount;
        notifyListeners("DEPOSIT", amount);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        balance -= amount;
        notifyListeners("WITHDRAW", amount);
    }

    private void notifyListeners(String type, double amount) {
        System.out.println(type + " " + String.format("%.2f", amount) + " -> balance " + String.format("%.2f", balance));
        for (BalanceListener listener : listeners) {
            listener.onTransaction(accountNo, type, amount, balance);
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java MonitoredAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: MonitoredAccount
 *
 *  That is NOT a bug. MonitoredAccount is a blueprint (the subject) with
 *  no main() method. Practice.java uses it, so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। MonitoredAccount একটা ব্লুপ্রিন্ট (subject),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  account.deposit(25000)   prints:
 *     DEPOSIT 25000.00 -> balance 75000.00
 *  account.withdraw(3000)   prints:
 *     WITHDRAW 3000.00 -> balance 72000.00
 *  account.withdraw(60000)  prints:
 *     WITHDRAW 60000.00 -> balance 12000.00
 *
 *  Right after each of these lines, its listeners print their lines
 *  (SMS first, then fraud check, the order they were added).
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The balance is changed FIRST, then notifyListeners() runs, so the
 *     listeners already see the new balance (75000.00, 72000.00,
 *     12000.00).
 *     বাংলায়: আগে ব্যালান্স বদলায়, তারপর notifyListeners() চলে, তাই
 *     listener-রা নতুন ব্যালান্সই দেখে।
 *
 *  2. Withdrawing more than the balance throws before anyone is told:
 *         Exception in thread "main" java.lang.IllegalArgumentException: Insufficient balance
 *     No "WITHDRAW" line, no SMS: a failed change is not announced.
 *     বাংলায়: ব্যালান্সের বেশি তুলতে গেলে কাউকে জানানোর আগেই ওপরের
 *     exception আসে। কোনো WITHDRAW লাইন বা SMS আসে না।
 *
 *  3. notifyListeners() is private, so only deposit() and withdraw()
 *     can trigger the alerts.
 *     বাংলায়: notifyListeners() private, তাই শুধু deposit() আর withdraw()
 *     থেকেই অ্যালার্ট যায়।
 */
