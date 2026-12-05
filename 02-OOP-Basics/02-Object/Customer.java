// =============================================================
// Topic 02: Object
// File: Customer.java  (model class used by Practice.java)
//
// A customer of an online shop. This class has NO constructor,
// so Java quietly provides an empty one: new Customer() works,
// and every field starts with its DEFAULT value.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class Customer {

    String name;            // default: null
    int orderCount;         // default: 0
    double walletBalance;   // default: 0.0
    boolean isPremium;      // default: false
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Customer.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Customer
 *
 *  That is NOT a bug. Customer is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Customer একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  NOTHING. Customer has no methods, so it cannot print anything. It
 *  only provides DATA: four fields. Practice prints those fields:
 *
 *  before the fields are set:
 *     Before: null, 0 orders, 0.0 Tk, premium: false
 *  after the fields are set with the dot operator:
 *     After : Farhan Kabir, 4 orders, 250.0 Tk, premium: true
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Customer has NO constructor, so Java quietly adds an empty one:
 *         Customer() { }
 *     That is why  new Customer()  works. Java adds it ONLY when the
 *     class has no constructor at all (more in 05-Constructors).
 *     বাংলায়: Customer-এ কোনো কনস্ট্রাক্টর নেই, তাই Java নিজেই একটা খালি
 *     কনস্ট্রাক্টর যোগ করে, আর new Customer() কাজ করে। এটা হয় শুধু
 *     তখনই, যখন ক্লাসে একটাও কনস্ট্রাক্টর লেখা থাকে না।
 *
 *  2. The "Before" line shows the default values of fields:
 *     String -> null, int -> 0, double -> 0.0, boolean -> false.
 *     null means "no String object yet"; it is not the text "null".
 *     বাংলায়: "Before" লাইনে ফিল্ডের default মান দেখা যায়। null মানে
 *     এখনো কোনো String অবজেক্ট নেই; এটা "null" নামের কোনো লেখা নয়।
 *
 *  3. Practice fills the fields from outside with the dot operator
 *     (customer.name = "Farhan Kabir";). A constructor would do this in
 *     one line, but this class doesn't have one.
 *     বাংলায়: Practice বাইরে থেকে ডট দিয়ে একটা একটা করে ফিল্ড ভরে।
 *     কনস্ট্রাক্টর থাকলে এক লাইনেই হতো, কিন্তু এই ক্লাসে সেটা নেই।
 */
