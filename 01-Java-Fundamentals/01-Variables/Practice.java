// =============================================================
// Topic 01: Variables (more practice examples)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Student management ----------
        // Each piece of data gets its own, clearly named variable.
        String studentName = "Sabbir Hossain Robin";
        String studentId = "261010159";   // an ID is text: we never do math on it
        String department = "CSE";
        int semester = 2;
        double cgpa = 3.85;
        char grade = 'A';                 // one character, in SINGLE quotes
        boolean isEnrolled = true;        // only true or false

        // Build a new text value from other variables
        String greeting = "Welcome, " + studentName + "!";

        System.out.println("=== Example 1: Student Record ===");
        System.out.println(greeting);
        System.out.println("ID         : " + studentId);
        System.out.println("Department : " + department);
        System.out.println("Semester   : " + semester);
        System.out.println("CGPA       : " + cgpa);
        System.out.println("Grade      : " + grade);
        System.out.println("Enrolled   : " + isEnrolled);
        System.out.println();

        // ---------- Example 2: Copying a value ----------
        // b = a puts a COPY of a's value into b. They are separate boxes.
        int originalPrice = 1000;
        int savedPrice = originalPrice;   // savedPrice gets a copy: 1000
        originalPrice = 800;              // only originalPrice changes

        System.out.println("=== Example 2: Copying a Value ===");
        System.out.println("originalPrice : " + originalPrice);   // 800
        System.out.println("savedPrice    : " + savedPrice);      // still 1000
        System.out.println();

        // ---------- Example 3: E-commerce cart ----------
        // A variable can be calculated from other variables.
        String product = "Bluetooth Headphones";
        double unitPrice = 1200.50;
        int quantity = 2;
        double totalPrice = unitPrice * quantity;   // 1200.50 * 2 = 2401.0

        System.out.println("=== Example 3: Shopping Cart ===");
        System.out.println("Product  : " + product);
        System.out.println("Price    : " + unitPrice);
        System.out.println("Quantity : " + quantity);
        System.out.println("Total    : " + totalPrice);
        System.out.println();

        // ---------- Example 4: Social media likes counter ----------
        // The "counter" pattern: old value + 1, stored back.
        int likes = 0;
        System.out.println("=== Example 4: Likes Counter ===");
        System.out.println("Post published. Likes: " + likes);

        likes = likes + 1;   // someone liked the post
        likes = likes + 1;   // another like
        likes = likes + 1;   // another like
        System.out.println("After 3 likes  : " + likes);

        likes = likes - 1;   // someone removed their like
        System.out.println("After 1 unlike : " + likes);
        System.out.println();

        // ---------- Example 5: Declare first, assign later ----------
        // Useful when the value depends on a decision.
        double orderAmount = 2400.0;
        double deliveryCharge;            // declared, but no value yet

        if (orderAmount >= 2000) {
            deliveryCharge = 0;           // free delivery for big orders
        } else {
            deliveryCharge = 60;
        }
        // Java checks that deliveryCharge gets a value on EVERY path
        // before we use it. Remove the else block and see the error!

        System.out.println("=== Example 5: Delivery Charge ===");
        System.out.println("Order amount    : " + orderAmount);
        System.out.println("Delivery charge : " + deliveryCharge);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Student Record ===
 *     Welcome, Sabbir Hossain Robin!
 *     ID         : 261010159
 *     Department : CSE
 *     Semester   : 2
 *     CGPA       : 3.85
 *     Grade      : A
 *     Enrolled   : true
 *
 *     === Example 2: Copying a Value ===
 *     originalPrice : 800
 *     savedPrice    : 1000
 *
 *     === Example 3: Shopping Cart ===
 *     Product  : Bluetooth Headphones
 *     Price    : 1200.5
 *     Quantity : 2
 *     Total    : 2401.0
 *
 *     === Example 4: Likes Counter ===
 *     Post published. Likes: 0
 *     After 3 likes  : 3
 *     After 1 unlike : 2
 *
 *     === Example 5: Delivery Charge ===
 *     Order amount    : 2400.0
 *     Delivery charge : 0.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: each type prints in its own way. The quotes in the code
 *     are NOT printed: 'A' prints as A, and the String "261010159" prints
 *     as 261010159. A boolean prints the word true. cgpa is a double, so
 *     it prints 3.85.
 *     বাংলায়: কোডের ' ' আর " " শুধু মানের শুরু আর শেষ বোঝায়, আউটপুটে
 *     ছাপা হয় না। তাই 'A' ছাপা হয় A হিসেবে, আর boolean ছাপা হয় true
 *     শব্দ হিসেবে।
 *
 *  2. Example 2: savedPrice is still 1000, even after originalPrice became
 *     800. savedPrice = originalPrice copies the VALUE at that moment.
 *     After that they are two separate boxes, so changing one does not
 *     change the other.
 *     বাংলায়: savedPrice = originalPrice লাইনটা ওই মুহূর্তের মান কপি করে
 *     নেয়। এরপর দুটো আলাদা বাক্স, তাই originalPrice 800 হলেও savedPrice
 *     1000-ই থাকে।
 *
 *  3. Example 3: unitPrice is written as 1200.50 but prints as "1200.5". A
 *     double does not keep extra zeros at the end. The total is
 *     1200.5 * 2 = 2401.0: a double times an int gives a double, so it
 *     ends in ".0".
 *     বাংলায়: double শেষের বাড়তি শূন্য মনে রাখে না, তাই 1200.50 ছাপা হয়
 *     1200.5। double আর int গুণ করলে ফল double হয়, তাই মোট 2401.0।
 *
 *  4. Example 4: likes goes 0 -> 3 -> 2. Every likes = likes + 1 adds one
 *     to the OLD value, and likes = likes - 1 takes one away.
 *     বাংলায়: প্রতিবার likes = likes + 1 পুরোনো মানের সাথে 1 যোগ করে, আর
 *     likes - 1 এক কমায়। তাই 0 থেকে 3, তারপর 2।
 *
 *  5. Example 5: "Delivery charge : 0.0", not 0. The code says
 *     deliveryCharge = 0; but the variable is a double, so Java stores
 *     0.0. The order is 2400.0, which is >= 2000, so the if part runs and
 *     the else part is skipped.
 *     বাংলায়: deliveryCharge = 0 লেখা হলেও ভেরিয়েবলটা double, তাই জমা
 *     হয় আর ছাপা হয় 0.0। অর্ডার 2400.0, যা 2000-এর সমান বা বেশি, তাই if
 *     অংশ চলে, else অংশ বাদ যায়।
 *
 *  6. Try what the comment in Example 5 says: remove the else block. Then
 *     javac refuses to compile:
 *         error: variable deliveryCharge might not have been initialized
 *     For a small order, deliveryCharge would get no value at all, so Java
 *     will not let you print it.
 *     বাংলায়: else অংশ মুছে দিলে কম্পাইল হয় না, ওপরের error আসে। কারণ
 *     ছোট অর্ডারের বেলায় deliveryCharge কোনো মানই পেত না; মান না-ও থাকতে
 *     পারে, এমন ভেরিয়েবল Java ব্যবহার করতে দেয় না।
 */
