// =============================================================
// Topic 04-02: Interfaces
// Example: an online shop's checkout that accepts several
//          payment methods (Payable.java, Refundable.java,
//          CreditCard.java, MobileWallet.java, CashOnDelivery.java)
//
// How to run (from this folder):
//   java Main.java
// Java finds the other .java files in the same folder and
// compiles them automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create three payment methods
        // Each class has signed the Payable contract in its own way.
        CreditCard rahimCard = new CreditCard("Rahim Uddin", "4321", 20000.0);
        MobileWallet nusratWallet = new MobileWallet("01700-000111", 3000.0);
        CashOnDelivery tanvirCash = new CashOnDelivery();

        // STEP 2: One array of the INTERFACE type holds all three
        // The checkout only knows "this is something Payable".
        // Java calls the right pay() for each object (polymorphism).
        Payable[] methods = { rahimCard, nusratWallet, tanvirCash };

        System.out.println("=== Order 1: three customers each pay 2500.0 Tk ===");
        for (int i = 0; i < methods.length; i++) {
            Payable method = methods[i];
            System.out.println(method.getMethodName() + ":");
            if (method.pay(2500.0)) {
                method.printReceipt(2500.0);   // default method (CashOnDelivery overrides it)
            }
        }

        // STEP 3: The same call can give a different result
        System.out.println();
        System.out.println("=== Order 2: Nusrat pays 1000.0 Tk ===");
        System.out.println(nusratWallet.getMethodName() + ":");
        if (nusratWallet.pay(1000.0)) {        // only 500.0 left: refused
            nusratWallet.printReceipt(1000.0);
        }

        // STEP 4: The interface's constant and static method
        // Both are used through the INTERFACE name, no object needed.
        System.out.println();
        System.out.println("=== Interface constant and static method ===");
        System.out.println("Maximum per payment : " + Payable.MAX_AMOUNT);
        System.out.println("Is 1200.0 valid?    : " + Payable.isValidAmount(1200.0));
        System.out.println("Is 75000.0 valid?   : " + Payable.isValidAmount(75000.0));
        System.out.println(rahimCard.getMethodName() + ":");
        rahimCard.pay(75000.0);                // above MAX_AMOUNT: refused

        // STEP 5: One class, two interfaces: refunds
        // Only Refundable objects fit in this array.
        // Adding tanvirCash here would be a compile error.
        System.out.println();
        System.out.println("=== Refunds (allowed within " + Refundable.REFUND_DAYS + " days) ===");
        Refundable[] refundables = { rahimCard, nusratWallet };
        for (int i = 0; i < refundables.length; i++) {
            refundables[i].refund(500.0);
        }

        // STEP 6: Which contracts has each object signed?
        System.out.println();
        System.out.println("=== Who implements what? ===");
        System.out.println("rahimCard  is Payable?    " + (rahimCard instanceof Payable));
        System.out.println("rahimCard  is Refundable? " + (rahimCard instanceof Refundable));
        System.out.println("tanvirCash is Payable?    " + (tanvirCash instanceof Payable));
        System.out.println("tanvirCash is Refundable? " + (tanvirCash instanceof Refundable));

        // A Payable variable only "sees" the methods of Payable:
        Payable asPayable = rahimCard;
        // asPayable.refund(100.0);   // error: cannot find symbol (Payable has no refund method)
        System.out.println(asPayable.getMethodName() + " belongs to " + rahimCard.getHolderName());
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Order 1: three customers each pay 2500.0 Tk ===
 *     Credit card ****4321:
 *       Card ****4321 charged 2500.0 Tk. Credit left: 17500.0
 *       Receipt: 2500.0 Tk paid by Credit card ****4321
 *     Mobile wallet 01700-000111:
 *       Wallet 01700-000111 paid 2500.0 Tk. Balance left: 500.0
 *       Receipt: 2500.0 Tk paid by Mobile wallet 01700-000111
 *     Cash on delivery:
 *       Order confirmed. The delivery person will collect 2500.0 Tk.
 *       Receipt: 2500.0 Tk, to be paid in cash at the door
 *
 *     === Order 2: Nusrat pays 1000.0 Tk ===
 *     Mobile wallet 01700-000111:
 *       Refused: wallet balance is only 500.0 Tk.
 *
 *     === Interface constant and static method ===
 *     Maximum per payment : 50000.0
 *     Is 1200.0 valid?    : true
 *     Is 75000.0 valid?   : false
 *     Credit card ****4321:
 *       Refused: 75000.0 is not a valid amount.
 *
 *     === Refunds (allowed within 7 days) ===
 *       Refunded 500.0 Tk to card ****4321. Credit left: 18000.0
 *       Refunded 500.0 Tk to wallet 01700-000111. Balance: 1000.0
 *
 *     === Who implements what? ===
 *     rahimCard  is Payable?    true
 *     rahimCard  is Refundable? true
 *     tanvirCash is Payable?    true
 *     tanvirCash is Refundable? false
 *     Credit card ****4321 belongs to Rahim Uddin
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Order 1 runs the SAME three lines of code for each object, but
 *     each block of output is different. The array type is Payable,
 *     yet Java calls the pay() of the REAL object: CreditCard, then
 *     MobileWallet, then CashOnDelivery. That is polymorphism. The
 *     heading line ("Credit card ****4321:") comes from Main; the
 *     indented lines come from pay() and printReceipt() (their text
 *     starts with two spaces).
 *     বাংলায়: Order 1-এ প্রতিটি অবজেক্টের জন্য একই কোড চলে, কিন্তু আউটপুট
 *     আলাদা। array-র টাইপ Payable হলেও Java আসল অবজেক্টের pay() চালায়;
 *     এটাই polymorphism। শিরোনামের লাইন Main ছাপে, আর সামনে দুই স্পেস
 *     দেওয়া লাইনগুলো ছাপে pay() আর printReceipt()।
 *
 *  2. Look at the receipts. The card and the wallet print
 *     "Receipt: 2500.0 Tk paid by ...": that is the DEFAULT
 *     printReceipt() from Payable. Cash on delivery prints "... to be
 *     paid in cash at the door", because CashOnDelivery OVERRIDES the
 *     default method.
 *     বাংলায়: কার্ড আর ওয়ালেটের রসিদ আসে Payable-এর default
 *     printReceipt() থেকে। CashOnDelivery সেটা override করেছে, তাই তার
 *     রসিদের লেখা আলাদা।
 *
 *  3. Order 2 has NO receipt line. The wallet had 3000.0, paid 2500.0,
 *     so only 500.0 was left. pay(1000.0) printed "Refused..." and
 *     returned false, so the if in Main skipped printReceipt().
 *     বাংলায়: Order 2-এ কোনো রসিদ নেই। ওয়ালেটে ছিল 3000, 2500 খরচের পর
 *     বাকি 500। pay(1000.0) false ফেরত দিয়েছে, তাই Main-এর if
 *     printReceipt() চালায়নি।
 *
 *  4. Payable.MAX_AMOUNT and Payable.isValidAmount() are used with the
 *     INTERFACE name, no object needed. 75000.0 is more than 50000.0,
 *     so the card refuses it as "not a valid amount" (that check comes
 *     first in pay()). MAX_AMOUNT is a double, so it prints "50000.0";
 *     REFUND_DAYS is an int, so it prints "7".
 *     বাংলায়: ইন্টারফেসের constant আর static মেথড ইন্টারফেসের নাম দিয়েই
 *     ব্যবহার হয়। 75000.0 সীমা 50000.0-এর বেশি, তাই বাতিল। MAX_AMOUNT
 *     double বলে "50000.0", আর REFUND_DAYS int বলে শুধু "7" ছাপে।
 *
 *  5. Refunds: only Refundable objects fit in the Refundable[] array.
 *     Card: 17500.0 + 500.0 = 18000.0. Wallet: 500.0 + 500.0 = 1000.0.
 *     Adding tanvirCash to that array gives:
 *         error: incompatible types: CashOnDelivery cannot be converted to Refundable
 *     বাংলায়: Refundable[] array-তে শুধু Refundable অবজেক্টই রাখা যায়।
 *     tanvirCash রাখতে গেলে ওপরের error আসে, কারণ CashOnDelivery
 *     Refundable নয়।
 *
 *  6. instanceof tells which contracts an object has signed: tanvirCash
 *     is Payable (true) but not Refundable (false). A Payable variable
 *     can only call Payable's methods, so  asPayable.refund(100.0);
 *     gives:
 *         error: cannot find symbol
 *     even though the object behind it (rahimCard) has refund().
 *     বাংলায়: instanceof দেখায় কোন অবজেক্ট কোন ইন্টারফেস implement করেছে।
 *     Payable টাইপের ভেরিয়েবল দিয়ে শুধু Payable-এর মেথডই ডাকা যায়, তাই
 *     asPayable.refund() লিখলে "cannot find symbol" error আসে।
 */
