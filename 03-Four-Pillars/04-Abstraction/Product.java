// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: Product.java  (used by Practice.java, Example 4)
//
// A shop product has NOTHING in common with a blog post
// (no shared parent class), but it can be shared too.
// =============================================================

public class Product implements Shareable {

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public void share(String platform) {
        System.out.println("Shared product \"" + name + "\" (" + price + " Tk) on " + platform);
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
 *  That is NOT a bug. Product is a blueprint (it implements Shareable)
 *  with no main() method. Practice.java uses it (Example 4), so run
 *  that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Product একটা ব্লুপ্রিন্ট (Shareable
 *  implement করে), এতে main() নেই। Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  things[1].share("Facebook")  prints:
 *     Shared product "Wireless Earbuds" (2200.0 Tk) on Facebook
 *  s.share("WhatsApp")  (s is a Shareable variable)  prints:
 *     Shared product "Smart Watch" (4500.0 Tk) on WhatsApp
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. 2200 and 4500 were passed as ints, but price is a double, so they
 *     print as "2200.0" and "4500.0".
 *     বাংলায়: 2200, 4500 int হিসেবে পাঠানো, কিন্তু price double, তাই
 *     ছাপা হয় 2200.0 আর 4500.0।
 *
 *  2. getPrice() is never called. Through the Shareable variable s it
 *     could not be called anyway: a Shareable variable only knows
 *     share().
 *     বাংলায়: getPrice() কেউ ডাকে না; Shareable variable দিয়ে ডাকাও
 *     যেত না, কারণ সে শুধু share() চেনে।
 *
 *  3. This Product is NOT the Product of 02-Inheritance. Each topic
 *     folder has its own classes, so the names can repeat safely.
 *     বাংলায়: এটা 02-Inheritance-এর Product নয়; প্রতিটি ফোল্ডারের
 *     ক্লাস আলাদা, তাই একই নাম থাকলেও সমস্যা নেই।
 */
