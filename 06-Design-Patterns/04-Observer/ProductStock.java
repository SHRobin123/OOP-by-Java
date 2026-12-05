// =============================================================
// ProductStock: the subject (Practice.java, Example 2).
// "Notify me when it's back in stock" on an e-commerce site.
// =============================================================

import java.util.ArrayList;
import java.util.List;

public class ProductStock {

    private String name;
    private int quantity;
    private List<StockSubscriber> subscribers = new ArrayList<>();

    public ProductStock(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public void notifyMe(StockSubscriber subscriber) {
        if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
        }
    }

    public void cancel(StockSubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void restock(int amount) {
        boolean wasOutOfStock = (quantity == 0);
        quantity += amount;
        System.out.println(name + " restocked: " + quantity + " in stock");

        if (wasOutOfStock && quantity > 0) {
            // Loop over a COPY of the list, because each customer calls
            // cancel(this) inside backInStock(). Removing from the list we
            // are looping over would throw ConcurrentModificationException.
            for (StockSubscriber subscriber : new ArrayList<>(subscribers)) {
                subscriber.backInStock(this);
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getWaitingCount() {
        return subscribers.size();
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ProductStock.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ProductStock
 *
 *  That is NOT a bug. ProductStock is a blueprint (the subject) with no
 *  main() method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ProductStock একটা ব্লুপ্রিন্ট (subject), এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  earbuds.restock(20)  prints:
 *     Wireless Earbuds restocked: 20 in stock
 *  and then makes each waiting customer print an email line.
 *
 *  getName() and getWaitingCount() print nothing; they return values
 *  that Practice prints:
 *     Waiting for Wireless Earbuds: 2
 *     Waiting after the alerts: 0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. restock() loops over a COPY: new ArrayList<>(subscribers). Each
 *     customer removes itself during the loop. Loop over the real list
 *     instead and, with 2 waiting, Mitu is silently skipped (only
 *     Nusrat's email, then "Waiting after the alerts: 1"). With 3
 *     waiting (if Rafi had not cancelled) it crashes:
 *         Exception in thread "main" java.util.ConcurrentModificationException
 *     বাংলায়: restock() লিস্টের কপির ওপর loop চালায়, কারণ প্রত্যেক কাস্টমার
 *     loop চলার সময় নিজেকে সরিয়ে নেয়। আসল লিস্টের ওপর চালালে ২ জনের
 *     ক্ষেত্রে কোনো error ছাড়াই Mitu বাদ পড়ে; ৩ জন থাকলে ওপরের exception।
 *
 *  2. Emails go out only when stock goes from 0 to more than 0
 *     (wasOutOfStock). A second restock(20) later would send no emails.
 *     বাংলায়: স্টক 0 থেকে 0-এর বেশি হলেই শুধু ইমেইল যায়। পরে আবার
 *     restock(20) করলে কোনো ইমেইল যাবে না।
 */
