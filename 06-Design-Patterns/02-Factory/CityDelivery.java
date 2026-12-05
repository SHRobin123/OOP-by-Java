// =============================================================
// CityDelivery: a CONCRETE CREATOR (Practice.java, Example 3).
// Inside the city, a motorbike is fastest.
// =============================================================

public class CityDelivery extends DeliveryService {

    @Override
    protected DeliveryVehicle createVehicle() {
        return new Motorbike();
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CityDelivery.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CityDelivery
 *
 *  That is NOT a bug. CityDelivery has no main() method. Practice.java
 *  uses it (Example 3), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CityDelivery-তে main() নেই। Practice.java
 *  (Example 3) এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints nothing itself: createVehicle() just returns a new
 *  Motorbike. Because of that choice,
 *  city.shipOrder("Rice cooker", "Dhanmondi, Dhaka")  prints:
 *     Packing "Rice cooker"...
 *       Motorbike rider weaves through city traffic to Dhanmondi, Dhaka with "Rice cooker"
 *       Delivered. Tracking SMS sent to the customer.
 *  (lines 1 and 3 come from DeliveryService, line 2 from Motorbike)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. CityDelivery has no shipOrder() of its own: it inherits it from
 *     DeliveryService. It only overrides ONE method, the factory method
 *     createVehicle(), to decide "motorbike".
 *     বাংলায়: CityDelivery-তে নিজের কোনো shipOrder() নেই, এটা
 *     DeliveryService থেকে পাওয়া। এটা শুধু factory method
 *     createVehicle() override করে ঠিক করে দেয়: মোটরবাইক।
 *
 *  2. Practice writes  DeliveryService city = new CityDelivery();
 *     When shipOrder() calls createVehicle(), Java runs CityDelivery's
 *     version, so the motorbike line appears.
 *     বাংলায়: ভেরিয়েবলের টাইপ DeliveryService হলেও অবজেক্টটা
 *     CityDelivery, তাই createVehicle() কল হলে CityDelivery-র ভার্সন চলে।
 */
