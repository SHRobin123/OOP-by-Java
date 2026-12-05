// =============================================================
// Topic 02: Object
// File: Driver.java  (model class used by Practice.java)
//
// A driver in a ride-sharing app.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class Driver {

    String name;
    String vehicle;
    double rating;

    Driver(String driverName, String driverVehicle, double driverRating) {
        name = driverName;
        vehicle = driverVehicle;
        rating = driverRating;
    }

    void show() {
        System.out.println("Driver: " + name + " | " + vehicle + " | rating " + rating);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Driver.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Driver
 *
 *  That is NOT a bug. Driver is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Driver একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  assignedDriver.show()  prints:
 *     Driver: Jamal Mia | Motorbike | rating 4.8
 *
 *  The line "Searching for a driver..." is printed by Practice, not by
 *  this class: at that moment no Driver object exists yet.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. A method needs a real object to run on. assignedDriver starts as
 *     null, so Practice calls show() only inside
 *     if (assignedDriver != null). Calling it while it is still null
 *     crashes the program (one long line):
 *         Exception in thread "main" java.lang.NullPointerException:
 *         Cannot invoke "Driver.show()" because "<local8>" is null
 *     বাংলায়: মেথড চালাতে আসল অবজেক্ট লাগে। assignedDriver শুরুতে null,
 *     তাই Practice আগে != null পরীক্ষা করে তারপর show() কল করে। null
 *     অবস্থায় কল করলে প্রোগ্রাম NullPointerException দিয়ে ক্র্যাশ করে।
 *
 *  2. The constructor parameters (driverName, driverVehicle,
 *     driverRating) have different names from the fields, so plain
 *     name = driverName; works. 05-Constructors shows the "this." way.
 *     বাংলায়: parameter-এর নাম ফিল্ডের নাম থেকে আলাদা, তাই সরাসরি
 *     name = driverName; লিখলেই চলে। this. দিয়ে লেখা শিখবে
 *     05-Constructors-এ।
 */
