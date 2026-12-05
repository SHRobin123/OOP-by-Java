// =============================================================
// Account: a bank account (used by Practice.java, Example 5)
// =============================================================

public class Account {

    private String id;
    private String owner;
    private double balance;

    public Account(String id, String owner, double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    // Adds interest, e.g. rate 0.05 = 5%
    public void addInterest(double rate) {
        balance = balance + balance * rate;
    }

    @Override
    public String toString() {
        return id + " " + owner + ": " + balance;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Account.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Account
 *
 *  That is NOT a bug. Account is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Account একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 5 of  java Practice.java)
 * =====================================================================
 *
 *  Account prints NOTHING itself. toString() returns "id owner: balance".
 *  After removeIf, the 5% interest and the sort, Practice prints each
 *  account with it:
 *       AC-102 Karim: 8400.0
 *       AC-101 Rahim: 52500.0
 *       AC-103 Sumi: 12600.0
 *
 *  getBalance() values are added up:
 *     Money in the bank: 73500.0
 *
 *  getId() and getOwner() are used by Practice's ownerOf() search:
 *     Owner of AC-102  : Karim
 *     Owner of AC-999  : No such account
 *  ("No such account" is written in Practice, not in this class.)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. addInterest(0.05) CHANGES the object's balance:
 *     8000.0 + 8000.0 * 0.05 = 8400.0. It returns nothing (void), which
 *     is why it fits forEach: forEach just runs it on every account.
 *     বাংলায়: addInterest() অবজেক্টের balance বদলে দেয়, কিছু ফেরত দেয়
 *     না (void)। তাই forEach দিয়ে সবার ওপর চালানো যায়।
 *
 *  2. Jabbar (AC-104, balance 0.0) never appears: removeIf deleted him
 *     before anything was printed.
 *     বাংলায়: Jabbar-এর ব্যালান্স 0.0, তাই removeIf ছাপার আগেই তাকে বাদ
 *     দিয়েছে।
 *
 *  3. The IDs come out of order (AC-102, AC-101, AC-103) because the
 *     list is sorted by OWNER name (Karim, Rahim, Sumi), not by id.
 *     বাংলায়: লিস্ট সাজানো হয়েছে মালিকের নাম দিয়ে, id দিয়ে নয়; তাই id
 *     এলোমেলো দেখায়।
 */
