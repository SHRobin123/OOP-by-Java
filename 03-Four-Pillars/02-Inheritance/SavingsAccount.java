// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: SavingsAccount.java  (a CHILD class, used by Main.java)
//
// SavingsAccount IS-A Account. It inherits deposit(), withdraw(),
// displayInfo() and the getters, then:
//   - ADDS a field (interestRate) and a method (addInterest)
//   - CHANGES withdraw(): it must keep a minimum balance
//   - EXTENDS displayInfo(): prints the interest rate too
// =============================================================

public class SavingsAccount extends Account {

    // ---------- New fields: only savings accounts have these ----------
    private double interestRate;            // yearly, in percent
    private double minimumBalance = 500.0;  // the bank's rule for savings accounts

    // ---------- Constructor ----------
    public SavingsAccount(String accountNumber, String holderName,
                          double openingBalance, double interestRate) {
        super(accountNumber, holderName, openingBalance);   // build the Account part FIRST
        this.interestRate = interestRate;                    // then the SavingsAccount part
        System.out.println("  [SavingsAccount constructor] interest rate " + interestRate + "%");
    }

    // ---------- New method: only SavingsAccount has it ----------
    public void addInterest() {
        double interest = balance * interestRate / 100;   // balance is protected: allowed here
        balance = balance + interest;
        // accountNumber is private in Account, so we use the inherited getter:
        System.out.println(getAccountNumber() + ": interest " + interest + " added, balance " + balance);
    }

    // ---------- Overridden method: a stricter withdraw() ----------
    @Override
    public void withdraw(double amount) {
        if (balance - amount < minimumBalance) {
            System.out.println(getAccountNumber() + ": withdrawal of " + amount
                    + " rejected (savings must keep at least " + minimumBalance + ")");
            return;
        }
        super.withdraw(amount);     // reuse the parent's version to do the real work
    }

    // ---------- Overridden method: the parent's output + one more line ----------
    @Override
    public void displayInfo() {
        super.displayInfo();        // prints Account No., Holder, Balance
        System.out.println("Interest rate: " + interestRate + "%");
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
 *  That is NOT a bug. SavingsAccount is a blueprint (a CHILD class) with
 *  no main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SavingsAccount একটা ব্লুপ্রিন্ট (child
 *  ক্লাস), এতে main() নেই। Main.java এটা ব্যবহার করে, তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  new SavingsAccount("SA-2001", "Sabbir Hossain Robin", 10000, 4.0)  prints:
 *       [Account constructor] SA-2001 created for Sabbir Hossain Robin   (PARENT, via super)
 *       [SavingsAccount constructor] interest rate 4.0%                  (THIS class)
 *
 *  savings.deposit(2000)  has no code here; Account's deposit() prints:
 *     SA-2001: deposited 2000.0, balance 12000.0
 *
 *  savings.addInterest()  prints:
 *     SA-2001: interest 480.0 added, balance 12480.0
 *
 *  savings.withdraw(12200)  is stopped by THIS class's check:
 *     SA-2001: withdrawal of 12200.0 rejected (savings must keep at least 500.0)
 *
 *  savings.withdraw(2000)  passes the check, then super.withdraw(2000)
 *  runs, so the PARENT prints:
 *     SA-2001: withdrew 2000.0, balance 10480.0
 *
 *  savings.displayInfo()  prints:
 *     Account No.  : SA-2001                (PARENT, via super.displayInfo())
 *     Holder       : Sabbir Hossain Robin   (PARENT)
 *     Balance      : 10480.0                (PARENT)
 *     Interest rate: 4.0%                   (THIS class)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Parent first, child second. super(...) builds the Account part
 *     before the rest of this constructor runs, so the [Account ...]
 *     line always comes before the [SavingsAccount ...] line. Delete the
 *     super(...) line and Java tries super() with no arguments:
 *         error: constructor Account in class Account cannot be applied to given types;
 *           required: String,String,double
 *           found:    no arguments
 *     বাংলায়: আগে parent, পরে child। super(...) আগে Account অংশ তৈরি
 *     করে, তাই [Account ...] লাইন সবসময় আগে আসে। super(...) মুছে দিলে
 *     Java নিজে argument ছাড়া super() বসায়, আর ওপরের error আসে।
 *
 *  2. The numbers: 12000.0 x 4.0 / 100 = 480.0 interest -> 12480.0.
 *     12480.0 - 12200.0 = 280.0, less than 500.0 -> rejected.
 *     12480.0 - 2000.0 = 10480.0, not less than 500.0 -> allowed.
 *     বাংলায়: সুদ 480.0, ব্যালান্স 12480.0। 12200 তুললে থাকত 280.0
 *     (500-এর কম) -> বাতিল; 2000 তুললে থাকে 10480.0 -> অনুমোদিত।
 *
 *  3. The rejected line and the success line look different because
 *     they come from DIFFERENT classes: the "rejected (savings must keep
 *     ...)" line is from this override; the "withdrew" line is from
 *     Account, reached through super.withdraw(amount). The child adds a
 *     rule, then reuses the parent's code.
 *     বাংলায়: দুটো লাইন দেখতে আলাদা, কারণ আলাদা ক্লাস ছাপে: rejected
 *     লাইন এই child-এর, আর "withdrew" লাইন parent-এর (super.withdraw()
 *     দিয়ে)। child নিজের নিয়ম যোগ করে, বাকি কাজ parent-এর কোড করে।
 *
 *  4. addInterest() uses balance directly (protected in Account) but
 *     needs getAccountNumber() for the account number (private in
 *     Account). The "%" in "4.0%" is just text inside the String.
 *     বাংলায়: balance protected বলে সরাসরি ব্যবহার করা যায়, কিন্তু
 *     accountNumber private বলে getter লাগে। "4.0%"-এর % শুধু লেখা।
 */
