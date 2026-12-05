// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// Example: an online shop's checkout and payment system
//
// Files used: Main.java (this file) + Checkout.java, Payment.java,
//             CardPayment.java, BkashPayment.java, CashPayment.java
//
// How to run (from this folder):
//   java Main.java
// Java 22+ compiles the other .java files automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Compile-time polymorphism (method OVERLOADING)
        // Same method name, different parameters. The COMPILER chooses
        // which version to call by looking at the arguments.
        System.out.println("=== 1. Overloading: one name, many parameter lists ===");
        Checkout checkout = new Checkout();
        System.out.println("One item             : " + checkout.calculateTotal(450.0));
        System.out.println("3 pieces             : " + checkout.calculateTotal(450.0, 3));
        System.out.println("3 pieces, 10% off    : " + checkout.calculateTotal(450.0, 3, 10));
        double[] cart = {120.0, 450.0, 1500.0};
        System.out.println("Whole cart           : " + checkout.calculateTotal(cart));

        // STEP 2: Upcasting
        // A child object stored in a PARENT-type variable. Always allowed,
        // because a CardPayment IS-A Payment.
        System.out.println();
        System.out.println("=== 2. Upcasting ===");
        Payment payment = new CardPayment("Rahim", "4821");
        payment.pay(2000);          // which pay() runs? CardPayment's!
        // payment.getLastFourDigits();   // error: cannot find symbol (a Payment variable doesn't know this method)

        // STEP 3: Runtime polymorphism (dynamic method dispatch)
        // One array of Payment, three different kinds of objects.
        // The SAME line p.pay(...) runs a DIFFERENT method each time.
        System.out.println();
        System.out.println("=== 3. Dynamic method dispatch ===");
        Payment[] payments = {
            new CardPayment("Nusrat", "1234"),
            new BkashPayment("Karim", "01700-000001"),
            new CashPayment("Mitu")
        };
        double[] amounts = {1200.0, 850.0, 640.0};

        for (int i = 0; i < payments.length; i++) {
            processPayment(payments[i], amounts[i]);
        }

        // STEP 4: instanceof and downcasting (classic form)
        // To use a child-only method, check the real type first,
        // then cast the reference DOWN to the child type.
        System.out.println();
        System.out.println("=== 4. instanceof + downcasting ===");
        for (int i = 0; i < payments.length; i++) {
            Payment p = payments[i];
            if (p instanceof BkashPayment) {
                BkashPayment bkash = (BkashPayment) p;    // downcast: safe, we just checked
                System.out.println(p.getCustomerName() + " uses bKash:");
                bkash.sendOtp();                          // child-only method
            } else {
                System.out.println(p.getCustomerName() + " does not need an OTP");
            }
        }

        // STEP 5: Pattern-matching instanceof (modern shortcut, Java 16+)
        // Check AND cast in one go: 'card' is ready to use inside the if.
        System.out.println();
        System.out.println("=== 5. Pattern-matching instanceof ===");
        for (int i = 0; i < payments.length; i++) {
            if (payments[i] instanceof CardPayment card) {
                System.out.println("Card on file for " + card.getCustomerName()
                        + ": ****" + card.getLastFourDigits());
            }
        }

        // A WRONG downcast compiles, but crashes when the program runs:
        // CardPayment wrong = (CardPayment) payments[1];   // ClassCastException: payments[1] is a BkashPayment
    }

    // Written ONCE, works for every kind of Payment, even ones
    // invented later (e.g. a NagadPayment class) without changing this code.
    public static void processPayment(Payment p, double amount) {
        p.pay(amount);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === 1. Overloading: one name, many parameter lists ===
 *     One item             : 450.0
 *     3 pieces             : 1350.0
 *     3 pieces, 10% off    : 1215.0
 *     Whole cart           : 2070.0
 *
 *     === 2. Upcasting ===
 *     [Card]  Rahim: 2000.0 Tk charged to card ****4821 (bank fee 30.0 Tk)
 *
 *     === 3. Dynamic method dispatch ===
 *     [Card]  Nusrat: 1200.0 Tk charged to card ****1234 (bank fee 18.0 Tk)
 *     [bKash] Karim: 850.0 Tk sent from 01700-000001
 *     [Cash]  Mitu: please keep 640.0 Tk ready for the delivery person
 *
 *     === 4. instanceof + downcasting ===
 *     Nusrat does not need an OTP
 *     Karim uses bKash:
 *             OTP sent to 01700-000001
 *     Mitu does not need an OTP
 *
 *     === 5. Pattern-matching instanceof ===
 *     Card on file for Nusrat: ****1234
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Only Main.java has main(). Checkout, Payment, CardPayment,
 *     BkashPayment and CashPayment are blueprints; "java Main.java"
 *     compiles them for you.
 *     বাংলায়: শুধু Main.java-তে main() আছে; বাকি পাঁচটা ক্লাস ব্লুপ্রিন্ট,
 *     "java Main.java" চালালে সেগুলোও কম্পাইল হয়ে যায়।
 *
 *  2. Part 1 (overloading): four calculateTotal() methods with the same
 *     name. The COMPILER picks one by looking at the arguments:
 *     (450.0) -> 450.0, (450.0, 3) -> 1350.0,
 *     (450.0, 3, 10) -> 1350 - 135 = 1215.0, (cart) -> 120 + 450 + 1500
 *     = 2070.0. All of them return a double, so all end in ".0".
 *     বাংলায়: একই নামের চারটা মেথড; argument দেখে compiler ঠিক করে কোনটা
 *     চলবে (compile-time polymorphism)। সবগুলো double ফেরত দেয়, তাই ".0"।
 *
 *  3. Part 2 (upcasting): the variable is a Payment, but the object is a
 *     CardPayment, so pay() runs CardPayment's version. That is why the
 *     line starts with "[Card]". Bank fee: 2000 x 1.5 / 100 = 30.0.
 *     বাংলায়: variable-এর type Payment, কিন্তু অবজেক্ট CardPayment, তাই
 *     CardPayment-এর pay() চলে; লাইনের শুরুতে "[Card]"।
 *
 *  4. Part 3 (dynamic method dispatch): the SAME line p.pay(amount) in
 *     processPayment() printed three DIFFERENT formats: [Card], [bKash],
 *     [Cash]. Java looks at the real object at RUNTIME. The extra space
 *     after "[Card]" and "[Cash]" is inside the Strings, so the names
 *     line up under "[bKash] ".
 *     বাংলায়: একই লাইন p.pay(amount) তিনবার তিন রকম আউটপুট দিল, কারণ
 *     runtime-এ আসল অবজেক্ট দেখে মেথড বাছাই হয়। "[Card]" আর "[Cash]"-এর
 *     পরের বাড়তি স্পেস নামগুলো সোজা লাইনে রাখার জন্য।
 *
 *  5. Part 4: only Karim's object IS-A BkashPayment, so only he gets
 *     the OTP line (8 spaces in front, printed by sendOtp()). Part 5:
 *     only Nusrat's payment in the array is a CardPayment, so there is
 *     just ONE line. Rahim's card from Part 2 is not in the array.
 *     বাংলায়: শুধু Karim-এর অবজেক্ট BkashPayment, তাই শুধু তার OTP লাইন
 *     আসে। Part 5-এ array-তে কার্ড শুধু Nusrat-এর, তাই একটাই লাইন।
 *
 *  6. A wrong downcast compiles but CRASHES at runtime. Un-comment the
 *     last line and all the output above is printed, then (one long
 *     line in the terminal, shortened here):
 *         Exception in thread "main" java.lang.ClassCastException: class
 *         BkashPayment cannot be cast to class CardPayment (...)
 *     A child-only method through a parent variable fails even earlier,
 *     at compile time:  payment.getLastFourDigits();  gives
 *         error: cannot find symbol
 *     বাংলায়: ভুল downcast কম্পাইল হয়, কিন্তু রান করার সময় ওপরের
 *     ClassCastException দিয়ে প্রোগ্রাম থেমে যায়। আর Payment variable
 *     দিয়ে child-এর মেথড ডাকলে কম্পাইলের সময়ই error আসে।
 */
