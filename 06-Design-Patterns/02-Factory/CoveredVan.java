// =============================================================
// CoveredVan: concrete product (Practice.java, Example 3).
// =============================================================

public class CoveredVan implements DeliveryVehicle {

    @Override
    public void deliver(String parcel, String address) {
        System.out.println("  Covered van drives down the highway to " + address + " with \"" + parcel + "\"");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CoveredVan.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CoveredVan
 *
 *  That is NOT a bug. CoveredVan has no main() method. Practice.java
 *  uses it through NationwideDelivery (Example 3), so run that instead
 *  (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CoveredVan-এ main() নেই। Practice.java
 *  (Example 3) NationwideDelivery-র মাধ্যমে এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  deliver("Office chair", "Agrabad, Chattogram")  (called inside
 *  nationwide.shipOrder) prints:
 *       Covered van drives down the highway to Agrabad, Chattogram with "Office chair"
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The line starts with 2 spaces (inside the string), so it looks
 *     indented under "Packing ...". Inside a String,  \"  prints a
 *     double quote, which is how "Office chair" appears in quotes.
 *     বাংলায়: স্ট্রিংয়ের শুরুতে ২টা স্পেস, তাই লাইনটা একটু ডানে সরে
 *     থাকে। \" লিখলে একটা ডাবল কোট (") ছাপা হয়।
 *
 *  2. Practice never writes new CoveredVan(): NationwideDelivery's
 *     createVehicle() creates it.
 *     বাংলায়: Practice কোথাও new CoveredVan() লেখে না;
 *     NationwideDelivery-র createVehicle() এটা বানায়।
 */
