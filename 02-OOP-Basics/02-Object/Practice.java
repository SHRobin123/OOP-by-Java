// =============================================================
// Topic 02: Object (more practice examples)
//
// Classes used here, each in its own file in this folder:
//   UserProfile.java, Customer.java, ShoppingCart.java, Driver.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Social media: independent objects ----------
        // Three objects from ONE class. Each has its own followers and posts.
        UserProfile nusrat = new UserProfile("nusrat_codes");
        UserProfile rafi = new UserProfile("rafi_dev");
        UserProfile tasnim = new UserProfile("tasnim.bd");

        nusrat.publishPost();
        nusrat.gainFollower();
        nusrat.gainFollower();
        rafi.publishPost();
        rafi.publishPost();
        // tasnim does nothing: her numbers stay at 0

        System.out.println("=== Example 1: Independent Profiles ===");
        nusrat.show();
        rafi.show();
        tasnim.show();
        System.out.println();

        // ---------- Example 2: E-commerce: default field values ----------
        // Customer has no constructor, so new Customer() leaves every
        // field at its default value until we set it.
        Customer customer = new Customer();

        System.out.println("=== Example 2: Default Values ===");
        System.out.println("Before: " + customer.name + ", " + customer.orderCount + " orders, "
                + customer.walletBalance + " Tk, premium: " + customer.isPremium);

        customer.name = "Farhan Kabir";     // fill the fields with the dot operator
        customer.orderCount = 4;
        customer.walletBalance = 250.0;
        customer.isPremium = true;

        System.out.println("After : " + customer.name + ", " + customer.orderCount + " orders, "
                + customer.walletBalance + " Tk, premium: " + customer.isPremium);
        System.out.println();

        // ---------- Example 3: Two references to ONE object ----------
        // A family shares one cart from two phones. There is only ONE
        // "new", so there is only ONE cart object.
        ShoppingCart familyCart = new ShoppingCart("Family");
        ShoppingCart momsPhone = familyCart;    // same address, same cart
        ShoppingCart sonsPhone = familyCart;    // same address, same cart

        System.out.println("=== Example 3: One Shared Cart ===");
        momsPhone.addItem("Rice 5kg", 420.0);
        sonsPhone.addItem("Cricket Ball", 350.0);
        familyCart.show();                      // sees BOTH items
        System.out.println();

        // ---------- Example 4: Ride sharing: null and the safe check ----------
        // Before a driver accepts the ride, there is no Driver object yet.
        Driver assignedDriver = null;

        System.out.println("=== Example 4: Waiting for a Driver ===");
        if (assignedDriver == null) {
            System.out.println("Searching for a driver...");
        }

        assignedDriver = new Driver("Jamal Mia", "Motorbike", 4.8);   // a driver accepted

        if (assignedDriver != null) {           // safe: only use it if it exists
            assignedDriver.show();
        }
        System.out.println();

        // ---------- Example 5: Same object, or just the same data? ----------
        // == on objects asks: "do both references point to the SAME object?"
        UserProfile first = new UserProfile("guest_user");
        UserProfile second = new UserProfile("guest_user");   // a different object
        UserProfile third = first;                             // the same object

        System.out.println("=== Example 5: Comparing References ===");
        System.out.println("first == second : " + (first == second));   // false
        System.out.println("first == third  : " + (first == third));    // true

        third.gainFollower();                   // changes first too
        first.show();
        second.show();
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Independent Profiles ===
 *     @nusrat_codes | posts: 1 | followers: 2
 *     @rafi_dev | posts: 2 | followers: 0
 *     @tasnim.bd | posts: 0 | followers: 0
 *
 *     === Example 2: Default Values ===
 *     Before: null, 0 orders, 0.0 Tk, premium: false
 *     After : Farhan Kabir, 4 orders, 250.0 Tk, premium: true
 *
 *     === Example 3: One Shared Cart ===
 *     Added Rice 5kg (420.0 Tk)
 *     Added Cricket Ball (350.0 Tk)
 *     Family cart: 2 items, total 770.0 Tk
 *
 *     === Example 4: Waiting for a Driver ===
 *     Searching for a driver...
 *     Driver: Jamal Mia | Motorbike | rating 4.8
 *
 *     === Example 5: Comparing References ===
 *     first == second : false
 *     first == third  : true
 *     @guest_user | posts: 0 | followers: 1
 *     @guest_user | posts: 0 | followers: 0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: three objects from ONE class keep separate numbers.
 *     nusrat: 1 post, 2 followers. rafi: 2 posts, 0 followers. tasnim
 *     did nothing, so she shows 0 and 0 (int fields start at 0).
 *     বাংলায়: একই ক্লাস থেকে তিনটা অবজেক্ট, কিন্তু প্রত্যেকের হিসাব
 *     আলাদা। tasnim কিছুই করেনি, তাই তার সব মান 0 (int-এর default)।
 *
 *  2. Example 2: the "Before" line shows the DEFAULT values:
 *     String -> null, int -> 0, double -> 0.0, boolean -> false.
 *     "null" means there is no String object yet. new Customer() works
 *     because Customer has no constructor, so Java adds an empty one.
 *     বাংলায়: "Before" লাইনে default মানগুলো দেখা যায়: String হলে
 *     null, int হলে 0, double হলে 0.0, boolean হলে false। Customer-এ
 *     কোনো কনস্ট্রাক্টর নেই, তাই Java নিজেই একটা খালি কনস্ট্রাক্টর
 *     দিয়ে দেয়, আর new Customer() কাজ করে।
 *
 *  3. Example 3: there is only ONE "new", so there is only ONE cart.
 *     momsPhone, sonsPhone and familyCart are three names for it. That
 *     is why show() sees both items: 2 items, 420.0 + 350.0 = 770.0.
 *     বাংলায়: new মাত্র একবার, তাই কার্টও একটাই। তিনটা নাম একই
 *     কার্টকে দেখায়, তাই show() দুটো আইটেমই দেখে: মোট 770.0।
 *
 *  4. Example 4: "Searching for a driver..." prints because
 *     assignedDriver is still null. After "new Driver(...)" it is not
 *     null any more, so the safe check lets show() run.
 *     বাংলায়: শুরুতে assignedDriver null, তাই "Searching..." ছাপা হয়।
 *     new Driver(...) দেওয়ার পর সেটা আর null নয়, তাই show() চলে।
 *
 *  5. Example 5: == compares ADDRESSES, not data. first and second have
 *     the same username, but they are two different objects: false.
 *     third = first copies the address: true. third.gainFollower()
 *     changes first's object, so the first "@guest_user" line shows
 *     followers: 1, and the second line (the object second) shows 0.
 *     বাংলায়: অবজেক্টে == ঠিকানা মেলায়, ডেটা নয়। first আর second-এর
 *     নাম এক হলেও তারা আলাদা অবজেক্ট, তাই false। third আর first একই
 *     অবজেক্ট, তাই true; third দিয়ে follower বাড়ালে first-এরও বাড়ে
 *     (followers: 1), কিন্তু second-এর থাকে 0।
 */
