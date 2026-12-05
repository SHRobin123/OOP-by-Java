// =============================================================
// Refundable.java (used by Main.java)
// A second, separate contract: "money can be sent back to me".
// Not every payment method can promise this.
// =============================================================

public interface Refundable {

    int REFUND_DAYS = 7;          // constant: public static final

    void refund(double amount);   // abstract: public abstract
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Refundable.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Refundable
 *
 *  That is NOT a bug. Refundable is an interface (a contract) with no
 *  main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Refundable একটা ইন্টারফেস, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Refundable prints NOTHING by itself: refund() has no body here.
 *  The refund lines come from the classes that implement it:
 *       Refunded 500.0 Tk to card ****4321. Credit left: 18000.0
 *       Refunded 500.0 Tk to wallet 01700-000111. Balance: 1000.0
 *  The first comes from CreditCard.refund(), the second from
 *  MobileWallet.refund(). The constant REFUND_DAYS appears in Main's
 *  heading:
 *     === Refunds (allowed within 7 days) ===
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The SAME call, refundables[i].refund(500.0), prints two different
 *     messages, because each class writes its own body for refund().
 *     বাংলায়: একই refund(500.0) কল দুই রকম লেখা ছাপে, কারণ প্রতিটি ক্লাস
 *     নিজের মতো করে refund() লিখেছে।
 *
 *  2. REFUND_DAYS is an int constant (public static final by default),
 *     so it prints as "7", not "7.0".
 *     বাংলায়: REFUND_DAYS একটা int constant, তাই "7.0" নয়, "7" ছাপে।
 *
 *  3. A class can implement MANY interfaces (CreditCard implements
 *     Payable, Refundable) but can extend only ONE class. CashOnDelivery
 *     did not sign this contract, so "tanvirCash is Refundable?" is
 *     false.
 *     বাংলায়: একটা ক্লাস অনেকগুলো ইন্টারফেস implement করতে পারে, কিন্তু
 *     extend করতে পারে মাত্র একটা ক্লাস। CashOnDelivery এই চুক্তি নেয়নি,
 *     তাই instanceof Refundable-এর উত্তর false।
 */
