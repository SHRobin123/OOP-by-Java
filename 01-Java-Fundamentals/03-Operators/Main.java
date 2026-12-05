// =============================================================
// Topic 03: Operators
// Example: checking out a shopping cart in an online shop
//
// How to run (from this folder):
//   javac Main.java    -> compiles Main.java into Main.class
//   java Main          -> runs the program
// Or in one step:
//   java Main.java
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Arithmetic operators: +  -  *  /  %
        int notebookPrice = 45;
        int notebookQuantity = 10;
        int notebookCost = notebookPrice * notebookQuantity;        // 45 * 10 = 450

        int notebooksPerPack = 4;
        int fullPacks = notebookQuantity / notebooksPerPack;        // 10 / 4 = 2 (int division)
        int looseNotebooks = notebookQuantity % notebooksPerPack;   // 10 % 4 = 2 (the remainder)

        System.out.println("=== Notebooks ===");
        System.out.println("Cost         : " + notebookCost);
        System.out.println("Full packs   : " + fullPacks);
        System.out.println("Loose ones   : " + looseNotebooks);

        // STEP 2: Compound assignment (+= -=) and increment/decrement (++ --)
        int cartTotal = notebookCost;       // =  stores a value: 450
        int itemCount = notebookQuantity;   // 10 items so far

        cartTotal += 20;    // add a pen: same as cartTotal = cartTotal + 20  -> 470
        itemCount++;        // one more item: same as itemCount = itemCount + 1 -> 11
        cartTotal += 20;    // add another pen -> 490
        itemCount++;        // -> 12
        cartTotal -= 20;    // remove one pen -> 470
        itemCount--;        // one item fewer -> 11

        System.out.println();
        System.out.println("=== Cart ===");
        System.out.println("Items        : " + itemCount);
        System.out.println("Cart total   : " + cartTotal);

        // STEP 3: Prefix vs postfix: only matters when the value is USED in the same line
        int lastOrderNumber = 1000;
        int orderA = lastOrderNumber++;     // postfix: use 1000 FIRST, then increase to 1001
        int orderB = ++lastOrderNumber;     // prefix: increase to 1002 FIRST, then use 1002

        System.out.println();
        System.out.println("=== Order Numbers ===");
        System.out.println("orderA (postfix) : " + orderA);
        System.out.println("orderB (prefix)  : " + orderB);
        System.out.println("counter now      : " + lastOrderNumber);

        // STEP 4: Relational operators: ==  !=  >  <  >=  <=  (the answer is a boolean)
        int freeDeliveryLimit = 500;
        boolean freeDelivery = cartTotal >= freeDeliveryLimit;  // 470 >= 500 -> false
        boolean bulkOrder = itemCount > 10;                     // 11 > 10 -> true

        // STEP 5: Logical operators: &&  ||  !
        boolean isMember = true;
        boolean hasCoupon = false;
        boolean getsDiscount = isMember && bulkOrder;       // true && true  -> true
        boolean anyOffer = hasCoupon || freeDelivery;       // false || false -> false
        boolean showDeliveryTip = !freeDelivery;            // !false -> true

        // Short-circuit: if the left side of && is false, the right side is SKIPPED.
        // That is why dividing by reviewCount (0) does not crash here.
        int reviewCount = 0;
        int totalStars = 0;
        boolean wellRated = reviewCount > 0 && totalStars / reviewCount >= 4;

        System.out.println();
        System.out.println("=== Checks ===");
        System.out.println("Free delivery?   : " + freeDelivery);
        System.out.println("Bulk order?      : " + bulkOrder);
        System.out.println("Gets discount?   : " + getsDiscount);
        System.out.println("Any offer?       : " + anyOffer);
        System.out.println("Show tip?        : " + showDeliveryTip);
        System.out.println("Well rated?      : " + wellRated);

        // STEP 6: Ternary operator:  condition ? valueIfTrue : valueIfFalse
        int deliveryFee = freeDelivery ? 0 : 60;            // false -> 60
        int discount = getsDiscount ? cartTotal / 10 : 0;   // true  -> 470 / 10 = 47
        int toPay = cartTotal - discount + deliveryFee;     // 470 - 47 + 60 = 483

        System.out.println();
        System.out.println("=== Checkout ===");
        System.out.println("Cart total   : " + cartTotal);
        System.out.println("Discount     : " + discount);
        System.out.println("Delivery fee : " + deliveryFee);
        System.out.println("To pay       : " + toPay);

        // STEP 7: String concatenation is done LEFT TO RIGHT
        System.out.println();
        System.out.println("=== The + Trap ===");
        System.out.println("Without brackets: " + cartTotal + deliveryFee);     // joins text!
        System.out.println("With brackets   : " + (cartTotal + deliveryFee));   // adds first
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Notebooks ===
 *     Cost         : 450
 *     Full packs   : 2
 *     Loose ones   : 2
 *
 *     === Cart ===
 *     Items        : 11
 *     Cart total   : 470
 *
 *     === Order Numbers ===
 *     orderA (postfix) : 1000
 *     orderB (prefix)  : 1002
 *     counter now      : 1002
 *
 *     === Checks ===
 *     Free delivery?   : false
 *     Bulk order?      : true
 *     Gets discount?   : true
 *     Any offer?       : false
 *     Show tip?        : true
 *     Well rated?      : false
 *
 *     === Checkout ===
 *     Cart total   : 470
 *     Discount     : 47
 *     Delivery fee : 60
 *     To pay       : 483
 *
 *     === The + Trap ===
 *     Without brackets: 47060
 *     With brackets   : 530
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "Full packs   : 2" and "Loose ones   : 2" look the same, but they
 *     mean different things. 10 / 4 = 2 because int division throws the
 *     remainder away. 10 % 4 = 2 is that remainder.
 *     বাংলায়: দুটোই 2, কিন্তু মানে আলাদা। 10 / 4 = 2, কারণ int ভাগে
 *     ভাগশেষ বাদ যায়; আর 10 % 4 = 2 হলো সেই ভাগশেষ।
 *
 *  2. Only the FINAL values of the cart print: 11 items and 470. Follow
 *     them step by step: total 450 -> 470 -> 490 -> 470, items
 *     10 -> 11 -> 12 -> 11. x += 20 is short for x = x + 20, and x++ adds
 *     one.
 *     বাংলায়: শুধু শেষ মানটাই ছাপা হয়। ধাপে ধাপে: total
 *     450 -> 470 -> 490 -> 470, items 10 -> 11 -> 12 -> 11। x += 20 মানে
 *     x = x + 20, আর x++ মানে 1 যোগ।
 *
 *  3. "orderA (postfix) : 1000" but "orderB (prefix)  : 1002". x++
 *     (postfix) gives the OLD value first and then adds 1. ++x (prefix)
 *     adds 1 first and then gives the NEW value. The counter went up twice
 *     (1000 -> 1001 -> 1002), so 1001 is never printed.
 *     বাংলায়: x++ আগে পুরোনো মান দেয়, পরে 1 বাড়ায়; ++x আগে বাড়ায়,
 *     পরে নতুন মান দেয়। কাউন্টার দুবার বেড়েছে (1000 -> 1001 -> 1002),
 *     তাই 1001 কোথাও ছাপা হয়নি।
 *
 *  4. "Well rated?      : false" and NO crash. reviewCount > 0 is false,
 *     so && skips its right side, and totalStars / reviewCount (a division
 *     by zero) never runs. This is called short-circuit. With a single &
 *     instead of &&, both sides run, and the program crashes right after
 *     the "Order Numbers" section:
 *         Exception in thread "main" java.lang.ArithmeticException: / by zero
 *     বাংলায়: && এর বাঁ দিক false হলে ডান দিক আর দেখা হয় না
 *     (short-circuit), তাই শূন্য দিয়ে ভাগ হয়নি, crash-ও হয়নি। && এর
 *     বদলে একটা & লিখলে দুই দিকই চলে, আর "Order Numbers" অংশের পরেই
 *     প্রোগ্রাম ওপরের exception দিয়ে থেমে যায়।
 *
 *  5. Checkout: freeDelivery is false (470 is less than 500), so the
 *     ternary gives deliveryFee 60. getsDiscount is true, so
 *     discount = 470 / 10 = 47. To pay = 470 - 47 + 60 = 483.
 *     বাংলায়: 470, 500-এর চেয়ে কম, তাই freeDelivery false আর ternary
 *     দেয় 60। getsDiscount true, তাই ছাড় 470 / 10 = 47। মোট দিতে হবে
 *     470 - 47 + 60 = 483।
 *
 *  6. "Without brackets: 47060" but "With brackets   : 530". + works LEFT
 *     TO RIGHT. The text comes first, so joining it with 470 gives more
 *     text, and then + 60 just sticks "60" on the end. Brackets make Java
 *     add 470 + 60 = 530 first.
 *     বাংলায়: + বাঁ থেকে ডানে কাজ করে। শুরুতে লেখা থাকায় 470 লেখার সাথে
 *     জুড়ে যায়, তারপর 60-ও জুড়ে যায়: 47060। ব্র্যাকেট দিলে আগে যোগ হয়
 *     (530), তারপর জোড়া লাগে।
 */
