// =============================================================
// Topic 01: Class
// File: MobileWallet.java  (model class used by Practice.java)
//
// A mobile banking wallet, like the ones you use to send money
// or pay bills from your phone.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class MobileWallet {

    // Fields: what every wallet HAS
    String ownerName;
    String phoneNumber;
    double balance;

    // Constructor: sets up a new wallet
    MobileWallet(String owner, String phone, double startingBalance) {
        ownerName = owner;
        phoneNumber = phone;
        balance = startingBalance;
    }

    // Methods: what every wallet can DO
    void showBalance() {
        System.out.println(ownerName + " (" + phoneNumber + ") balance: " + balance + " Tk");
    }

    void cashIn(double amount) {
        balance = balance + amount;
        System.out.println(ownerName + " cashed in " + amount + " Tk");
    }

    void payBill(String billName, double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(ownerName + " paid the " + billName + " bill: " + amount + " Tk");
        } else {
            System.out.println(ownerName + " cannot pay the " + billName + " bill: not enough balance");
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java MobileWallet.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: MobileWallet
 *
 *  That is NOT a bug. MobileWallet is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। MobileWallet একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  wallet.showBalance()                   prints:
 *     Sadia Islam (01712-345678) balance: 500.0 Tk
 *  wallet.cashIn(1000.0)                  prints:
 *     Sadia Islam cashed in 1000.0 Tk
 *  wallet.payBill("electricity", 1200.0)  prints:
 *     Sadia Islam paid the electricity bill: 1200.0 Tk
 *  wallet.payBill("internet", 800.0)      prints:
 *     Sadia Islam cannot pay the internet bill: not enough balance
 *  wallet.showBalance()                   prints:
 *     Sadia Islam (01712-345678) balance: 300.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Follow the balance: 500 + 1000 = 1500, then 1500 - 1200 = 300.
 *     The internet bill (800) is more than 300, so the else part runs
 *     and the balance stays 300.
 *     বাংলায়: ব্যালান্স: 500 + 1000 = 1500, তারপর 1500 - 1200 = 300।
 *     ইন্টারনেট বিল 800, যা 300-এর বেশি, তাই else অংশ চলে আর
 *     ব্যালান্স 300-ই থাকে।
 *
 *  2. The object REMEMBERS its state. cashIn() and payBill() change the
 *     balance field, and the next method call sees the new value.
 *     বাংলায়: অবজেক্ট নিজের অবস্থা মনে রাখে। cashIn() আর payBill()
 *     balance ফিল্ড বদলায়, আর পরের মেথড কল সেই নতুন মানটাই দেখে।
 *
 *  3. A double always prints at least one digit after the point, so
 *     1000.0 prints as "1000.0", not "1000".
 *     বাংলায়: double সবসময় দশমিকের পরে অন্তত একটা অঙ্ক দেখায়, তাই
 *     1000.0 ছাপা হয় "1000.0"।
 *
 *  4. The test is  amount <= balance, so paying EXACTLY the whole balance
 *     is allowed (the balance becomes 0.0).
 *     বাংলায়: শর্তটা <=, তাই ঠিক পুরো ব্যালান্সের সমান বিলও দেওয়া যায়
 *     (তখন ব্যালান্স হয় 0.0)।
 */
