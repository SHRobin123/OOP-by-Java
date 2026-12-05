// =============================================================
// Topic 05: Constructors
// Model class: Order (used by Practice.java, Example 4)
//
// Constructor OVERLOADING + constructor CHAINING:
// the shorter constructors fill in the missing values and pass
// everything on to the full constructor with this(...).
// =============================================================

public class Order {

    // ---------- Attributes ----------
    String orderId;
    String product;
    double unitPrice;
    int quantity;
    String deliveryType;   // "Standard" or "Express"
    String status;         // not a parameter: every new order starts as "Placed"

    // ---------- Constructors ----------

    // FULL constructor: the only one that actually sets the fields
    Order(String orderId, String product, double unitPrice, int quantity, String deliveryType) {
        this.orderId = orderId;
        this.product = product;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.deliveryType = deliveryType;
        this.status = "Placed";
    }

    // No delivery type given -> "Standard"
    Order(String orderId, String product, double unitPrice, int quantity) {
        this(orderId, product, unitPrice, quantity, "Standard");
    }

    // No quantity given -> 1 (and then "Standard", via the constructor above)
    Order(String orderId, String product, double unitPrice) {
        this(orderId, product, unitPrice, 1);
    }

    // ---------- Methods ----------
    double getDeliveryCharge() {
        if (deliveryType.equals("Express")) {    // .equals() compares the text of two Strings
            return 120;
        } else {
            return 60;
        }
    }

    double getTotal() {
        return unitPrice * quantity + getDeliveryCharge();
    }

    void printSummary() {
        System.out.println(orderId + ": " + quantity + " x " + product + " | " + deliveryType
                + " delivery | total " + getTotal() + " Tk | " + status);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Order.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Order
 *
 *  That is NOT a bug. Order is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Order একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  order1.printSummary()  (made with 5 arguments) prints:
 *     ORD-101: 2 x Wireless Mouse | Express delivery | total 1020.0 Tk | Placed
 *  order2.printSummary()  (4 arguments, "Standard" added) prints:
 *     ORD-102: 3 x Phone Cover | Standard delivery | total 810.0 Tk | Placed
 *  order3.printSummary()  (3 arguments, 1 and "Standard" added) prints:
 *     ORD-103: 1 x Power Bank | Standard delivery | total 1560.0 Tk | Placed
 *
 *  The three constructors print nothing.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. CHAINING: order3 uses the 3-argument constructor, which calls
 *     this(..., 1) -> the 4-argument one, which calls
 *     this(..., "Standard") -> the full 5-argument one. Only the full
 *     constructor sets the fields, so that code is written once.
 *     বাংলায়: order3 প্রথমে 3-argument কনস্ট্রাক্টরে যায়, সেটা quantity 1
 *     দিয়ে 4-argument-এরটা ডাকে, সেটা "Standard" দিয়ে full কনস্ট্রাক্টর
 *     ডাকে। শুধু full কনস্ট্রাক্টর ফিল্ড সেট করে, তাই কোড একবারই লেখা।
 *
 *  2. Totals: 450.0 x 2 + 120 = 1020.0 (Express), 250.0 x 3 + 60 =
 *     810.0, 1500.0 x 1 + 60 = 1560.0. getDeliveryCharge() returns 120
 *     or 60, which become doubles, so every total ends in ".0".
 *     বাংলায়: Express-এ ডেলিভারি 120, বাকিগুলোতে 60। মেথডের টাইপ
 *     double, তাই সব মোটের শেষে ".0" থাকে।
 *
 *  3. deliveryType.equals("Express") compares the TEXT of two Strings.
 *     Use .equals() for Strings, not ==.
 *     বাংলায়: দুটো String-এর লেখা মেলাতে .equals() ব্যবহার করো, == নয়।
 *
 *  4. A wrong number of arguments matches NO constructor. For example
 *     new Order("ORD-103", "Power Bank")  gives:
 *         Practice.java:67: error: no suitable constructor found for Order(String,String)
 *     and then javac lists all three constructors, each one "not
 *     applicable" because the argument lists differ in length.
 *     বাংলায়: ভুল সংখ্যক মান দিলে কোনো কনস্ট্রাক্টরের সঙ্গে মেলে না;
 *     javac তখন তিনটা কনস্ট্রাক্টরের তালিকা দেখিয়ে বলে কোনোটাই খাটে না।
 */
