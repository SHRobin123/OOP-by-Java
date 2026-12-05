// =============================================================
// Topic 03: Attributes
// Example: products in an online shop (Product.java)
//
// How to run (from this folder):
//   java Main.java
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create two Product objects
        Product phone = new Product("Smartphone X1", 18500.0, 25);
        Product headphones = new Product("Wireless Headphones", 2200.0, 40);

        // STEP 2: Show every attribute of phone
        // category, discountPercent and isOnSale were never set,
        // so they print their DEFAULT values.
        System.out.println("=== New product: default values ===");
        phone.showDetails();

        // STEP 3: Read single attributes with the dot operator
        System.out.println();
        System.out.println("=== Reading attributes ===");
        System.out.println(phone.name + " costs " + phone.price + " " + phone.currency);
        System.out.println(headphones.name + " costs " + headphones.price + " " + headphones.currency);

        // STEP 4: Update attributes with the dot operator
        phone.category = "Electronics";
        phone.discountPercent = 10;
        phone.isOnSale = true;
        phone.price = phone.price - (phone.price * phone.discountPercent / 100);  // 18500 - 1850
        phone.stock = phone.stock - 3;                                             // 3 phones sold

        System.out.println();
        System.out.println("=== phone after updating ===");
        phone.showDetails();

        // STEP 5: Each object has its OWN copy of every attribute
        System.out.println();
        System.out.println("=== headphones did not change ===");
        headphones.showDetails();

        // STEP 6: LOCAL variables: they live only inside main
        int quantity = 2;                               // local variable
        double bill = headphones.price * quantity;      // local variable
        System.out.println();
        System.out.println("=== A local calculation ===");
        System.out.println("Bill for " + quantity + " headphones: " + bill + " Tk");

        // STEP 7: The static variable is ONE shared copy for the whole class
        System.out.println();
        System.out.println("=== Static (shared) variable ===");
        System.out.println("Products created: " + Product.totalProducts);
        Product charger = new Product("Fast Charger", 950.0, 100);
        System.out.println("Created " + charger.name);
        System.out.println("Products created: " + Product.totalProducts);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === New product: default values ===
 *     Product  : Smartphone X1
 *     Price    : 18500.0 Tk
 *     Stock    : 25
 *     Category : null
 *     Discount : 0%
 *     On sale  : false
 *
 *     === Reading attributes ===
 *     Smartphone X1 costs 18500.0 Tk
 *     Wireless Headphones costs 2200.0 Tk
 *
 *     === phone after updating ===
 *     Product  : Smartphone X1
 *     Price    : 16650.0 Tk
 *     Stock    : 22
 *     Category : Electronics
 *     Discount : 10%
 *     On sale  : true
 *
 *     === headphones did not change ===
 *     Product  : Wireless Headphones
 *     Price    : 2200.0 Tk
 *     Stock    : 40
 *     Category : null
 *     Discount : 0%
 *     On sale  : false
 *
 *     === A local calculation ===
 *     Bill for 2 headphones: 4400.0 Tk
 *
 *     === Static (shared) variable ===
 *     Products created: 2
 *     Created Fast Charger
 *     Products created: 3
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Category, Discount and On sale print "null", "0%" and "false"
 *     for a new product. The constructor never sets these attributes,
 *     so they keep their DEFAULT values: String -> null, int -> 0,
 *     boolean -> false. headphones still shows them at the end.
 *     বাংলায়: category, discountPercent আর isOnSale কনস্ট্রাক্টরে সেট
 *     হয় না, তাই এদের default মান থাকে: String হলে null, int হলে 0,
 *     boolean হলে false। headphones-এ শেষ পর্যন্ত এগুলোই দেখা যায়।
 *
 *  2. Every price line ends with "Tk" although the constructor never
 *     sets currency. It gets its starting value right where it is
 *     declared: String currency = "Tk";
 *     বাংলায়: কনস্ট্রাক্টর currency সেট করে না, তবু সব দামের পাশে
 *     "Tk" আসে, কারণ ঘোষণা করার জায়গাতেই এর শুরুর মান দেওয়া আছে।
 *
 *  3. The new phone price: 18500.0 - (18500.0 * 10 / 100)
 *     = 18500.0 - 1850.0 = 16650.0, and the stock is 25 - 3 = 22.
 *     price is a double, so the answer is a double and prints with
 *     ".0". stock is an int, so 22 prints without ".0".
 *     বাংলায়: নতুন দাম 18500.0 - 1850.0 = 16650.0, স্টক 25 - 3 = 22।
 *     price double, তাই ফলাফলে ".0" থাকে; stock int, তাই থাকে না।
 *
 *  4. Updating phone did NOT change headphones: every object has its
 *     OWN copy of every instance variable. Same with the bill:
 *     2200.0 * 2 = 4400.0 uses the headphones' own price.
 *     বাংলায়: phone বদলালেও headphones বদলায়নি, কারণ প্রতিটি
 *     অবজেক্টের প্রতিটি instance variable-এর নিজস্ব কপি থাকে।
 *
 *  5. quantity and bill are LOCAL variables: they live only inside
 *     main() and get NO default value. If you write  int quantity;
 *     with no value and then use it, javac stops with:
 *         Main.java:47: error: variable quantity might not have been initialized
 *     বাংলায়: quantity আর bill হলো local variable: এরা শুধু main()-এর
 *     ভেতরে থাকে, আর কোনো default মান পায় না। মান না দিয়ে ব্যবহার
 *     করলে ওপরের error আসে। (ফিল্ড কিন্তু default মান পায়।)
 *
 *  6. "Products created" shows 2, not 0: phone and headphones were
 *     already made in STEP 1, and every constructor call adds 1 to the
 *     static variable. After the charger it shows 3. A static variable
 *     is ONE shared copy, so we read it with the class name:
 *     Product.totalProducts.
 *     বাংলায়: এখানে 0 নয়, 2 দেখায়, কারণ STEP 1-এ দুটো প্রোডাক্ট তৈরি
 *     হয়েছে, আর প্রতিবার কনস্ট্রাক্টর static কাউন্টারে 1 যোগ করে।
 *     charger তৈরির পর হয় 3। static variable পুরো ক্লাসের একটাই কপি,
 *     তাই এটা ক্লাসের নাম দিয়ে পড়া হয়: Product.totalProducts।
 */
