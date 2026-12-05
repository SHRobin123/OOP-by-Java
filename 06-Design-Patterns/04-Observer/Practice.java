// =============================================================
// Topic 06-04: Observer Pattern (more practice examples)
//
// Classes used (each in its own file in this folder):
//   Example 1: BalanceListener, MonitoredAccount, SmsAlertService, FraudDetector
//   Example 2: StockSubscriber, ProductStock, WaitingCustomer
//   Example 3: NoticeListener, NoticeBoard (observers written as lambdas)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Banking alerts ----------
        // Two very different observers watch the same account.
        // The SMS service reacts to everything; the fraud detector
        // only to big withdrawals.
        System.out.println("=== Example 1: Bank Account Alerts ===");
        MonitoredAccount account = new MonitoredAccount("1001-2345", 50000);
        account.addListener(new SmsAlertService("01711-000111"));
        account.addListener(new FraudDetector());

        account.deposit(25000);
        account.withdraw(3000);
        account.withdraw(60000);    // big one: the fraud detector reacts
        System.out.println();

        // ---------- Example 2: E-commerce "notify me when back in stock" ----------
        // Customers subscribe to an out-of-stock product. Each one gets ONE
        // email when it returns, then unsubscribes itself.
        System.out.println("=== Example 2: Back-in-Stock Alerts ===");
        ProductStock earbuds = new ProductStock("Wireless Earbuds", 0);
        WaitingCustomer nusrat = new WaitingCustomer("Nusrat");
        WaitingCustomer rafi = new WaitingCustomer("Rafi");
        WaitingCustomer mitu = new WaitingCustomer("Mitu");

        earbuds.notifyMe(nusrat);
        earbuds.notifyMe(rafi);
        earbuds.notifyMe(mitu);
        earbuds.cancel(rafi);       // Rafi bought it somewhere else
        System.out.println("Waiting for " + earbuds.getName() + ": " + earbuds.getWaitingCount());

        earbuds.restock(20);
        System.out.println("Waiting after the alerts: " + earbuds.getWaitingCount());
        System.out.println();

        // ---------- Example 3: University notice board (lambda observers) ----------
        // NoticeListener has one method, so each channel is just a lambda.
        System.out.println("=== Example 3: Notice Board with Lambda Observers ===");
        NoticeBoard board = new NoticeBoard();

        board.subscribe(notice -> System.out.println("  [Student app] " + notice));
        board.subscribe(notice -> {
            // Guardians only want exam-related notices: the observer filters
            if (notice.toLowerCase().contains("exam")) {
                System.out.println("  [Guardian SMS] " + notice);
            }
        });

        // To unsubscribe a lambda later, keep a reference to it
        NoticeListener websiteBanner = notice -> System.out.println("  [Website banner] " + notice);
        board.subscribe(websiteBanner);

        board.publish("Mid-term exam routine published for CSE-2nd year");
        board.publish("Campus will remain closed on Friday");

        board.unsubscribe(websiteBanner);   // the website is under maintenance
        board.publish("Final exam form fill-up deadline: 20 December");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Bank Account Alerts ===
 *     DEPOSIT 25000.00 -> balance 75000.00
 *       [SMS to 01711-000111] A/C 1001-2345: DEPOSIT of 25000.00 Tk. Balance: 75000.00 Tk
 *     WITHDRAW 3000.00 -> balance 72000.00
 *       [SMS to 01711-000111] A/C 1001-2345: WITHDRAW of 3000.00 Tk. Balance: 72000.00 Tk
 *     WITHDRAW 60000.00 -> balance 12000.00
 *       [SMS to 01711-000111] A/C 1001-2345: WITHDRAW of 60000.00 Tk. Balance: 12000.00 Tk
 *       [Fraud check] Large withdrawal of 60000.00 Tk from A/C 1001-2345 flagged for review
 *
 *     === Example 2: Back-in-Stock Alerts ===
 *     Waiting for Wireless Earbuds: 2
 *     Wireless Earbuds restocked: 20 in stock
 *       Email to Nusrat: "Wireless Earbuds" is back (20 left). Buy now!
 *       Email to Mitu: "Wireless Earbuds" is back (20 left). Buy now!
 *     Waiting after the alerts: 0
 *
 *     === Example 3: Notice Board with Lambda Observers ===
 *     NOTICE: Mid-term exam routine published for CSE-2nd year
 *       [Student app] Mid-term exam routine published for CSE-2nd year
 *       [Guardian SMS] Mid-term exam routine published for CSE-2nd year
 *       [Website banner] Mid-term exam routine published for CSE-2nd year
 *     NOTICE: Campus will remain closed on Friday
 *       [Student app] Campus will remain closed on Friday
 *       [Website banner] Campus will remain closed on Friday
 *     NOTICE: Final exam form fill-up deadline: 20 December
 *       [Student app] Final exam form fill-up deadline: 20 December
 *       [Guardian SMS] Final exam form fill-up deadline: 20 December
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: every transaction prints the subject's line first
 *     ("DEPOSIT 25000.00 -> balance 75000.00"), then the listeners in
 *     the order they were added: SMS first, fraud check second.
 *     Balance: 50000 + 25000 = 75000, - 3000 = 72000, - 60000 = 12000.
 *     বাংলায়: Example 1-এ প্রতিটা লেনদেনে আগে subject-এর লাইন, তারপর
 *     listener-রা যে ক্রমে যোগ হয়েছে সেই ক্রমে: আগে SMS, পরে fraud
 *     check। ব্যালান্স: 50000 + 25000 = 75000, - 3000 = 72000,
 *     - 60000 = 12000।
 *
 *  2. The fraud detector is silent for the first two transactions. The
 *     subject reports EVERYTHING; each observer decides for itself what
 *     matters. FraudDetector only reacts to a WITHDRAW of 50000 or more.
 *     বাংলায়: প্রথম দুই লেনদেনে fraud detector চুপ। subject সব খবরই
 *     দেয়; কোনটা দরকারি তা প্রত্যেক observer নিজে ঠিক করে।
 *     FraudDetector শুধু 50000 বা তার বেশি WITHDRAW-এ সাড়া দেয়।
 *
 *  3. Example 2: Rafi cancelled before the restock, so only Nusrat and
 *     Mitu get emails (in the order they subscribed). The count drops
 *     from 2 to 0 because each customer calls cancel(this) itself.
 *     ProductStock loops over a COPY of the list; loop over the real
 *     list and Mitu is silently skipped (only Nusrat's email, then
 *     "Waiting after the alerts: 1"), with no error at all.
 *     বাংলায়: Example 2-এ Rafi রিস্টকের আগেই বাতিল করেছে, তাই শুধু Nusrat
 *     আর Mitu ইমেইল পায় (subscribe-এর ক্রমে)। প্রত্যেকে নিজেই
 *     cancel(this) কল করে, তাই সংখ্যা 2 থেকে 0। ProductStock লিস্টের
 *     কপির ওপর loop চালায়; আসল লিস্টের ওপর চালালে কোনো error ছাড়াই
 *     Mitu বাদ পড়ে যেত।
 *
 *  4. Example 3: the order is always Student app, Guardian SMS, Website
 *     banner. The guardian lambda filters: "Campus will remain closed"
 *     has no "exam", so that notice has only 2 lines. The website banner
 *     was unsubscribed before the last notice, so it is missing there.
 *     বাংলায়: Example 3-এ ক্রম সবসময় Student app, Guardian SMS, Website
 *     banner। guardian lambda ছেঁকে নেয়: "Campus will remain closed"-এ
 *     "exam" নেই, তাই সেখানে মাত্র ২টা লাইন। শেষ নোটিশের আগে website
 *     banner unsubscribe হয়েছে, তাই সেখানে সেটা নেই।
 *
 *  5. Common mistake: unsubscribing by writing the lambda AGAIN, as in
 *     board.unsubscribe(notice -> System.out.println("  [Website banner] " + notice));
 *     gives no error, but a new lambda is a NEW object, so the old one
 *     stays and "[Website banner] Final exam ..." still prints. Keep the
 *     lambda in a variable (websiteBanner) and pass that variable.
 *     বাংলায়: সাধারণ ভুল: একই lambda আবার লিখে unsubscribe করলে কোনো
 *     error আসে না, কিন্তু নতুন lambda মানে নতুন object, তাই পুরোনোটা
 *     থেকেই যায়। lambda-টা একটা ভেরিয়েবলে রাখো আর সেটাই পাঠাও।
 */
