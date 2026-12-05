// =============================================================
// Project 01 · Bank Management System
// InterestBearing.java: the contract for accounts that earn interest
// =============================================================

// An interface is a CONTRACT: "any account that earns interest must be
// able to do these two things". It says WHAT, not HOW. SavingsAccount
// signs the contract with "implements InterestBearing"; CurrentAccount
// does not, because current accounts earn no interest.
public interface InterestBearing {

    // The yearly rate as a fraction: 0.06 means 6% per year
    double getAnnualInterestRate();

    // Adds one month of interest to the balance and returns the amount added
    double addMonthlyInterest();
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java InterestBearing.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: InterestBearing
 *
 *  That is NOT a bug. InterestBearing is an interface (a contract) with
 *  no main(). Main.java uses it directly (section 7), and Practice.java
 *  uses it through the Bank (option 7). Run one of them instead:
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। InterestBearing একটা interface (চুক্তি), এতে
 *  main() নেই। Main সরাসরি আর Practice ব্যাংকের মাধ্যমে এটা ব্যবহার করে।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  An interface prints NOTHING and has no code to run. It only promises
 *  two methods; SavingsAccount supplies the code.
 *
 *  saver.getAnnualInterestRate() returns 0.06; Main multiplies by 100:
 *     Savings interest rate: 6.0% per year
 *  addMonthlyInterest() on each saver, added up by the Bank:
 *     [OK] Interest paid this month: Tk 287.50 (current accounts earn none)
 *  java Practice.java, option 7 (Rahim 35.00 + Sadia 15.00):
 *     [OK] Monthly interest added. Total paid: Tk 50.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "6.0%" and not "6%": 0.06 * 100 is a double, and a double always
 *     prints at least one digit after the point.
 *     বাংলায়: 0.06 * 100 একটা double, আর double সবসময় দশমিকের পরে অন্তত
 *     একটা অঙ্ক দেখায়, তাই "6.0%"।
 *
 *  2. An interface variable can hold the object ( InterestBearing saver
 *     = nusrat; ), but you cannot create an interface itself:
 *     new InterestBearing()  gives:
 *         error: InterestBearing is abstract; cannot be instantiated
 *     বাংলায়: interface টাইপের ভেরিয়েবলে অবজেক্ট রাখা যায়, কিন্তু
 *     interface-এর নিজের অবজেক্ট বানানো যায় না।
 *
 *  3. Through an Account variable the interest method is invisible:
 *     Account a = nusrat; a.addMonthlyInterest();  gives:
 *         error: cannot find symbol
 *           symbol:   method addMonthlyInterest()
 *           location: variable a of type Account
 *     So the Bank asks  account instanceof InterestBearing saver  first.
 *     বাংলায়: Account টাইপের ভেরিয়েবল দিয়ে এই মেথড দেখা যায় না, তাই
 *     Bank আগে instanceof দিয়ে যাচাই করে।
 */
