// =============================================================
// Topic 02 (Advanced): Generics (more practice examples)
//
// Files used: Practice.java, Product.java, ApiResponse.java,
//             Repository.java, NumberStats.java
//
// How to run (from this folder):
//   java Practice.java
// (Java finds the other .java files in this folder automatically.)
// =============================================================

import java.util.ArrayList;

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Real software: a generic API response ----------
        // A server answers every request in the same shape: success or error,
        // plus the data. Only the TYPE of the data changes.
        System.out.println("=== Example 1: API Responses ===");
        ApiResponse<Product> found = findProduct("P100");
        ApiResponse<Product> missing = findProduct("P999");
        ApiResponse<Double> balance = ApiResponse.ok(15250.75);   // T = Double

        System.out.println("GET /products/P100 : " + found);
        System.out.println("GET /products/P999 : " + missing);
        System.out.println("GET /balance       : " + balance);

        if (found.isSuccess()) {
            Product p = found.getData();          // already a Product: no cast
            System.out.println("Price for 2 units  : " + (p.getPrice() * 2));
        }
        System.out.println();

        // ---------- Example 2: E-commerce: one Repository class, many types ----------
        System.out.println("=== Example 2: Generic Repository ===");
        Repository<Product> products = new Repository<>("Products");
        products.save(new Product("P100", "Wireless Mouse", 850.0));
        products.save(new Product("P101", "Keyboard", 1500.0));
        products.save(new Product("P102", "Headphones", 2500.0));

        Repository<String> usernames = new Repository<>("Usernames");
        usernames.save("rahim_dev");
        usernames.save("nusrat.codes");

        System.out.println(products.getName() + ": " + products.count() + " saved");
        System.out.println(usernames.getName() + ": " + usernames.count() + " saved");
        System.out.println("Product at position 1 : " + products.findByPosition(1));
        System.out.println("Username at position 0: " + usernames.findByPosition(0));
        System.out.println("Product at position 9 : " + products.findByPosition(9));

        double stockValue = 0;
        for (Product p : products.findAll()) {    // findAll() returns ArrayList<Product>
            stockValue = stockValue + p.getPrice();
        }
        System.out.println("Total of all prices   : " + stockValue);
        // products.save("Laptop");   // would NOT compile: String is not a Product
        System.out.println();

        // ---------- Example 3: Bounded type: statistics for numbers only ----------
        System.out.println("=== Example 3: NumberStats<T extends Number> ===");
        NumberStats<Integer> marks = new NumberStats<>();     // exam marks
        marks.add(78);
        marks.add(92);
        marks.add(65);
        marks.add(88);

        NumberStats<Double> transactions = new NumberStats<>();   // bank deposits
        transactions.add(5000.0);
        transactions.add(1250.5);
        transactions.add(749.5);
        transactions.add(1000.0);

        int bestMark = marks.largest();           // largest() returns an Integer here
        System.out.println("Marks    -> total " + marks.total() + ", average " + marks.average()
                + ", best " + bestMark);
        System.out.println("Deposits -> total " + transactions.total() + ", average "
                + transactions.average() + ", largest " + transactions.largest());
        // NumberStats<String> names = new NumberStats<>();   // would NOT compile: String is not a Number
        System.out.println();

        // ---------- Example 4: Generic methods ----------
        System.out.println("=== Example 4: Generic Methods ===");

        // swap works on an array of ANY object type
        String[] seats = {"Rahim", "Karim", "Sumi"};
        swap(seats, 0, 2);
        System.out.println("Seats after swap   : " + seats[0] + ", " + seats[1] + ", " + seats[2]);

        Integer[] scores = {10, 20, 30};          // Integer[], not int[] (generics need objects)
        swap(scores, 0, 1);
        System.out.println("Scores after swap  : " + scores[0] + ", " + scores[1] + ", " + scores[2]);

        // countMatches: how many reactions of each kind did a post get?
        ArrayList<String> reactions = new ArrayList<>();
        reactions.add("like");
        reactions.add("love");
        reactions.add("like");
        reactions.add("haha");
        reactions.add("like");
        System.out.println("'like' reactions   : " + countMatches(reactions, "like"));

        // findMax: T must be Comparable, so it works for numbers AND text
        ArrayList<Integer> ratings = new ArrayList<>();
        ratings.add(4);
        ratings.add(5);
        ratings.add(3);
        System.out.println("Best rating        : " + findMax(ratings));
        System.out.println("Max reaction (A-Z) : " + findMax(reactions));   // "love" comes last alphabetically
        System.out.println();

        // ---------- Example 5: Wildcards (?) ----------
        System.out.println("=== Example 5: Wildcards ===");
        ArrayList<Double> cartPrices = new ArrayList<>();
        cartPrices.add(850.0);
        cartPrices.add(1500.0);

        printAll("Reactions", reactions);         // ArrayList<String>  is accepted by ArrayList<?>
        printAll("Ratings", ratings);             // ArrayList<Integer> too
        System.out.println("Sum of ratings     : " + sumAll(ratings));      // ? extends Number
        System.out.println("Sum of cart prices : " + sumAll(cartPrices));   // ? extends Number
    }

    // Helper for Example 1: pretend to look up a product on a server
    public static ApiResponse<Product> findProduct(String code) {
        if (code.equals("P100")) {
            return ApiResponse.ok(new Product("P100", "Wireless Mouse", 850.0));
        }
        return ApiResponse.error("No product with code " + code);
    }

    // Swap two elements of an array of any reference type
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    // Count how many elements are equal to target (uses equals, not ==)
    public static <T> int countMatches(ArrayList<T> list, T target) {
        int count = 0;
        for (T item : list) {
            if (item.equals(target)) {
                count++;
            }
        }
        return count;
    }

    // T must implement Comparable<T> so that we can call compareTo
    // (Integer, Double and String all do)
    public static <T extends Comparable<T>> T findMax(ArrayList<T> list) {
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {    // item is "bigger" than max
                max = item;
            }
        }
        return max;
    }

    // ArrayList<?> = "a list of some type, I don't care which": read-only use
    public static void printAll(String label, ArrayList<?> list) {
        System.out.println(label + " (" + list.size() + " items): " + list);
    }

    // ArrayList<? extends Number> = "a list of Number or any subclass of Number"
    public static double sumAll(ArrayList<? extends Number> numbers) {
        double sum = 0;
        for (Number n : numbers) {
            sum = sum + n.doubleValue();
        }
        return sum;
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: API Responses ===
 *     GET /products/P100 : SUCCESS -> Wireless Mouse (Tk 850.0)
 *     GET /products/P999 : ERROR -> No product with code P999
 *     GET /balance       : SUCCESS -> 15250.75
 *     Price for 2 units  : 1700.0
 *
 *     === Example 2: Generic Repository ===
 *     Products: 3 saved
 *     Usernames: 2 saved
 *     Product at position 1 : Keyboard (Tk 1500.0)
 *     Username at position 0: rahim_dev
 *     Product at position 9 : null
 *     Total of all prices   : 4850.0
 *
 *     === Example 3: NumberStats<T extends Number> ===
 *     Marks    -> total 323.0, average 80.75, best 92
 *     Deposits -> total 8000.0, average 2000.0, largest 5000.0
 *
 *     === Example 4: Generic Methods ===
 *     Seats after swap   : Sumi, Karim, Rahim
 *     Scores after swap  : 20, 10, 30
 *     'like' reactions   : 3
 *     Best rating        : 5
 *     Max reaction (A-Z) : love
 *
 *     === Example 5: Wildcards ===
 *     Reactions (5 items): [like, love, like, haha, like]
 *     Ratings (3 items): [4, 5, 3]
 *     Sum of ratings     : 12.0
 *     Sum of cart prices : 2350.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: found and missing have the SAME type,
 *     ApiResponse<Product>, but toString() prints SUCCESS or ERROR
 *     depending on the result. balance is an ApiResponse<Double>, so its
 *     data prints as a number: 15250.75. found.getData() already returns
 *     a Product (no cast), and 850.0 * 2 = 1700.0.
 *     বাংলায়: found আর missing একই টাইপের, কিন্তু ফলাফল অনুযায়ী SUCCESS
 *     বা ERROR ছাপে। getData() সরাসরি Product দেয়, cast লাগে না।
 *
 *  2. Example 2: findByPosition(9) returns null (there is no position 9),
 *     and printing null shows the word "null". Careful: calling a method
 *     on it crashes. products.findByPosition(9).getName() gives
 *     (one long line):
 *         Exception in thread "main" java.lang.NullPointerException: Cannot
 *         invoke "Product.getName()" because the return value of
 *         "Repository.findByPosition(int)" is null
 *     বাংলায়: position 9 নেই, তাই null ফেরত আসে আর "null" ছাপা হয়।
 *     কিন্তু null-এর ওপর কোনো মেথড কল করলে NullPointerException হয়।
 *
 *  3. Example 3: total() and average() return double, so the marks show
 *     "total 323.0, average 80.75". But largest() returns T, which is
 *     Integer here, so the best mark is 92 with no .0. For the deposits
 *     T is Double, so the largest prints as 5000.0.
 *     The average is 323.0 / 4 = 80.75. With int division (323 / 4) it
 *     would be 80.
 *     বাংলায়: total() আর average() double দেয়, তাই 323.0। largest()
 *     দেয় T, এখানে Integer, তাই 92 (.0 ছাড়া)। int ভাগ করলে 323 / 4 = 80
 *     হতো, double ভাগে 80.75।
 *
 *  4. Example 4: swap(seats, 0, 2) swaps the first and the last seat:
 *     Rahim, Karim, Sumi -> Sumi, Karim, Rahim. findMax(reactions) gives
 *     "love" because Strings compare alphabetically: haha < like < love.
 *     Scores use Integer[], not int[]: a type parameter T can only be an
 *     object type.
 *     বাংলায়: swap প্রথম আর শেষ সিট অদলবদল করে। String-এর তুলনা হয়
 *     বর্ণানুক্রমে, তাই সবচেয়ে "বড়" হলো love। T শুধু object টাইপ হতে
 *     পারে, তাই int[] নয়, Integer[]।
 *
 *  5. Example 5: sumAll() returns a double: 4 + 5 + 3 = 12.0 and
 *     850.0 + 1500.0 = 2350.0. printAll() accepts ArrayList<?>, a list of
 *     ANY type, and prints it with the list's own toString().
 *     বাংলায়: sumAll() double দেয়, তাই 12.0। ArrayList<?> মানে যেকোনো
 *     টাইপের লিস্ট নেওয়া যাবে।
 *
 *  6. The commented-out lines really are compile errors:
 *         products.save("Laptop");
 *         error: incompatible types: String cannot be converted to Product
 *         NumberStats<String> names = new NumberStats<>();
 *         error: type argument String is not within bounds of type-variable T
 *     বাংলায়: কমেন্ট করে রাখা লাইনগুলো চালু করলে সত্যিই এই compile
 *     error আসে। জেনেরিক্স ভুল টাইপ কম্পাইলের সময়েই আটকে দেয়।
 */
