// =============================================================
// DeliveryVehicle: product interface (Practice.java, Example 3).
// =============================================================

public interface DeliveryVehicle {

    void deliver(String parcel, String address);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java DeliveryVehicle.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: DeliveryVehicle
 *
 *  That is NOT a bug. (Java says "class" even for an interface.)
 *  DeliveryVehicle has no main() method. Practice.java uses it
 *  (Example 3), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। DeliveryVehicle একটা interface, এতে main()
 *  নেই (error-এ "class" লেখা থাকলেও)। Practice.java (Example 3) এটা
 *  ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  An interface prints NOTHING: deliver() has no body here. It is a
 *  contract: "every vehicle must have deliver(parcel, address)". The
 *  call  vehicle.deliver(...)  in DeliveryService prints a line from the
 *  real vehicle:
 *       Motorbike rider weaves through city traffic to Dhanmondi, Dhaka with "Rice cooker"
 *       Covered van drives down the highway to Agrabad, Chattogram with "Office chair"
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Interface methods are automatically public, so a class that
 *     implements them must write "public". If Motorbike writes only
 *     void deliver(...), it does not compile:
 *         error: deliver(String,String) in Motorbike cannot implement deliver(String,String) in DeliveryVehicle
 *           attempting to assign weaker access privileges; was public
 *     বাংলায়: interface-এর মেথড নিজে থেকেই public, তাই implement করা
 *     ক্লাসেও public লিখতে হয়। না লিখলে ওপরের error আসে।
 *
 *  2. DeliveryService only knows this interface, so a new vehicle (for
 *     example a Truck class) needs no change in shipOrder().
 *     বাংলায়: DeliveryService শুধু এই interface চেনে, তাই নতুন vehicle
 *     (যেমন Truck) যোগ করলেও shipOrder() বদলাতে হয় না।
 */
