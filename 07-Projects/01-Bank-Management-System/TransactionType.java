// =============================================================
// Project 01 · Bank Management System
// TransactionType.java: the fixed list of transaction kinds
// =============================================================

// An enum is a type with a FIXED set of constant values.
// A transaction can only be one of these three kinds, so a typo such as
// TransactionType.DEPOSITT is caught by the compiler, not at runtime.
public enum TransactionType {
    DEPOSIT,      // money comes in (cash, salary, opening deposit)
    WITHDRAWAL,   // money goes out
    INTEREST      // money the bank adds to a savings account
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java TransactionType.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: TransactionType
 *
 *  That is NOT a bug. TransactionType is an enum (a fixed list of
 *  values) with no main(). Account and Transaction use it, and its
 *  values appear in the statements of these files (Main section 8,
 *  Practice option 5):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। TransactionType একটা enum (নির্দিষ্ট কিছু
 *  মানের তালিকা), এতে main() নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  An enum prints NOTHING itself. It gives three values, and each one
 *  shows up by NAME when a Transaction is printed:
 *
 *  TransactionType.DEPOSIT     appears as "DEPOSIT":
 *     T0001  DEPOSIT     Tk   5,000.00  balance Tk   5,000.00  Opening deposit
 *  TransactionType.WITHDRAWAL  appears as "WITHDRAWAL":
 *     T0006  WITHDRAWAL  Tk   3,000.00  balance Tk   4,500.00  ATM withdrawal
 *  TransactionType.INTEREST    appears as "INTEREST":
 *     T0011  INTEREST    Tk      22.50  balance Tk   4,522.50  Monthly interest
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Printing an enum value prints its name exactly as written in the
 *     enum, in capital letters.
 *     বাংলায়: enum-এর মান ছাপলে enum-এ যেভাবে লেখা, ঠিক সেই নামটাই
 *     (বড় হাতের অক্ষরে) ছাপা হয়।
 *
 *  2. A typo is caught by the compiler.  TransactionType.DEPOSITT  gives:
 *         error: cannot find symbol
 *           symbol:   variable DEPOSITT
 *           location: class TransactionType
 *     With a String "DEPOSITT" there would be no error at all.
 *     বাংলায়: বানান ভুল হলে কম্পাইলারই ধরে ফেলে; String ব্যবহার করলে
 *     কোনো error আসত না, ভুলটা লুকিয়ে থাকত।
 *
 *  3. WITHDRAWAL has 10 letters, the longest name, which is why
 *     Transaction uses "%-10s": DEPOSIT gets 3 extra spaces and the
 *     amounts still line up.
 *     বাংলায়: WITHDRAWAL সবচেয়ে লম্বা নাম (১০ অক্ষর), তাই "%-10s"
 *     ব্যবহার করা হয়েছে, যাতে কলাম সোজা থাকে।
 */
