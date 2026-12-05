// =============================================================
// StockSubscriber: observer interface (Practice.java, Example 2).
// "PULL" style: the observer receives the subject itself and
// reads whatever it needs from it.
// =============================================================

public interface StockSubscriber {

    void backInStock(ProductStock product);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java StockSubscriber.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: StockSubscriber
 *
 *  That is NOT a bug. StockSubscriber is an interface (a contract) with
 *  no main() method. Practice.java uses it (through ProductStock and
 *  WaitingCustomer), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। StockSubscriber একটা interface, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! WaitingCustomer implements backInStock(), and it prints:
 *       Email to Nusrat: "Wireless Earbuds" is back (20 left). Buy now!
 *       Email to Mitu: "Wireless Earbuds" is back (20 left). Buy now!
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. PULL style: the observer gets the whole ProductStock object and
 *     reads what it needs (getName(), getQuantity()). BalanceListener is
 *     PUSH style: all the data comes as parameters.
 *     বাংলায়: এটা PULL পদ্ধতি: observer পুরো ProductStock অবজেক্টটা পায়
 *     আর দরকারি তথ্য নিজে পড়ে নেয়। BalanceListener হলো PUSH পদ্ধতি।
 *
 *  2. Having the subject also lets the observer act on it: WaitingCustomer
 *     calls product.cancel(this) to stop following after one email.
 *     বাংলায়: subject হাতে থাকায় observer তার ওপর কাজও করতে পারে:
 *     WaitingCustomer একটা ইমেইলের পর product.cancel(this) দিয়ে নিজেকে
 *     সরিয়ে নেয়।
 */
