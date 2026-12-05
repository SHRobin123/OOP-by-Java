// =============================================================
// Topic 04 (Advanced): Lambdas and Streams
// Example: filtering and analysing products in an online shop
//   - anonymous class -> lambda -> method reference (sorting)
//   - forEach
//   - streams: filter, map, sorted, limit, collect, count, sum, average
//   - Optional: a result that might be missing
//
// Files used: Main.java, Product.java
//
// How to run (from this folder):
//   java Main.java
// =============================================================

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // STEP 1: The shop's catalogue
        List<Product> products = new ArrayList<>();
        products.add(new Product("Wireless Mouse", "Electronics", 850, 4.5, 40));
        products.add(new Product("Mechanical Keyboard", "Electronics", 4500, 4.7, 15));
        products.add(new Product("Headphones", "Electronics", 12500, 4.8, 5));
        products.add(new Product("Java Programming Book", "Books", 950, 4.6, 25));
        products.add(new Product("Data Structures Book", "Books", 780, 4.2, 0));
        products.add(new Product("Cotton Panjabi", "Fashion", 2200, 4.1, 12));
        products.add(new Product("Smart Watch", "Electronics", 6800, 3.9, 8));
        products.add(new Product("Backpack", "Fashion", 1600, 4.4, 0));
        System.out.println("=== STEP 1: " + products.size() + " products in the catalogue ===");

        // STEP 2: Sort by price, written three ways (all three do the same job)
        System.out.println();
        System.out.println("=== STEP 2: Sorting by price, three ways ===");

        // 2a. Anonymous class: the old way (a class with no name, created on the spot)
        List<Product> copy1 = new ArrayList<>(products);
        Collections.sort(copy1, new Comparator<Product>() {
            @Override
            public int compare(Product a, Product b) {
                return Double.compare(a.getPrice(), b.getPrice());
            }
        });
        System.out.println("Anonymous class  -> cheapest: " + copy1.get(0).getName());

        // 2b. Lambda: only the parameters and the body are left
        List<Product> copy2 = new ArrayList<>(products);
        copy2.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
        System.out.println("Lambda           -> cheapest: " + copy2.get(0).getName());

        // 2c. Method reference: "compare products by their getPrice()"
        List<Product> byPrice = new ArrayList<>(products);
        byPrice.sort(Comparator.comparingDouble(Product::getPrice));
        System.out.println("Method reference -> cheapest: " + byPrice.get(0).getName());

        // STEP 3: forEach: "do this for every element"
        System.out.println();
        System.out.println("=== STEP 3: forEach (sorted by price) ===");
        byPrice.forEach(p -> System.out.println(String.format("%9.1f", p.getPrice()) + "  " + p.getName()));

        // STEP 4: filter + collect: electronics under 5000 Tk
        List<Product> cheapElectronics = products.stream()
                .filter(p -> p.getCategory().equals("Electronics"))   // keep only electronics
                .filter(p -> p.getPrice() < 5000)                      // ...that cost under 5000
                .collect(Collectors.toList());                         // gather the result in a List
        System.out.println();
        System.out.println("=== STEP 4: Electronics under 5000 Tk ===");
        cheapElectronics.forEach(System.out::println);                 // method reference to println

        // STEP 5: map: turn each Product into something else (here: its name)
        List<String> topRatedNames = products.stream()
                .filter(p -> p.getRating() >= 4.5)
                .map(Product::getName)                                 // Product -> String
                .collect(Collectors.toList());
        System.out.println();
        System.out.println("=== STEP 5: Names of products rated 4.5 or more ===");
        System.out.println(topRatedNames);

        // STEP 6: sorted + limit: the 3 most expensive products
        System.out.println();
        System.out.println("=== STEP 6: Top 3 most expensive ===");
        products.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .limit(3)
                .forEach(p -> System.out.println("  " + p));

        // STEP 7: count, sum, average
        long inStock = products.stream()
                .filter(p -> p.getStock() > 0)
                .count();
        double stockValue = products.stream()
                .mapToDouble(p -> p.getPrice() * p.getStock())         // a stream of double values
                .sum();
        double averageRating = products.stream()
                .mapToDouble(Product::getRating)
                .average()                                             // an OptionalDouble (list could be empty)
                .orElse(0.0);
        System.out.println();
        System.out.println("=== STEP 7: Numbers ===");
        System.out.println("Products in stock : " + inStock);
        System.out.println("Total stock value : " + stockValue);
        System.out.println("Average rating    : " + String.format("%.2f", averageRating));

        // STEP 8: Optional: a result that may or may not exist
        Optional<Product> cheapestBook = products.stream()
                .filter(p -> p.getCategory().equals("Books"))
                .min(Comparator.comparingDouble(Product::getPrice));
        Optional<String> firstToy = products.stream()
                .filter(p -> p.getCategory().equals("Toys"))           // there are no toys!
                .map(Product::getName)
                .findFirst();

        System.out.println();
        System.out.println("=== STEP 8: Optional ===");
        System.out.println("cheapestBook          : " + cheapestBook);
        if (cheapestBook.isPresent()) {
            System.out.println("Cheapest book         : " + cheapestBook.get().getName());
        }
        System.out.println("firstToy              : " + firstToy);
        System.out.println("firstToy.orElse(...)  : " + firstToy.orElse("No toys found"));

        // The original list was never changed by any of the streams above
        System.out.println();
        System.out.println("Original first product is still: " + products.get(0).getName());
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: 8 products in the catalogue ===
 *
 *     === STEP 2: Sorting by price, three ways ===
 *     Anonymous class  -> cheapest: Data Structures Book
 *     Lambda           -> cheapest: Data Structures Book
 *     Method reference -> cheapest: Data Structures Book
 *
 *     === STEP 3: forEach (sorted by price) ===
 *         780.0  Data Structures Book
 *         850.0  Wireless Mouse
 *         950.0  Java Programming Book
 *        1600.0  Backpack
 *        2200.0  Cotton Panjabi
 *        4500.0  Mechanical Keyboard
 *        6800.0  Smart Watch
 *       12500.0  Headphones
 *
 *     === STEP 4: Electronics under 5000 Tk ===
 *     Wireless Mouse (Tk 850.0)
 *     Mechanical Keyboard (Tk 4500.0)
 *
 *     === STEP 5: Names of products rated 4.5 or more ===
 *     [Wireless Mouse, Mechanical Keyboard, Headphones, Java Programming Book]
 *
 *     === STEP 6: Top 3 most expensive ===
 *       Headphones (Tk 12500.0)
 *       Smart Watch (Tk 6800.0)
 *       Mechanical Keyboard (Tk 4500.0)
 *
 *     === STEP 7: Numbers ===
 *     Products in stock : 6
 *     Total stock value : 268550.0
 *     Average rating    : 4.40
 *
 *     === STEP 8: Optional ===
 *     cheapestBook          : Optional[Data Structures Book (Tk 780.0)]
 *     Cheapest book         : Data Structures Book
 *     firstToy              : Optional.empty
 *     firstToy.orElse(...)  : No toys found
 *
 *     Original first product is still: Wireless Mouse
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. STEP 2: the anonymous class, the lambda and the method reference
 *     do the SAME job, so all three say "Data Structures Book" (780.0 is
 *     the lowest price). Each one sorts its own COPY of the list, so the
 *     original list keeps its order. That is why the last line still
 *     says "Wireless Mouse": streams and copies never changed products.
 *     বাংলায়: তিনভাবেই একই কাজ হয়, তাই তিনটাই একই উত্তর দেয়। প্রত্যেকে
 *     লিস্টের কপি সাজায়, তাই আসল লিস্টের ক্রম বদলায় না (শেষ লাইন দেখো)।
 *
 *  2. STEP 3: %9.1f prints the price with 1 decimal, right-aligned in 9
 *     characters, so the names line up in one column. STEP 4 and STEP 5
 *     are NOT sorted: filter keeps the order of the original list
 *     (Wireless Mouse first, because it was added first).
 *     বাংলায়: %9.1f দাম ৯ ঘরে ডানদিকে সাজিয়ে ছাপে, তাই নামগুলো এক
 *     লাইনে থাকে। filter মূল লিস্টের ক্রমই রাখে, নতুন করে সাজায় না।
 *
 *  3. STEP 5 prints [ ... ] because collect(Collectors.toList()) gives a
 *     List, and map(Product::getName) turned each Product into a String.
 *     STEP 4 prints whole Products, using Product.toString():
 *     "Wireless Mouse (Tk 850.0)".
 *     বাংলায়: map() প্রতিটি Product-কে তার নামে (String) বদলে দেয়, তাই
 *     STEP 5-এ শুধু নামের লিস্ট [ ... ] ছাপে।
 *
 *  4. STEP 6: comparingDouble(...) sorts cheapest first; .reversed()
 *     flips it to most expensive first; limit(3) keeps only the first 3.
 *     বাংলায়: reversed() ক্রম উল্টে দামি থেকে সস্তা করে, আর limit(3)
 *     প্রথম ৩টা রেখে বাকি বাদ দেয়।
 *
 *  5. STEP 7: count() returns a long: 6 products have stock > 0 (the two
 *     with 0 are Data Structures Book and Backpack). Stock value = the
 *     sum of price x stock = 268550.0. The raw average rating is
 *     4.3999999999999995 (double maths is not exact), so
 *     String.format("%.2f", ...) rounds it to "4.40".
 *     বাংলায়: double-এর হিসাবে গড় আসে 4.3999999999999995; %.2f সেটাকে
 *     দুই দশমিকে গোল করে 4.40 দেখায়।
 *
 *  6. STEP 8: printing an Optional shows Optional[...] when there is a
 *     value and Optional.empty when there is none. Use orElse(...) for a
 *     safe default. Calling firstToy.get() on the empty Optional crashes:
 *         Exception in thread "main" java.util.NoSuchElementException: No value present
 *     বাংলায়: Optional-এ মান থাকলে Optional[...] আর না থাকলে
 *     Optional.empty ছাপে। খালি Optional-এ get() কল করলে exception হয়;
 *     তাই orElse() বা isPresent() ব্যবহার করো।
 */
