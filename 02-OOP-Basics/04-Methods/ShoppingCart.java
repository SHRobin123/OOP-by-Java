// =============================================================
// Topic 04: Methods
// Model class: ShoppingCart (used by Practice.java, Examples 3 and 5)
//
// Shows METHOD OVERLOADING: two addItem() methods with the
// same name but different parameter lists.
// =============================================================

public class ShoppingCart {

    // ---------- Attributes ----------
    String customerName;
    int itemCount;
    double totalPrice;

    // ---------- Methods ----------

    // addItem VERSION 1: (String, double) -> buy ONE piece
    void addItem(String product, double price) {
        addItem(product, price, 1);          // reuse VERSION 2 with quantity 1
    }

    // addItem VERSION 2: (String, double, int) -> buy several pieces
    void addItem(String product, double price, int quantity) {
        if (quantity <= 0) {
            System.out.println("Can't add " + quantity + " x " + product + ": quantity must be at least 1.");
        } else {
            itemCount = itemCount + quantity;
            totalPrice = totalPrice + price * quantity;
            System.out.println("Added " + quantity + " x " + product + " (" + price + " Tk each)");
        }
    }

    // Returns the total price of the items
    double getTotal() {
        return totalPrice;
    }

    // Returns the delivery charge: free delivery for orders of 1000 Tk or more
    double getDeliveryCharge() {
        if (totalPrice >= 1000) {
            return 0;
        } else {
            return 60;
        }
    }

    // Prints a summary. Calls two returning methods of the same object.
    void checkout() {
        System.out.println("Customer : " + customerName);
        System.out.println("Items    : " + itemCount);
        System.out.println("Subtotal : " + getTotal() + " Tk");
        System.out.println("Delivery : " + getDeliveryCharge() + " Tk");
        System.out.println("To pay   : " + (getTotal() + getDeliveryCharge()) + " Tk");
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
 *  OUTPUT that THIS class produces (Examples 3 and 5 of  java Practice.java)
 * =====================================================================
 *
 *  cart.addItem("USB Cable", 250.0)  (VERSION 1 -> VERSION 2) prints:
 *     Added 1 x USB Cable (250.0 Tk each)
 *  cart.addItem("Notebook", 120.0, 3)  (VERSION 2) prints:
 *     Added 3 x Notebook (120.0 Tk each)
 *  cart.addItem("Pen", 20.0, 0)  (refused) prints:
 *     Can't add 0 x Pen: quantity must be at least 1.
 *  cart.checkout()  (first time) prints:
 *     Customer : Arif Hossain
 *     Items    : 4
 *     Subtotal : 610.0 Tk
 *     Delivery : 60.0 Tk
 *     To pay   : 670.0 Tk
 *  cart.addItem("Power Bank", 1200.0)  prints:
 *     Added 1 x Power Bank (1200.0 Tk each)
 *  cart.checkout()  (second time) prints:
 *     Customer : Arif Hossain
 *     Items    : 5
 *     Subtotal : 1810.0 Tk
 *     Delivery : 0.0 Tk
 *     To pay   : 1810.0 Tk
 *
 *  getTotal() and getDeliveryCharge() print nothing; they return
 *  numbers. In Example 5, cart.getTotal() gives Practice 1810.0.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. OVERLOADING: addItem(String, double) and
 *     addItem(String, double, int). Java chooses by the number of
 *     arguments. VERSION 1 does not copy code; it calls VERSION 2 with
 *     quantity 1.
 *     বাংলায়: একই নামে দুটো addItem, parameter সংখ্যা আলাদা। Java
 *     argument গুনে ঠিক করে কোনটা চলবে। VERSION 1 নিজে কিছু না করে
 *     quantity 1 দিয়ে VERSION 2 কল করে।
 *
 *  2. getDeliveryCharge() says  return 0;  and  return 60;  but the
 *     method's type is double, so they print as 0.0 and 60.0.
 *     বাংলায়: return 0 আর return 60 লেখা, কিন্তু মেথডের টাইপ double,
 *     তাই ছাপা হয় 0.0 আর 60.0।
 *
 *  3. Items is 4 (1 + 3): the refused Pen is not counted. The test is
 *     totalPrice >= 1000, so exactly 1000 Tk already gets free
 *     delivery.
 *     বাংলায়: বাতিল হওয়া Pen গোনা হয়নি, তাই Items 4। শর্ত >= 1000,
 *     তাই ঠিক 1000 টাকা হলেও ডেলিভারি ফ্রি।
 *
 *  4. The brackets in  (getTotal() + getDeliveryCharge())  matter.
 *     Without them, Java joins the numbers as TEXT, and the first
 *     checkout really prints:
 *         To pay   : 610.060.0 Tk
 *     বাংলায়: এখানে ব্র্যাকেট খুব জরুরি। ব্র্যাকেট না দিলে String-এর পরে
 *     + থাকায় Java সংখ্যা দুটো যোগ না করে লেখার মতো জুড়ে দেয়:
 *     "610.060.0"।
 */
