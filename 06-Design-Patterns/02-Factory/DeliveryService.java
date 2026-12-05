// =============================================================
// DeliveryService: the CREATOR in the Factory METHOD pattern
// (Practice.java, Example 3).
//
// It has the shared shipping steps, but leaves ONE decision to its
// subclasses: which vehicle to create. That one abstract method is
// the "factory method".
// =============================================================

public abstract class DeliveryService {

    // The FACTORY METHOD: each subclass decides WHICH vehicle to create
    protected abstract DeliveryVehicle createVehicle();

    // A normal method that USES the factory method.
    // It works with ANY vehicle, because it only knows the interface.
    public void shipOrder(String parcel, String address) {
        System.out.println("Packing \"" + parcel + "\"...");
        DeliveryVehicle vehicle = createVehicle();   // the subclass decides
        vehicle.deliver(parcel, address);
        System.out.println("  Delivered. Tracking SMS sent to the customer.");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java DeliveryService.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: DeliveryService
 *
 *  That is NOT a bug. DeliveryService is an abstract class with no
 *  main() method. Practice.java uses it (Example 3), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। DeliveryService একটা abstract ক্লাস, এতে
 *  main() নেই। Practice.java (Example 3) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  city.shipOrder("Rice cooker", "Dhanmondi, Dhaka")  prints:
 *     Packing "Rice cooker"...
 *       Motorbike rider weaves through city traffic to Dhanmondi, Dhaka with "Rice cooker"
 *       Delivered. Tracking SMS sent to the customer.
 *
 *  nationwide.shipOrder("Office chair", "Agrabad, Chattogram")  prints:
 *     Packing "Office chair"...
 *       Covered van drives down the highway to Agrabad, Chattogram with "Office chair"
 *       Delivered. Tracking SMS sent to the customer.
 *
 *  Lines 1 and 3 are printed HERE, by shipOrder(). Line 2 is printed by
 *  the vehicle's deliver() (Motorbike or CoveredVan).
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. This is the Factory METHOD pattern: createVehicle() is abstract,
 *     so shipOrder() can be written once and still work with any
 *     vehicle. Each subclass decides WHICH vehicle; the order of the
 *     lines (Packing, vehicle line, Delivered) is always the same.
 *     বাংলায়: এটাই Factory METHOD pattern: createVehicle() abstract, তাই
 *     shipOrder() একবার লিখেই যেকোনো vehicle-এর সাথে কাজ করে। কোন
 *     vehicle হবে তা subclass ঠিক করে; লাইনের ক্রম সবসময় একই থাকে।
 *
 *  2. An abstract class cannot be created:  new DeliveryService()  gives
 *         error: DeliveryService is abstract; cannot be instantiated
 *     Create CityDelivery or NationwideDelivery instead.
 *     বাংলায়: abstract ক্লাসের অবজেক্ট বানানো যায় না; new
 *     DeliveryService() লিখলে ওপরের error আসে। CityDelivery বা
 *     NationwideDelivery বানাও।
 */
