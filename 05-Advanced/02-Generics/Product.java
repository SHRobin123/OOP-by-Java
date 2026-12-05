// =============================================================
// Product: a simple class used by Practice.java
// =============================================================

public class Product {

    private String code;
    private String name;
    private double price;

    public Product(String code, String name, double price) {
        this.code = code;
        this.name = name;
        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " (Tk " + price + ")";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Product.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Product
 *
 *  That is NOT a bug. Product is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Product একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Examples 1 and 2 of  java Practice.java)
 * =====================================================================
 *
 *  Product prints NOTHING itself. toString() returns "name (Tk price)",
 *  which appears whenever a Product is printed:
 *     GET /products/P100 : SUCCESS -> Wireless Mouse (Tk 850.0)
 *     Product at position 1 : Keyboard (Tk 1500.0)
 *
 *  getPrice() returns 850.0, 1500.0 and 2500.0, used in:
 *     Price for 2 units  : 1700.0
 *     Total of all prices   : 4850.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Product is NOT generic. It is the type we plug INTO the generic
 *     classes: ApiResponse<Product> and Repository<Product>. Because of
 *     that, getData() and findAll() give back real Products, no casts.
 *     বাংলায়: Product নিজে জেনেরিক নয়; এটাকে জেনেরিক ক্লাসের ভেতরে
 *     টাইপ হিসেবে বসানো হয় (Repository<Product>), তাই cast লাগে না।
 *
 *  2. The price is a double, so it prints as 850.0 and the sums are
 *     doubles too: 850.0 + 1500.0 + 2500.0 = 4850.0.
 *     বাংলায়: price double, তাই 850.0 আকারে ছাপে, যোগফলও double।
 *
 *  3. getCode() and getName() are not called by Practice. They are
 *     there for you to use in the exercises.
 *     বাংলায়: getCode() আর getName() Practice-এ ব্যবহার হয়নি; এগুলো
 *     তোমার exercise-এর জন্য রাখা।
 */
