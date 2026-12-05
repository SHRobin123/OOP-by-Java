// =============================================================
// OrderIdGenerator: an EAGER Singleton for an e-commerce shop.
// Used by Practice.java (Example 1).
//
// Why a singleton? If the website and the mobile app each had
// their OWN generator, both would start at 1001 and two orders
// would get the same number.
// =============================================================

public class OrderIdGenerator {

    // Created as soon as the class is loaded
    private static final OrderIdGenerator INSTANCE = new OrderIdGenerator();

    private int nextNumber = 1001;   // the next order number to hand out

    private OrderIdGenerator() {
        // nothing to set up: the private constructor just blocks "new"
    }

    public static OrderIdGenerator getInstance() {
        return INSTANCE;
    }

    // Returns "ORD-1001", then "ORD-1002", ... never the same twice
    public String nextId() {
        String id = "ORD-" + nextNumber;
        nextNumber++;
        return id;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java OrderIdGenerator.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: OrderIdGenerator
 *
 *  That is NOT a bug. OrderIdGenerator has no main() method.
 *  Practice.java uses it (Example 1), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। OrderIdGenerator-এ main() নেই।
 *  Practice.java (Example 1) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING. Its constructor is empty, and nextId()
 *  only gives back (returns) a String:
 *     website.nextId()    returns "ORD-1001"
 *     mobileApp.nextId()  returns "ORD-1002"
 *     website.nextId()    returns "ORD-1003"
 *
 *  Practice prints those values in these lines:
 *     Website order    : ORD-1001
 *     Mobile app order : ORD-1002
 *     Website order    : ORD-1003
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. nextId() builds the id BEFORE nextNumber++, so the first id is
 *     ORD-1001, and only then does nextNumber become 1002.
 *     বাংলায়: আগে id তৈরি হয়, তারপর nextNumber++; তাই প্রথম id
 *     ORD-1001, আর তারপর nextNumber হয় 1002।
 *
 *  2. This is an EAGER singleton, but you cannot see WHEN it is created,
 *     because the constructor prints nothing. Its only job is to be
 *     private, so that nobody outside can write new OrderIdGenerator().
 *     বাংলায়: এটা eager singleton, কিন্তু কনস্ট্রাক্টর কিছু ছাপে না বলে
 *     কখন তৈরি হলো দেখা যায় না। private কনস্ট্রাক্টরের একমাত্র কাজ হলো
 *     বাইরে থেকে new OrderIdGenerator() লেখা বন্ধ করা।
 */
