// =============================================================
// Motorbike: concrete product (Practice.java, Example 3).
// =============================================================

public class Motorbike implements DeliveryVehicle {

    @Override
    public void deliver(String parcel, String address) {
        System.out.println("  Motorbike rider weaves through city traffic to " + address + " with \"" + parcel + "\"");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Motorbike.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Motorbike
 *
 *  That is NOT a bug. Motorbike has no main() method. Practice.java
 *  uses it through CityDelivery (Example 3), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Motorbike-এ main() নেই। Practice.java
 *  (Example 3) CityDelivery-র মাধ্যমে এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  deliver("Rice cooker", "Dhanmondi, Dhaka")  (called inside
 *  city.shipOrder) prints:
 *       Motorbike rider weaves through city traffic to Dhanmondi, Dhaka with "Rice cooker"
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The line starts with 2 spaces (inside the string), so it looks
 *     indented under "Packing ...". Inside a String,  \"  prints a
 *     double quote, which is how "Rice cooker" appears in quotes.
 *     বাংলায়: স্ট্রিংয়ের শুরুতে ২টা স্পেস, তাই লাইনটা একটু ডানে সরে
 *     থাকে। \" লিখলে একটা ডাবল কোট (") ছাপা হয়।
 *
 *  2. Practice never writes new Motorbike(): CityDelivery's
 *     createVehicle() creates it.
 *     বাংলায়: Practice কোথাও new Motorbike() লেখে না; CityDelivery-র
 *     createVehicle() এটা বানায়।
 */
