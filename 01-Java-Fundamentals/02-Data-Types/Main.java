// =============================================================
// Topic 02: Data Types
// Example: a product listing in an online shop
//
// How to run (from this folder):
//   javac Main.java    -> compiles Main.java into Main.class
//   java Main          -> runs the program
// Or in one step:
//   java Main.java
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: The 8 primitive types, each holding one piece of product data
        byte rating = 4;                        // 1 to 5 stars: byte (-128 to 127) is enough
        short stockQuantity = 1250;             // items in the warehouse (-32,768 to 32,767)
        int productId = 500123;                 // int: the DEFAULT choice for whole numbers
        long totalUnitsSold = 3_000_000_000L;   // too big for int -> long (note the L)
        float weightKg = 0.25f;                 // a float literal needs an f
        double price = 1250.50;                 // double: the DEFAULT choice for decimals
        char size = 'M';                        // ONE character, in single quotes
        boolean inStock = true;                 // only true or false

        // STEP 2: A non-primitive (reference) type
        String productName = "Cotton T-Shirt";  // text, in double quotes, capital S

        System.out.println("=== Product Listing ===");
        System.out.println("Name        : " + productName);
        System.out.println("Product ID  : " + productId);
        System.out.println("Price       : " + price);
        System.out.println("Size        : " + size);
        System.out.println("Weight (kg) : " + weightKg);
        System.out.println("Rating      : " + rating + " stars");
        System.out.println("In stock    : " + inStock + " (" + stockQuantity + " left)");
        System.out.println("Units sold  : " + totalUnitsSold);

        // STEP 3: Widening (small type -> bigger type) happens automatically
        int quantity = 3;
        double subtotal = price * quantity;     // quantity is widened from 3 to 3.0 first

        System.out.println();
        System.out.println("=== Order ===");
        System.out.println("Quantity    : " + quantity);
        System.out.println("Subtotal    : " + subtotal);

        // STEP 4: Narrowing (bigger type -> smaller type) needs an explicit cast
        int wholeTaka = (int) subtotal;         // the decimal part is CHOPPED OFF, not rounded
        long rounded = Math.round(subtotal);    // real rounding, for comparison

        System.out.println("Cast to int : " + wholeTaka);
        System.out.println("Rounded     : " + rounded);

        // STEP 5: Integer division vs decimal division
        int totalStars = 23;                    // the sum of all customers' star ratings
        int reviewCount = 5;
        int intAverage = totalStars / reviewCount;                  // int / int -> int
        double realAverage = (double) totalStars / reviewCount;     // double / int -> double

        System.out.println();
        System.out.println("=== Reviews ===");
        System.out.println("int average    : " + intAverage);
        System.out.println("double average : " + realAverage);

        // STEP 6: Overflow: going past a type's limit "wraps around"
        int maxInt = Integer.MAX_VALUE;         // the biggest value an int can hold
        int tooBig = maxInt + 1;                // no error, but the answer is wrong!

        System.out.println();
        System.out.println("=== Limits ===");
        System.out.println("int max     : " + maxInt);
        System.out.println("int max + 1 : " + tooBig);

        // STEP 7: char <-> int: every character is stored as a Unicode number
        int sizeCode = size;                            // char -> int is widening: automatic
        int rowNumber = 3;                              // warehouse shelf row number
        char shelfRow = (char) ('A' + rowNumber - 1);   // int -> char needs a cast

        System.out.println();
        System.out.println("=== Characters ===");
        System.out.println("'" + size + "' is stored as : " + sizeCode);
        System.out.println("Shelf row " + rowNumber + " is   : " + shelfRow);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Product Listing ===
 *     Name        : Cotton T-Shirt
 *     Product ID  : 500123
 *     Price       : 1250.5
 *     Size        : M
 *     Weight (kg) : 0.25
 *     Rating      : 4 stars
 *     In stock    : true (1250 left)
 *     Units sold  : 3000000000
 *
 *     === Order ===
 *     Quantity    : 3
 *     Subtotal    : 3751.5
 *     Cast to int : 3751
 *     Rounded     : 3752
 *
 *     === Reviews ===
 *     int average    : 4
 *     double average : 4.6
 *
 *     === Limits ===
 *     int max     : 2147483647
 *     int max + 1 : -2147483648
 *
 *     === Characters ===
 *     'M' is stored as : 77
 *     Shelf row 3 is   : C
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "Units sold  : 3000000000": the _ and the L in 3_000_000_000L are
 *     only for the code; they are never printed. Without the L, javac
 *     stops with:
 *         error: integer number too large
 *     because a whole number without L is an int, and an int only goes up
 *     to 2147483647. In the same way, a float needs an f. Without it,
 *     float weightKg = 0.25; gives:
 *         error: incompatible types: possible lossy conversion from double to float
 *     বাংলায়: _ আর L শুধু কোডের জন্য, আউটপুটে আসে না। L ছাড়া Java
 *     সংখ্যাটাকে int ধরে, আর int-এ এত বড় সংখ্যা ধরে না, তাই প্রথম error
 *     আসে। তেমনি float-এর মানের শেষে f না দিলে দ্বিতীয় error আসে, কারণ
 *     0.25 নিজে থেকে একটা double।
 *
 *  2. "Price       : 1250.5": the zero at the end of 1250.50 is dropped.
 *     "Subtotal    : 3751.5" is 1250.5 * 3. quantity is an int, but Java
 *     widens it to 3.0 automatically, because going from a small type
 *     (int) to a big type (double) is safe.
 *     বাংলায়: 1250.50-এর শেষের শূন্য বাদ যায়, তাই 1250.5। quantity int
 *     হলেও Java নিজে থেকে একে 3.0 বানিয়ে নেয় (widening), কারণ ছোট টাইপ
 *     থেকে বড় টাইপে গেলে কিছু হারায় না।
 *
 *  3. "Cast to int : 3751" but "Rounded     : 3752". (int) CHOPS OFF the
 *     decimal part; it never rounds. Math.round() rounds to the nearest
 *     whole number, so 3751.5 becomes 3752. Without the cast,
 *     int wholeTaka = subtotal; does not compile:
 *         error: incompatible types: possible lossy conversion from double to int
 *     বাংলায়: (int) দশমিকের অংশ কেটে ফেলে দেয়, রাউন্ড করে না, তাই 3751।
 *     Math.round() কাছের পূর্ণসংখ্যায় রাউন্ড করে, তাই 3752। বড় টাইপ থেকে
 *     ছোট টাইপে যেতে (narrowing) cast লিখতেই হবে, নইলে ওপরের error আসে।
 *
 *  4. "int average    : 4" but "double average : 4.6". 23 / 5 with two
 *     ints gives 4: the .6 is thrown away. (double) turns 23 into 23.0
 *     BEFORE the division, so the answer is 4.6.
 *     বাংলায়: দুটো int ভাগ করলে ফলও int হয়, দশমিক অংশ (.6) বাদ যায়, তাই
 *     4। আগে (double) দিলে ভাগের আগেই 23 হয়ে যায় 23.0, তখন উত্তর 4.6।
 *
 *  5. "int max + 1 : -2147483648": this is OVERFLOW. Going past the
 *     biggest int wraps around to the smallest int. There is no error and
 *     no warning, just a wrong answer.
 *     বাংলায়: int-এর সর্বোচ্চ মানের পরে গেলে সংখ্যা ঘুরে সবচেয়ে ছোট
 *     (ঋণাত্মক) মানে চলে যায়; একে overflow বলে। কোনো error বা সতর্কবার্তা
 *     আসে না, শুধু উত্তরটা ভুল হয়।
 *
 *  6. Every char is stored as a number. 'M' is 77, so sizeCode prints 77.
 *     'A' is 65, so 'A' + 3 - 1 = 67, and (char) 67 is 'C'. The quotes
 *     around M in "'M' is stored as" come from the "'" text in the
 *     println, not from the char.
 *     বাংলায়: প্রতিটা char আসলে একটা সংখ্যা হিসেবে জমা থাকে: 'M' = 77,
 *     'A' = 65। 65 + 3 - 1 = 67, আর (char) 67 হলো 'C'। আউটপুটে M-এর দুই
 *     পাশের ' ' এসেছে println-এর লেখা থেকে।
 */
