// =============================================================
// NationwideDelivery: a CONCRETE CREATOR (Practice.java, Example 3).
// Between cities, a covered van carries more.
// =============================================================

public class NationwideDelivery extends DeliveryService {

    @Override
    protected DeliveryVehicle createVehicle() {
        return new CoveredVan();
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java NationwideDelivery.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: NationwideDelivery
 *
 *  That is NOT a bug. NationwideDelivery has no main() method.
 *  Practice.java uses it (Example 3), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। NationwideDelivery-তে main() নেই।
 *  Practice.java (Example 3) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints nothing itself: createVehicle() just returns a new
 *  CoveredVan. Because of that choice,
 *  nationwide.shipOrder("Office chair", "Agrabad, Chattogram")  prints:
 *     Packing "Office chair"...
 *       Covered van drives down the highway to Agrabad, Chattogram with "Office chair"
 *       Delivered. Tracking SMS sent to the customer.
 *  (lines 1 and 3 come from DeliveryService, line 2 from CoveredVan)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Compare with CityDelivery: the two classes differ in ONE line
 *     (new CoveredVan() instead of new Motorbike()), and that one line
 *     changes the middle line of the output.
 *     বাংলায়: CityDelivery-র সাথে তুলনা করো: পার্থক্য মাত্র এক লাইনে
 *     (new CoveredVan()), আর সেই এক লাইনই আউটপুটের মাঝের লাইন বদলে দেয়।
 *
 *  2. The "Packing" and "Delivered" lines are the same as in the city
 *     order, because shipOrder() is inherited, not rewritten.
 *     বাংলায়: "Packing" আর "Delivered" লাইন city অর্ডারের মতোই, কারণ
 *     shipOrder() নতুন করে লেখা হয়নি, DeliveryService থেকে পাওয়া।
 */
