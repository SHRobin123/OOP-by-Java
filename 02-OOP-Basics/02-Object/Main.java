// =============================================================
// Topic 02: Object (and the Main class)
// Example: bank accounts as objects
//
// This file is the MAIN CLASS: it holds main(), creates objects
// from the BankAccount class (BankAccount.java) and uses them.
//
// How to run (from this folder):
//   java Main.java
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create two objects with "new"
        // rahimAccount and karimAccount are REFERENCE variables:
        // each one stores the address of an object on the heap.
        BankAccount rahimAccount = new BankAccount("Rahim Uddin", 1001);
        BankAccount karimAccount = new BankAccount("Karim Hossain", 1002);

        System.out.println("=== Two new accounts ===");
        rahimAccount.showDetails();     // balance 0.0: the default value
        karimAccount.showDetails();

        // STEP 2: Use the dot operator to call methods on each object
        // Each object changes only its OWN balance.
        System.out.println();
        System.out.println("=== Transactions ===");
        rahimAccount.deposit(5000);
        karimAccount.deposit(12000);
        rahimAccount.withdraw(1500);
        karimAccount.withdraw(20000);   // more than Karim has: refused

        // STEP 3: The dot operator also reads fields directly
        System.out.println();
        System.out.println("=== Reading fields ===");
        System.out.println("Rahim's balance : " + rahimAccount.balance);
        System.out.println("Karim's balance : " + karimAccount.balance);

        // STEP 4: Two references, ONE object
        // No "new" here, so no new object is created: jointAccount
        // gets a copy of the ADDRESS stored in rahimAccount.
        System.out.println();
        System.out.println("=== Two references, one object ===");
        BankAccount jointAccount = rahimAccount;
        jointAccount.deposit(2000);     // deposit through jointAccount ...
        rahimAccount.showDetails();     // ... and rahimAccount sees it too
        System.out.println("jointAccount == rahimAccount ? " + (jointAccount == rahimAccount));
        System.out.println("karimAccount == rahimAccount ? " + (karimAccount == rahimAccount));

        // STEP 5: null means "points to no object at all"
        System.out.println();
        System.out.println("=== null ===");
        BankAccount closedAccount = null;
        if (closedAccount == null) {
            System.out.println("closedAccount points to no object.");
        }
        // closedAccount.showDetails();  // would crash: NullPointerException
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Two new accounts ===
 *     Account 1001 | Rahim Uddin | Balance: 0.0 Tk
 *     Account 1002 | Karim Hossain | Balance: 0.0 Tk
 *
 *     === Transactions ===
 *     Rahim Uddin deposited 5000.0 Tk. Balance: 5000.0 Tk
 *     Karim Hossain deposited 12000.0 Tk. Balance: 12000.0 Tk
 *     Rahim Uddin withdrew 1500.0 Tk. Balance: 3500.0 Tk
 *     Karim Hossain tried to withdraw 20000.0 Tk: insufficient balance!
 *
 *     === Reading fields ===
 *     Rahim's balance : 3500.0
 *     Karim's balance : 12000.0
 *
 *     === Two references, one object ===
 *     Rahim Uddin deposited 2000.0 Tk. Balance: 5500.0 Tk
 *     Account 1001 | Rahim Uddin | Balance: 5500.0 Tk
 *     jointAccount == rahimAccount ? true
 *     karimAccount == rahimAccount ? false
 *
 *     === null ===
 *     closedAccount points to no object.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Main.java is the MAIN CLASS: it has main(), so the program starts
 *     here. It creates the objects and tells them what to do.
 *     BankAccount.java is the MODEL class: it has NO main(), so
 *     "java BankAccount.java" fails with:
 *         error: can't find main(String[]) or main() method in class: BankAccount
 *     Always run "java Main.java". Java compiles BankAccount.java for you.
 *     বাংলায়: Main.java হলো Main class: এতে main() আছে, তাই প্রোগ্রাম
 *     এখান থেকে শুরু হয়, আর এখানেই অবজেক্ট তৈরি ও ব্যবহার করা হয়।
 *     BankAccount.java হলো model class, এতে main() নেই; তাই সেটা সরাসরি
 *     রান করলে ওপরের error আসে। সবসময় java Main.java রান করো।
 *
 *  2. Both new accounts show "Balance: 0.0". The constructor sets only
 *     ownerName and accountNumber. Nobody set balance, so it keeps the
 *     DEFAULT value of a double field: 0.0.
 *     বাংলায়: কনস্ট্রাক্টর শুধু নাম আর অ্যাকাউন্ট নম্বর সেট করে।
 *     balance কেউ সেট করেনি, তাই double ফিল্ডের default মান 0.0 থাকে।
 *
 *  3. The code says deposit(5000), but the output says "5000.0". The
 *     parameter amount is a double, so Java turns 5000 into 5000.0, and
 *     a double always prints with at least one digit after the point.
 *     বাংলায়: parameter amount হলো double, তাই 5000 পাঠালেও সেটা
 *     5000.0 হয়ে যায়, আর double সবসময় দশমিকসহ ছাপা হয়।
 *
 *  4. Each object changes only its OWN balance. Rahim: 0 + 5000 - 1500
 *     = 3500.0. Karim asks for 20000 but has only 12000, so the else
 *     part runs and his balance stays 12000.0. STEP 3 reads the same
 *     values straight from the fields (rahimAccount.balance).
 *     বাংলায়: প্রতিটি অবজেক্ট শুধু নিজের balance বদলায়। Rahim-এর
 *     3500.0 থাকে; Karim-এর কাছে 12000 আছে, তাই 20000 তোলা যায় না,
 *     else অংশ চলে আর তার balance 12000.0-ই থাকে।
 *
 *  5. STEP 4 has no "new", so NO new object is made. jointAccount gets
 *     a copy of the ADDRESS in rahimAccount: two names, ONE object.
 *     That is why the deposit line says "Rahim Uddin deposited 2000.0"
 *     and Rahim's balance becomes 3500 + 2000 = 5500.0. For objects,
 *     == asks "same object?": true for jointAccount, false for Karim.
 *     বাংলায়: এখানে new নেই, তাই নতুন অবজেক্ট তৈরি হয়নি; jointAccount
 *     শুধু rahimAccount-এর ঠিকানা কপি করেছে। দুই নাম, একই অবজেক্ট। তাই
 *     jointAccount দিয়ে জমা দিলেও Rahim-এর balance 5500.0 হয়। অবজেক্টে
 *     == দেখে দুটো একই অবজেক্ট কি না: jointAccount-এর জন্য true,
 *     Karim-এর জন্য false।
 *
 *  6. null means "points to no object". If you remove the // in front
 *     of closedAccount.showDetails(), all the lines above still print,
 *     and then the program crashes with (one long line):
 *         Exception in thread "main" java.lang.NullPointerException:
 *         Cannot invoke "BankAccount.showDetails()" because "<local4>" is null
 *     "<local4>" is just local variable number 4: closedAccount. Java
 *     shows the real name only if you compile with javac -g.
 *     বাংলায়: null মানে কোনো অবজেক্ট নেই। closedAccount.showDetails()
 *     লাইনের // মুছে দিলে ওপরের সব লাইন ছাপা হবে, তারপর প্রোগ্রাম
 *     NullPointerException দিয়ে ক্র্যাশ করবে। "<local4>" মানে ৪ নম্বর
 *     local variable, অর্থাৎ closedAccount।
 */
