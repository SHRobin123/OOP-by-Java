// =============================================================
// Topic 02 (Advanced): Generics
// Example: boxes and pairs in an online shop
//   - ObjectBox     -> the old way (Object + casts + runtime crashes)
//   - Box<T>        -> a generic class with one type parameter
//   - Pair<K, V>    -> a generic class with two type parameters
//   - lastOf(...)   -> a generic method
//   - total(...)    -> a bounded generic method (<T extends Number>)
//
// Files used: Main.java, ObjectBox.java, Box.java, Pair.java
//
// How to run (from this folder):
//   java Main.java
// =============================================================

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // STEP 1: The old way: a box that stores Object
        // It accepts anything, so every get() needs a cast.
        System.out.println("=== STEP 1: Without generics (ObjectBox) ===");
        ObjectBox oldBox = new ObjectBox("Laptop");
        String product = (String) oldBox.get();      // cast needed: get() returns Object
        System.out.println("Product: " + product);

        oldBox.put(85000);                           // nothing stops an Integer going in!
        try {
            String broken = (String) oldBox.get();   // compiles fine... crashes when it runs
            System.out.println("Product: " + broken);
        } catch (ClassCastException e) {
            System.out.println("Runtime crash: ClassCastException (an Integer is not a String)");
        }

        // STEP 2: The generic way: Box<String>
        // The type is written ONCE, in the angle brackets. No casts after that.
        System.out.println();
        System.out.println("=== STEP 2: With generics (Box<String>) ===");
        Box<String> productBox = new Box<>("Laptop");   // <> = diamond: Java infers <String>
        String name = productBox.get();                 // no cast needed
        System.out.println("Product: " + name);
        System.out.println("Name length: " + productBox.get().length());   // String methods work directly
        // productBox.put(85000);   // would NOT compile: int cannot be converted to String

        // STEP 3: One class, many types
        System.out.println();
        System.out.println("=== STEP 3: The same Box class with other types ===");
        Box<Integer> quantityBox = new Box<>(3);
        Box<Double> priceBox = new Box<>(1250.0);
        double lineTotal = quantityBox.get() * priceBox.get();   // unboxed automatically
        System.out.println(quantityBox + " x " + priceBox + " = " + lineTotal);

        Box<String> emptyBox = new Box<>(null);
        System.out.println("Is the empty box empty? " + emptyBox.isEmpty());

        // STEP 4: Pair<K, V>: two type parameters
        System.out.println();
        System.out.println("=== STEP 4: Pair<K, V> ===");
        Pair<String, Double> cgpa = new Pair<>("Sabbir Hossain Robin", 3.85);
        Pair<String, Integer> stock = new Pair<>("Keyboard", 25);
        Pair<Integer, String> order = new Pair<>(1001, "Delivered");

        System.out.println("Student CGPA : " + cgpa);
        System.out.println("Stock        : " + stock);
        System.out.println("Order status : " + order);
        double gpa = cgpa.getValue();               // getValue() returns a Double here
        int units = stock.getValue();               // ...and an Integer here
        System.out.println("CGPA + 0.10 = " + (gpa + 0.10) + ", units - 5 = " + (units - 5));

        // STEP 5: Generic classes inside collections
        // A cart where each line is a (product, quantity) pair.
        System.out.println();
        System.out.println("=== STEP 5: A cart of Pair<String, Integer> ===");
        ArrayList<Pair<String, Integer>> cart = new ArrayList<>();
        cart.add(new Pair<>("Mouse", 2));
        cart.add(new Pair<>("USB Cable", 3));
        cart.add(new Pair<>("Monitor", 1));

        int totalUnits = 0;
        for (Pair<String, Integer> line : cart) {
            System.out.println("  " + line.getKey() + " x" + line.getValue());
            totalUnits = totalUnits + line.getValue();
        }
        System.out.println("Total units: " + totalUnits);

        // STEP 6: A generic method works with lists of ANY type
        System.out.println();
        System.out.println("=== STEP 6: Generic method lastOf(...) ===");
        ArrayList<String> customers = new ArrayList<>();
        customers.add("Rahim");
        customers.add("Karim");
        customers.add("Sumi");

        ArrayList<Integer> ratings = new ArrayList<>();
        ratings.add(5);
        ratings.add(4);
        ratings.add(3);

        String lastCustomer = lastOf(customers);    // T = String, so it returns a String
        int lastRating = lastOf(ratings);           // T = Integer, so it returns an Integer
        System.out.println("Last customer: " + lastCustomer);
        System.out.println("Last rating  : " + lastRating);

        // STEP 7: A bounded generic method: only for numbers
        System.out.println();
        System.out.println("=== STEP 7: Bounded type <T extends Number> ===");
        ArrayList<Double> prices = new ArrayList<>();
        prices.add(1250.0);
        prices.add(450.5);
        prices.add(18000.0);

        System.out.println("Total rating points: " + total(ratings));   // works with Integer
        System.out.println("Total price        : " + total(prices));    // works with Double
        // total(customers);   // would NOT compile: String is not a Number
    }

    // A GENERIC METHOD: the <T> before the return type declares the type parameter.
    // Whatever type the list holds, the method returns that same type.
    public static <T> T lastOf(ArrayList<T> list) {
        return list.get(list.size() - 1);
    }

    // A BOUNDED generic method: T must be Number or a subclass of it
    // (Integer, Double, Long, ...). That is why we may call doubleValue().
    public static <T extends Number> double total(ArrayList<T> numbers) {
        double sum = 0;
        for (T n : numbers) {
            sum = sum + n.doubleValue();
        }
        return sum;
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: Without generics (ObjectBox) ===
 *     Product: Laptop
 *     Runtime crash: ClassCastException (an Integer is not a String)
 *
 *     === STEP 2: With generics (Box<String>) ===
 *     Product: Laptop
 *     Name length: 6
 *
 *     === STEP 3: The same Box class with other types ===
 *     Box[3] x Box[1250.0] = 3750.0
 *     Is the empty box empty? true
 *
 *     === STEP 4: Pair<K, V> ===
 *     Student CGPA : Sabbir Hossain Robin = 3.85
 *     Stock        : Keyboard = 25
 *     Order status : 1001 = Delivered
 *     CGPA + 0.10 = 3.95, units - 5 = 20
 *
 *     === STEP 5: A cart of Pair<String, Integer> ===
 *       Mouse x2
 *       USB Cable x3
 *       Monitor x1
 *     Total units: 6
 *
 *     === STEP 6: Generic method lastOf(...) ===
 *     Last customer: Sumi
 *     Last rating  : 3
 *
 *     === STEP 7: Bounded type <T extends Number> ===
 *     Total rating points: 12.0
 *     Total price        : 19700.5
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. STEP 1 shows WHY generics exist. oldBox.put(85000) compiles,
 *     because ObjectBox accepts any Object. The mistake only shows up
 *     when the program RUNS: the (String) cast fails. Main catches it
 *     and prints its own friendly line. Without the try/catch the
 *     program would stop with (one long line):
 *         Exception in thread "main" java.lang.ClassCastException: class
 *         java.lang.Integer cannot be cast to class java.lang.String (...)
 *     বাংলায়: ObjectBox যেকোনো Object নেয়, তাই ভুল জিনিস ঢুকলেও কম্পাইল
 *     হয়। ভুলটা ধরা পড়ে প্রোগ্রাম চলার সময়, cast করতে গিয়ে। Main
 *     exception ধরে নিজের লাইন ছাপে, তাই প্রোগ্রাম থামে না।
 *
 *  2. With Box<String> the SAME mistake is caught by the compiler.
 *     Remove the // in front of productBox.put(85000) and javac says:
 *         error: incompatible types: int cannot be converted to String
 *     A compile error is better than a crash: you find the bug before
 *     the program ever runs.
 *     বাংলায়: Box<String>-এ একই ভুল কম্পাইলারই ধরে ফেলে। প্রোগ্রাম
 *     চালানোর আগেই ভুল ধরা পড়া, চলার সময় ক্র্যাশ করার চেয়ে অনেক ভালো।
 *
 *  3. "Box[3]", "Box[1250.0]" and "Sabbir Hossain Robin = 3.85" come from the
 *     toString() methods of Box and Pair. Box<Integer> prints 3 (no .0),
 *     Box<Double> prints 1250.0. 3 * 1250.0 = 3750.0, because an Integer
 *     times a Double gives a double.
 *     বাংলায়: এই লেখাগুলো Box আর Pair-এর toString() থেকে আসে। Integer
 *     আর Double গুণ করলে ফল double হয়, তাই 3750.0।
 *
 *  4. STEP 6 vs STEP 7: lastOf(ratings) returns the list's own type
 *     (Integer), so "Last rating  : 3" has no .0. But total() always
 *     returns a double, so even the Integer ratings 5 + 4 + 3 print as
 *     12.0. Total price = 1250.0 + 450.5 + 18000.0 = 19700.5.
 *     বাংলায়: lastOf() লিস্টের টাইপই (Integer) ফেরত দেয়, তাই 3 ছাপে।
 *     কিন্তু total()-এর return type double, তাই Integer যোগ করলেও
 *     12.0 ছাপে।
 *
 *  5. <T extends Number> means "only numbers". Remove the // in front of
 *     total(customers) and javac refuses a list of Strings:
 *         error: method total in class Main cannot be applied to given types;
 *     with the reason "inference variable T has incompatible bounds".
 *     বাংলায়: <T extends Number> মানে শুধু সংখ্যার লিস্ট চলবে। String-এর
 *     লিস্ট দিলে কম্পাইলার ওপরের error দেয়।
 *
 *  6. "CGPA + 0.10 = 3.95" prints nicely here, but double maths is not
 *     always exact: 0.1 + 0.2 prints 0.30000000000000004. Use printf
 *     with %.2f when you need a fixed number of decimals.
 *     বাংলায়: double-এর হিসাব সবসময় একদম নিখুঁত হয় না (0.1 + 0.2 =
 *     0.30000000000000004)। নির্দিষ্ট দশমিক দরকার হলে printf("%.2f")
 *     ব্যবহার করো।
 */
