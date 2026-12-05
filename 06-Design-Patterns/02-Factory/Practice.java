// =============================================================
// Topic 06-02: Factory Pattern (more practice examples)
//
// Classes used (each in its own file in this folder):
//   Example 1: PaymentMethod, BkashPayment, NagadPayment, CardPayment, PaymentFactory
//   Example 2: BankAccount, SavingsAccount, CurrentAccount, AccountFactory
//   Example 3: DeliveryVehicle, Motorbike, CoveredVan,
//              DeliveryService, CityDelivery, NationwideDelivery
//   Example 4: SocialPost
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: E-commerce checkout (simple factory) ----------
        // Three customers pay with three different methods.
        // The checkout code is the same for all of them.
        System.out.println("=== Example 1: Payment Factory ===");
        String[] chosenMethods = {"bkash", "CARD", "Nagad"};
        double[] amounts = {1250.0, 4999.0, 780.0};

        for (int i = 0; i < chosenMethods.length; i++) {
            PaymentMethod method = PaymentFactory.create(chosenMethods[i]);
            method.pay(amounts[i]);
        }
        System.out.println();

        // ---------- Example 2: Banking (factory with parameters and rules) ----------
        // The factory checks the bank's opening rules BEFORE creating the account.
        System.out.println("=== Example 2: Account Factory ===");
        BankAccount rahim = AccountFactory.open("SAVINGS", "Rahim Uddin", 20000.0);
        BankAccount karim = AccountFactory.open("current", "Karim Traders", 150000.0);
        rahim.printSummary();
        karim.printSummary();

        try {
            AccountFactory.open("SAVINGS", "Sabbir Ahmed", 200.0);   // too little money
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            AccountFactory.open("CRYPTO", "Sabbir Ahmed", 9000.0);   // no such type
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println();

        // ---------- Example 3: Delivery (the factory METHOD pattern) ----------
        // shipOrder() is written ONCE in DeliveryService.
        // Each subclass only decides which vehicle createVehicle() returns.
        System.out.println("=== Example 3: Factory Method (delivery) ===");
        DeliveryService city = new CityDelivery();
        DeliveryService nationwide = new NationwideDelivery();

        city.shipOrder("Rice cooker", "Dhanmondi, Dhaka");
        nationwide.shipOrder("Office chair", "Agrabad, Chattogram");
        System.out.println();

        // ---------- Example 4: Social media (static factory methods) ----------
        // Named creation methods are easier to read than one big constructor.
        System.out.println("=== Example 4: Static Factory Methods (posts) ===");
        SocialPost post1 = SocialPost.textPost("Rafi", "Finished my Java OOP lab!");
        SocialPost post2 = SocialPost.photoPost("Mitu", "Sunset at Cox's Bazar", "sunset.jpg");
        SocialPost post3 = SocialPost.videoPost("Tanvir", "My first coding vlog", "vlog1.mp4", 245);

        System.out.println(post1.display());
        System.out.println(post2.display());
        System.out.println(post3.display());

        try {
            SocialPost.videoPost("Tanvir", "A very long vlog", "vlog2.mp4", 900);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Payment Factory ===
 *     bKash : paid 1250.00 Tk + fee 18.75 Tk (OTP sent to your phone)
 *     Card  : paid 4999.00 Tk + fee 99.98 Tk (3-D Secure check passed)
 *     Nagad : paid 780.00 Tk + fee 7.80 Tk (PIN confirmed)
 *
 *     === Example 2: Account Factory ===
 *     Savings account of Rahim Uddin | balance 20000.00 | interest per year 1200.00
 *     Current account of Karim Traders | balance 150000.00 | interest per year 0.00
 *     Rejected: A savings account needs at least 500.00 Tk to open
 *     Rejected: Unknown account type: CRYPTO
 *
 *     === Example 3: Factory Method (delivery) ===
 *     Packing "Rice cooker"...
 *       Motorbike rider weaves through city traffic to Dhanmondi, Dhaka with "Rice cooker"
 *       Delivered. Tracking SMS sent to the customer.
 *     Packing "Office chair"...
 *       Covered van drives down the highway to Agrabad, Chattogram with "Office chair"
 *       Delivered. Tracking SMS sent to the customer.
 *
 *     === Example 4: Static Factory Methods (posts) ===
 *     [TEXT] Rafi: Finished my Java OOP lab!
 *     [PHOTO] Mitu: Sunset at Cox's Bazar (sunset.jpg)
 *     [VIDEO] Tanvir: My first coding vlog (vlog1.mp4) 245s
 *     Rejected: Videos can be at most 600 seconds
 *
 *  The output is exactly the same every time you run it.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Money is printed with String.format("%.2f", x): ALWAYS two digits
 *     after the point. 780 * 0.01 is 7.8 as a double, and plain println
 *     would show "7.8" and "1250.0"; %.2f shows "7.80" and "1250.00".
 *     The fees: 1250 x 1.5% = 18.75, 4999 x 2% = 99.98, 780 x 1% = 7.80.
 *     বাংলায়: টাকা দেখাতে %.2f ব্যবহার হয়েছে, তাই দশমিকের পরে সবসময়
 *     দুই ঘর। সাধারণ println দিলে 7.8 আর 1250.0 আসত; %.2f দেয় 7.80
 *     আর 1250.00।
 *
 *  2. Example 1: "bkash", "CARD" and "Nagad" are typed in mixed case,
 *     yet all three work, because PaymentFactory does
 *     trim().toUpperCase() first. The loop only knows the interface
 *     PaymentMethod; it never sees BkashPayment, CardPayment or
 *     NagadPayment.
 *     বাংলায়: ছোট-বড় হাতের অক্ষর মিশিয়ে লিখলেও তিনটাই কাজ করে, কারণ
 *     factory আগে trim().toUpperCase() করে নেয়। লুপ শুধু PaymentMethod
 *     interface চেনে, আসল ক্লাসগুলো দেখেই না।
 *
 *  3. Example 2: interest = balance x rate, so 20000 x 0.06 = 1200.00
 *     and 150000 x 0.0 = 0.00. Both "Rejected" lines come from
 *     AccountFactory throwing an exception BEFORE any account is made
 *     (200 is less than 500, and "CRYPTO" matches no case). "Rejected: "
 *     is added by Practice; the rest is the exception's message.
 *     বাংলায়: সুদ = ব্যালান্স x হার: 20000 x 0.06 = 1200.00, আর current
 *     অ্যাকাউন্টে 0.00। দুটো "Rejected" লাইনই আসে কারণ factory অ্যাকাউন্ট
 *     বানানোর আগেই নিয়ম যাচাই করে exception ছোড়ে।
 *
 *  4. Example 3: shipOrder() is written ONCE, in DeliveryService, and it
 *     prints the "Packing" and "Delivered" lines for both orders. Only
 *     the middle line differs: it comes from the vehicle that
 *     createVehicle() returned (Motorbike for CityDelivery, CoveredVan
 *     for NationwideDelivery). The two leading spaces are inside those
 *     strings, which is why those lines look indented.
 *     বাংলায়: shipOrder() একবারই লেখা, তাই "Packing" আর "Delivered"
 *     লাইন দুটো দুই অর্ডারেই একই। শুধু মাঝের লাইন আলাদা, কারণ সেটা আসে
 *     createVehicle() যে vehicle দেয় তার deliver() থেকে।
 *
 *  5. Example 4: display() RETURNS the text and Practice prints it. The
 *     TEXT post has no "(file)" part because its mediaFile is null, and
 *     only the VIDEO post gets "245s". The 900-second video is refused
 *     (900 > 600), so no fourth post is created.
 *     বাংলায়: display() লেখাটা ফেরত দেয়, Practice সেটা ছাপে। টেক্সট
 *     পোস্টে mediaFile null, তাই "(...)" অংশ নেই; শুধু ভিডিওতে "245s"।
 *     900 সেকেন্ড 600-এর বেশি, তাই চতুর্থ পোস্টটা তৈরিই হয়নি।
 */
