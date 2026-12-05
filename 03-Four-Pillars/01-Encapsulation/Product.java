// =============================================================
// Topic 01: Encapsulation (03 · Four Pillars)
// File: Product.java  (used by Practice.java, Example 2)
//
// An e-commerce product. The stock can only change through
// sell() and restock(), so it can never go below zero.
// =============================================================

public class Product {

    // ---------- Fields (all private) ----------
    private String productId;    // read-only
    private String name;         // read-only (kept simple)
    private double price;        // read-write, but must stay positive
    private int stock;           // read-only from outside: use sell()/restock()

    // ---------- Constructor ----------
    public Product(String productId, String name, double price, int stock) {
        this.productId = productId;
        this.name = name;
        this.price = 1.0;        // a safe value, in case the price below is rejected
        setPrice(price);         // validation lives in ONE place: the setter
        if (stock < 0) {
            this.stock = 0;
        } else {
            this.stock = stock;
        }
    }

    // ---------- Getters ----------
    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // A "computed" getter: there is no inStock field.
    public boolean isInStock() {
        return stock > 0;
    }

    // ---------- Setter with validation ----------
    public void setPrice(double price) {
        if (price <= 0) {
            System.out.println("Price rejected for " + name + ": price must be more than 0.");
            return;
        }
        this.price = price;
    }

    // ---------- The only ways to change the stock ----------
    public void sell(int quantity) {
        if (quantity <= 0) {
            System.out.println("Sale rejected: quantity must be at least 1.");
            return;
        }
        if (quantity > stock) {
            System.out.println("Sale rejected: only " + stock + " " + name + " left in stock.");
            return;
        }
        stock = stock - quantity;
        System.out.println("Sold " + quantity + " x " + name + ". Stock left: " + stock);
    }

    public void restock(int quantity) {
        if (quantity <= 0) {
            System.out.println("Restock rejected: quantity must be at least 1.");
            return;
        }
        stock = stock + quantity;
        System.out.println("Restocked " + quantity + " x " + name + ". Stock now: " + stock);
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
 *  Practice.java uses it (Example 2), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Product একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে (Example 2), তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  phone.sell(3)            prints:
 *     Sold 3 x Walton Phone. Stock left: 2
 *  phone.sell(4)            prints:
 *     Sale rejected: only 2 Walton Phone left in stock.
 *  phone.sell(-1)           prints:
 *     Sale rejected: quantity must be at least 1.
 *  phone.restock(10)        prints:
 *     Restocked 10 x Walton Phone. Stock now: 12
 *  phone.setPrice(-200)     prints:
 *     Price rejected for Walton Phone: price must be more than 0.
 *  phone.setPrice(14999.0)  prints NOTHING (the price is accepted).
 *
 *  The getters and isInStock() print nothing. They return the values,
 *  and Practice prints:
 *     Walton Phone | Price: 14999.0 | Stock: 12 | In stock: true
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. stock is an int, so it prints as "2" and "12". price is a double,
 *     so it prints as "14999.0".
 *     বাংলায়: stock হলো int, তাই ছাপা হয় 2, 12; price হলো double, তাই
 *     ছাপা হয় 14999.0।
 *
 *  2. setPrice() prints only when it REJECTS a price. A successful
 *     setPrice(14999.0) is silent, which is why there is no "price
 *     changed" line.
 *     বাংলায়: setPrice() শুধু বাতিল করলে কিছু ছাপে; সফল হলে চুপ থাকে।
 *
 *  3. The constructor calls setPrice(price), so even a NEW product is
 *     checked. new Product("P-1", "Pen", 0, 5) prints
 *     "Price rejected for Pen: price must be more than 0." and the price
 *     stays at the safe value 1.0 (tested).
 *     বাংলায়: constructor নিজেই setPrice() ডাকে, তাই নতুন অবজেক্টও যাচাই
 *     হয়। দাম 0 দিলে rejected লাইন ছাপে আর দাম থাকে 1.0।
 *
 *  4. There is no setStock(). Stock changes only through sell() and
 *     restock(). Writing  phone.setStock(100);  gives:
 *         error: cannot find symbol
 *           symbol:   method setStock(int)
 *     বাংলায়: setStock() নেই; stock বদলায় শুধু sell() আর restock() দিয়ে।
 *     setStock() লিখলে ওপরের error আসে।
 */
