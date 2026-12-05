// =============================================================
// ShopSettings.java (used by Practice.java, Example 3)
// Settings for an online shop, prepared ONCE in a static block.
// =============================================================

public class ShopSettings {

    // "Blank" static final fields: no value here, so the static block
    // MUST give each of them a value exactly once.
    public static final double VAT_RATE;
    public static final double FREE_DELIVERY_LIMIT;
    private static final double[] ZONE_CHARGES;   // delivery charge per zone

    // Runs once, the first time ShopSettings is used.
    // Useful when preparing a value takes more than one simple line.
    static {
        System.out.println("[static block] Loading shop settings...");
        VAT_RATE = 0.15;
        FREE_DELIVERY_LIMIT = 3000.0;

        ZONE_CHARGES = new double[3];
        ZONE_CHARGES[0] = 60.0;    // zone 0: inside Dhaka
        ZONE_CHARGES[1] = 120.0;   // zone 1: Dhaka suburbs
        ZONE_CHARGES[2] = 150.0;   // zone 2: outside Dhaka
        System.out.println("[static block] " + ZONE_CHARGES.length + " delivery zones ready.");
    }

    private ShopSettings() {
        // only static members here, so no objects are needed
    }

    public static double getDeliveryCharge(int zone, double subtotal) {
        if (subtotal >= FREE_DELIVERY_LIMIT) {
            return 0.0;                 // big orders get free delivery
        }
        return ZONE_CHARGES[zone];
    }

    public static double calculateVat(double subtotal) {
        return subtotal * VAT_RATE;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ShopSettings.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ShopSettings
 *
 *  That is NOT a bug. ShopSettings has no main() method. Its static
 *  block does not print anything here either: it runs only when a
 *  program USES the class. Practice.java uses it (Example 3), so run
 *  that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ShopSettings-এ main() নেই। এখানে static
 *  block-এর লাইনও ছাপা হয় না, কারণ কোনো প্রোগ্রাম ক্লাসটা ব্যবহার করলে
 *  তবেই সেটা চলে। Practice.java (Example 3) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  The static block runs at the first call, ShopSettings.calculateVat(
 *  subtotal1), and prints:
 *     [static block] Loading shop settings...
 *     [static block] 3 delivery zones ready.
 *
 *  The two methods print nothing. They return:
 *      calculateVat(1200.0)          -> 180.0   (1200.0 * 0.15)
 *      getDeliveryCharge(0, 1200.0)  -> 60.0    (zone 0, under 3000)
 *      calculateVat(3500.0)          -> 525.0   (3500.0 * 0.15)
 *      getDeliveryCharge(2, 3500.0)  -> 0.0     (3500 >= 3000: free)
 *  Practice uses them to print the "Order 1 -> ..." and "Order 2 -> ..."
 *  lines.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The static block lines appear AFTER the heading "=== Example 3:
 *     Checkout (static block) ===", not at the start of the program,
 *     because the class is loaded only when it is first used. They
 *     appear only ONCE, even though ShopSettings is used four times.
 *     বাংলায়: static block-এর লাইন দুটো প্রোগ্রামের শুরুতে নয়, Example 3-এর
 *     শিরোনামের পরে আসে, কারণ প্রথম ব্যবহারের সময়ই ক্লাস লোড হয়। চারবার
 *     ব্যবহার হলেও লাইন দুটো ছাপা হয় মাত্র একবার।
 *
 *  2. VAT_RATE, FREE_DELIVERY_LIMIT and ZONE_CHARGES are "blank" static
 *     final fields, so the static block must give each one a value
 *     EXACTLY once. Forget one and you get:
 *         error: variable FREE_DELIVERY_LIMIT might not have been initialized
 *     Assign one twice and you get:
 *         error: variable VAT_RATE might already have been assigned
 *     বাংলায়: এই blank static final ফিল্ডগুলোকে static block-এ ঠিক একবার
 *     মান দিতে হয়। ভুলে গেলে বা দুবার দিলে ওপরের error আসে।
 *
 *  3. Order 2 is in zone 2 (150.0), but its delivery is 0.0, because the
 *     free-delivery test (subtotal >= 3000) is checked FIRST.
 *     বাংলায়: Order 2 zone 2-তে (150 টাকা), তবুও ডেলিভারি 0.0, কারণ
 *     আগে দেখা হয় subtotal 3000 বা তার বেশি কি না।
 */
