// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: CurrentAccount.java  (another CHILD class, used by Main.java)
//
// A current account is for businesses. It IS-A Account too, so
// Account now has two children: this is HIERARCHICAL inheritance.
// It keeps Account's normal withdraw(), but adds a business name
// and a cheque book.
// =============================================================

public class CurrentAccount extends Account {

    // ---------- New fields ----------
    private String businessName;
    private int chequeLeaves;           // how many cheques are left

    // ---------- Constructor ----------
    public CurrentAccount(String accountNumber, String holderName,
                          double openingBalance, String businessName) {
        super(accountNumber, holderName, openingBalance);   // the Account part first
        this.businessName = businessName;
        this.chequeLeaves = 0;
        System.out.println("  [CurrentAccount constructor] business: " + businessName);
    }

    // ---------- New method ----------
    public void issueChequeBook() {
        chequeLeaves = chequeLeaves + 25;
        System.out.println(getAccountNumber() + ": cheque book issued, " + chequeLeaves + " leaves");
    }

    // ---------- Overridden method ----------
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Business     : " + businessName);
        System.out.println("Cheques left : " + chequeLeaves);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CurrentAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CurrentAccount
 *
 *  That is NOT a bug. CurrentAccount is a blueprint (a CHILD class) with
 *  no main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CurrentAccount একটা ব্লুপ্রিন্ট (child
 *  ক্লাস), এতে main() নেই। Main.java এটা ব্যবহার করে, তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  new CurrentAccount("CA-3001", ...)  prints:
 *       [Account constructor] CA-3001 created for Karim Traders    (PARENT, via super)
 *       [CurrentAccount constructor] business: Karim Traders Ltd.   (THIS class)
 *
 *  current.deposit(15000)  has no code here; Account's deposit() prints:
 *     CA-3001: deposited 15000.0, balance 65000.0
 *
 *  current.issueChequeBook()  prints:
 *     CA-3001: cheque book issued, 25 leaves
 *
 *  current.displayInfo()  prints:
 *     Account No.  : CA-3001              (PARENT, via super.displayInfo())
 *     Holder       : Karim Traders        (PARENT)
 *     Balance      : 65000.0              (PARENT)
 *     Business     : Karim Traders Ltd.   (THIS class)
 *     Cheques left : 25                   (THIS class)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "Holder" and "Business" are two different values: "Karim Traders"
 *     goes to Account (holderName) through super(...), while
 *     "Karim Traders Ltd." stays in this class (businessName).
 *     বাংলায়: Holder আর Business দুটো আলাদা মান: "Karim Traders" যায়
 *     Account-এ (super দিয়ে), আর "Karim Traders Ltd." থাকে এই ক্লাসে।
 *
 *  2. Hierarchical inheritance: Account has two children. CurrentAccount
 *     does NOT override withdraw(), so it would use Account's normal
 *     rule (no 500 minimum). It also cannot use SavingsAccount's
 *     addInterest(): brothers do not share methods, only the parent's.
 *     বাংলায়: এক parent-এর দুই child। CurrentAccount withdraw() override
 *     করেনি, তাই Account-এর সাধারণ নিয়মই পাবে। SavingsAccount-এর
 *     addInterest() এটা পায় না: ভাইয়েরা শুধু parent-এর জিনিস ভাগ করে।
 *
 *  3. chequeLeaves is an int that starts at 0; issueChequeBook() adds
 *     25, so you see "25 leaves" and "Cheques left : 25" (no ".0").
 *     বাংলায়: chequeLeaves int, শুরু 0 থেকে; 25 যোগ হয়, তাই 25 ছাপা
 *     হয় (".0" ছাড়া)।
 *
 *  4. Forget super.displayInfo() in displayInfo() and there is NO error,
 *     but the first 3 lines (Account No., Holder, Balance) disappear:
 *     only "Business" and "Cheques left" are printed (tested).
 *     বাংলায়: super.displayInfo() ভুলে গেলে কোনো error আসে না, কিন্তু
 *     প্রথম ৩টা লাইন আউটপুট থেকে হারিয়ে যায়।
 */
