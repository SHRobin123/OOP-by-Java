// =============================================================
// Topic 01 (Advanced): Collections
// Example: an online shopping cart
//   - ArrayList  -> the cart (an ordered list that grows by itself)
//   - HashMap    -> the shop's price list (product name -> price)
//   - Iterator   -> removing items safely while looping
//   - Collections.sort / reverse -> ordering the cart
//
// How to run (from this folder):
//   java Main.java
// =============================================================

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create an empty cart
        // An array needs its size up front. An ArrayList starts empty
        // and grows every time we add something.
        ArrayList<String> cart = new ArrayList<>();

        System.out.println("=== STEP 1: Empty cart ===");
        System.out.println("Cart: " + cart + ", size: " + cart.size());

        // STEP 2: Add items
        // add() puts each new item at the END of the list.
        cart.add("Keyboard");
        cart.add("Mouse");
        cart.add("Headphones");
        cart.add("USB Cable");
        cart.add("Phone Case");

        System.out.println();
        System.out.println("=== STEP 2: Items added ===");
        System.out.println("Cart       : " + cart);
        System.out.println("Size       : " + cart.size());
        System.out.println("First item : " + cart.get(0));                 // indexes start at 0
        System.out.println("Last item  : " + cart.get(cart.size() - 1));   // last index = size - 1

        // STEP 3: Change and remove items
        cart.set(1, "Wireless Mouse");   // replace the item at index 1
        cart.remove("Phone Case");       // remove by VALUE
        cart.remove(0);                  // remove by INDEX ("Keyboard")

        System.out.println();
        System.out.println("=== STEP 3: Changed and removed ===");
        System.out.println("Cart            : " + cart);
        System.out.println("Has Headphones? : " + cart.contains("Headphones"));
        System.out.println("Has Keyboard?   : " + cart.contains("Keyboard"));

        // STEP 4: The shop's price list: a HashMap (key -> value)
        // Key = product name (String), value = price (Double).
        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Keyboard", 1500.0);
        prices.put("Wireless Mouse", 850.0);
        prices.put("Headphones", 2500.0);
        prices.put("USB Cable", 250.0);
        prices.put("Monitor", 18000.0);
        prices.put("USB Cable", 300.0);   // same key again: the old price is REPLACED

        System.out.println();
        System.out.println("=== STEP 4: Price list ===");
        System.out.println("Products in price list : " + prices.size());
        System.out.println("Price of USB Cable     : " + prices.get("USB Cable"));
        System.out.println("Do we sell a Laptop?   : " + prices.containsKey("Laptop"));
        System.out.println("Laptop price (default) : " + prices.getOrDefault("Laptop", 0.0));

        // STEP 5: Loop over the cart and look up each price
        cart.add("Gift Wrap");   // not in the price list, so it is free
        double total = 0;

        System.out.println();
        System.out.println("=== STEP 5: Bill ===");
        for (String item : cart) {                        // for-each: one item at a time
            double price = prices.getOrDefault(item, 0.0);  // 0.0 if the item has no price
            System.out.println("  " + item + " : " + price);
            total = total + price;
        }
        System.out.println("Total: " + total);

        // STEP 6: Budget mode: remove every item that costs more than 2000
        // We are removing WHILE looping, so we must use an Iterator.
        // (Calling cart.remove() inside a for-each loop crashes the program.)
        System.out.println();
        System.out.println("=== STEP 6: Budget mode (max 2000 per item) ===");
        Iterator<String> it = cart.iterator();
        while (it.hasNext()) {            // is there another item?
            String item = it.next();      // move to it and get it
            if (prices.getOrDefault(item, 0.0) > 2000) {
                it.remove();              // safe: the iterator removes the current item
                System.out.println("Removed: " + item);
            }
        }
        System.out.println("Cart: " + cart);

        // STEP 7: Sort and reverse with the Collections helper class
        Collections.sort(cart);           // alphabetical (A to Z)
        System.out.println();
        System.out.println("=== STEP 7: Sorting ===");
        System.out.println("Sorted   : " + cart);

        Collections.reverse(cart);        // flip the current order
        System.out.println("Reversed : " + cart);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: Empty cart ===
 *     Cart: [], size: 0
 *
 *     === STEP 2: Items added ===
 *     Cart       : [Keyboard, Mouse, Headphones, USB Cable, Phone Case]
 *     Size       : 5
 *     First item : Keyboard
 *     Last item  : Phone Case
 *
 *     === STEP 3: Changed and removed ===
 *     Cart            : [Wireless Mouse, Headphones, USB Cable]
 *     Has Headphones? : true
 *     Has Keyboard?   : false
 *
 *     === STEP 4: Price list ===
 *     Products in price list : 5
 *     Price of USB Cable     : 300.0
 *     Do we sell a Laptop?   : false
 *     Laptop price (default) : 0.0
 *
 *     === STEP 5: Bill ===
 *       Wireless Mouse : 850.0
 *       Headphones : 2500.0
 *       USB Cable : 300.0
 *       Gift Wrap : 0.0
 *     Total: 3650.0
 *
 *     === STEP 6: Budget mode (max 2000 per item) ===
 *     Removed: Headphones
 *     Cart: [Wireless Mouse, USB Cable, Gift Wrap]
 *
 *     === STEP 7: Sorting ===
 *     Sorted   : [Gift Wrap, USB Cable, Wireless Mouse]
 *     Reversed : [Wireless Mouse, USB Cable, Gift Wrap]
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. A list prints itself with square brackets and commas, because
 *     ArrayList has its own toString(). An EMPTY list prints as [].
 *     That is why the very first line is  Cart: [], size: 0
 *     বাংলায়: ArrayList-এর নিজের toString() আছে, তাই println করলে
 *     [a, b, c] আকারে ছাপে। খালি লিস্ট ছাপে [], আর size হয় 0।
 *
 *  2. STEP 3, one call at a time (the order matters):
 *         start: [Keyboard, Mouse, Headphones, USB Cable, Phone Case]
 *         set(1, "Wireless Mouse")  ->  "Mouse" becomes "Wireless Mouse"
 *         remove("Phone Case")      ->  "Phone Case" is gone
 *         remove(0)                 ->  "Keyboard" (index 0) is gone
 *         result: [Wireless Mouse, Headphones, USB Cable]
 *     After remove(0), every item moves one place to the left, so
 *     "Wireless Mouse" is now at index 0.
 *     বাংলায়: set() একটা ঘরের মান বদলে দেয়, remove("...") মান খুঁজে
 *     মোছে, আর remove(0) index ধরে মোছে। কিছু মুছলে তার পরের সব আইটেম
 *     এক ঘর করে বামে সরে আসে।
 *
 *  3. STEP 4: put("USB Cable", ...) is called twice, but the map has 5
 *     products, not 6. A key can appear only ONCE, so the second put
 *     REPLACED 250.0 with 300.0. "Laptop" is not a key, so get() would
 *     give null, while getOrDefault("Laptop", 0.0) gives 0.0.
 *     বাংলায়: HashMap-এ একই key দুবার থাকতে পারে না। দ্বিতীয় put
 *     আগের দাম 250.0 সরিয়ে 300.0 বসিয়ে দেয়, তাই size 5। key না থাকলে
 *     getOrDefault আমাদের দেওয়া default মান (0.0) ফেরত দেয়।
 *
 *  4. STEP 5: prices print as 850.0, not 850, because the map stores
 *     Double values. Total = 850.0 + 2500.0 + 300.0 + 0.0 = 3650.0.
 *     "Gift Wrap" has no price in the map, so it adds 0.0.
 *     বাংলায়: ম্যাপে Double রাখা আছে, তাই 850.0 ছাপে। Gift Wrap-এর
 *     কোনো দাম নেই, তাই মোটের সাথে 0.0 যোগ হয়।
 *
 *  5. STEP 6 uses an Iterator because it removes items WHILE looping.
 *     If you write  cart.remove(item)  inside a for-each loop instead,
 *     the program prints "Removed: Headphones" and then crashes with:
 *         Exception in thread "main" java.util.ConcurrentModificationException
 *     it.remove() removes the current item safely.
 *     বাংলায়: লুপ চলার সময় কিছু মুছতে হলে Iterator-এর it.remove()
 *     ব্যবহার করো। for-each লুপের ভেতরে cart.remove() লিখলে প্রোগ্রাম
 *     ওপরের exception দিয়ে থেমে যায়।
 *
 *  6. STEP 7: Collections.sort() puts Strings in A-Z order by their
 *     character codes: G(ift Wrap), U(SB Cable), W(ireless Mouse).
 *     CAPITAL letters come before small letters, so
 *     [mouse, Keyboard, USB Cable, apple] sorts to
 *     [Keyboard, USB Cable, apple, mouse].
 *     reverse() does not sort; it only flips the CURRENT order.
 *     বাংলায়: sort() String-কে অক্ষরের কোড ধরে A-Z সাজায়। বড় হাতের
 *     অক্ষর ছোট হাতের অক্ষরের আগে আসে। reverse() নতুন করে সাজায় না,
 *     শুধু এখনকার ক্রমটা উল্টে দেয়।
 */
