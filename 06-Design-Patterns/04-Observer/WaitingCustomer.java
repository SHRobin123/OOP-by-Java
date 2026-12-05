// =============================================================
// WaitingCustomer: an observer (Practice.java, Example 2).
// Wants ONE alert only, so it unsubscribes itself after the first.
// =============================================================

public class WaitingCustomer implements StockSubscriber {

    private String name;

    public WaitingCustomer(String name) {
        this.name = name;
    }

    @Override
    public void backInStock(ProductStock product) {
        // PULL the data we need from the subject
        System.out.println("  Email to " + name + ": \"" + product.getName() + "\" is back ("
                + product.getQuantity() + " left). Buy now!");
        product.cancel(this);   // one-time alert: stop following
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java WaitingCustomer.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: WaitingCustomer
 *
 *  That is NOT a bug. WaitingCustomer is a blueprint (an observer) with
 *  no main() method. Practice.java uses it, so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। WaitingCustomer একটা ব্লুপ্রিন্ট (observer),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  backInStock(earbuds), called by restock(20), prints (Rafi had
 *  already cancelled, so only two customers):
 *       Email to Nusrat: "Wireless Earbuds" is back (20 left). Buy now!
 *       Email to Mitu: "Wireless Earbuds" is back (20 left). Buy now!
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Nusrat comes before Mitu because she subscribed first. The text
 *     "Wireless Earbuds" and "20 left" are PULLED from the product with
 *     getName() and getQuantity(). \" prints a double quote.
 *     বাংলায়: Nusrat আগে subscribe করেছে, তাই তার ইমেইল আগে।
 *     "Wireless Earbuds" আর "20 left" product থেকে getName() আর
 *     getQuantity() দিয়ে পড়ে নেওয়া (PULL)। \" দিলে ডাবল কোট ছাপা হয়।
 *
 *  2. product.cancel(this) makes it a one-time alert, which is why
 *     "Waiting after the alerts: 0". It is safe only because
 *     ProductStock loops over a copy of its list.
 *     বাংলায়: product.cancel(this) একবারের অ্যালার্ট বানায়, তাই শেষে
 *     "Waiting after the alerts: 0"। এটা নিরাপদ শুধু কারণ ProductStock
 *     তার লিস্টের কপির ওপর loop চালায়।
 */
