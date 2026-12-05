// =============================================================
// Topic 02: Object
// File: ShoppingCart.java  (model class used by Practice.java)
//
// A shopping cart in an e-commerce app.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class ShoppingCart {

    String ownerName;
    int itemCount;      // starts at 0
    double total;       // starts at 0.0

    ShoppingCart(String owner) {
        ownerName = owner;
    }

    void addItem(String item, double price) {
        itemCount = itemCount + 1;
        total = total + price;
        System.out.println("Added " + item + " (" + price + " Tk)");
    }

    void show() {
        System.out.println(ownerName + " cart: " + itemCount + " items, total " + total + " Tk");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ShoppingCart.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ShoppingCart
 *
 *  That is NOT a bug. ShoppingCart is a blueprint with no main()
 *  method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ShoppingCart একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  momsPhone.addItem("Rice 5kg", 420.0)       prints:
 *     Added Rice 5kg (420.0 Tk)
 *  sonsPhone.addItem("Cricket Ball", 350.0)   prints:
 *     Added Cricket Ball (350.0 Tk)
 *  familyCart.show()                          prints:
 *     Family cart: 2 items, total 770.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Practice has only ONE  new ShoppingCart("Family"), so there is
 *     only ONE cart object. momsPhone and sonsPhone hold its address,
 *     so both items land in the same cart: 2 items, 770.0 Tk.
 *     বাংলায়: new মাত্র একবার, তাই কার্টও একটাই। momsPhone আর sonsPhone
 *     একই কার্টের ঠিকানা রাখে, তাই দুটো আইটেমই একই কার্টে যায়।
 *
 *  2. The constructor sets only ownerName. itemCount starts at 0 and
 *     total at 0.0 (default values); addItem() then adds to them.
 *     বাংলায়: কনস্ট্রাক্টর শুধু ownerName সেট করে; itemCount 0 আর total
 *     0.0 দিয়ে শুরু হয়, তারপর addItem() সেগুলো বাড়ায়।
 *
 *  3. To get two SEPARATE carts, you need two "new". Writing
 *     cart2 = cart1; never copies a cart; it only copies the address.
 *     বাংলায়: আলাদা দুটো কার্ট চাইলে দুবার new লিখতে হবে।
 *     cart2 = cart1; লিখলে কার্ট কপি হয় না, শুধু ঠিকানা কপি হয়।
 */
