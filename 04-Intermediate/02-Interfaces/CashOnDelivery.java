// =============================================================
// CashOnDelivery.java (used by Main.java)
// Signs only ONE contract (Payable): cash can't be refunded online.
// It also OVERRIDES the default method printReceipt().
// =============================================================

public class CashOnDelivery implements Payable {

    @Override
    public boolean pay(double amount) {
        if (!Payable.isValidAmount(amount)) {
            System.out.println("  Refused: " + amount + " is not a valid amount.");
            return false;
        }
        System.out.println("  Order confirmed. The delivery person will collect "
                + amount + " Tk.");
        return true;
    }

    @Override
    public String getMethodName() {
        return "Cash on delivery";
    }

    // Overriding a DEFAULT method: cash needs a different receipt text.
    @Override
    public void printReceipt(double amount) {
        System.out.println("  Receipt: " + amount + " Tk, to be paid in cash at the door");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CashOnDelivery.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CashOnDelivery
 *
 *  That is NOT a bug. CashOnDelivery is a blueprint with no main()
 *  method. Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CashOnDelivery একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  tanvirCash.pay(2500.0)           prints:
 *       Order confirmed. The delivery person will collect 2500.0 Tk.
 *  tanvirCash.printReceipt(2500.0)  (THIS class's override) prints:
 *       Receipt: 2500.0 Tk, to be paid in cash at the door
 *
 *  getMethodName() returns "Cash on delivery"; Main prints it as the
 *  heading line "Cash on delivery:".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. CashOnDelivery OVERRIDES the default printReceipt(), so its
 *     receipt is different from the card's and the wallet's
 *     ("Receipt: 2500.0 Tk paid by ..."). A default method is only a
 *     ready-made version; a class may replace it.
 *     বাংলায়: CashOnDelivery default printReceipt() override করেছে, তাই
 *     এর রসিদ কার্ড আর ওয়ালেটের চেয়ে আলাদা। default মেথড একটা তৈরি
 *     ভার্সন মাত্র; ক্লাস চাইলে সেটা বদলে নিতে পারে।
 *
 *  2. It implements ONLY Payable. That is why "tanvirCash is
 *     Refundable?" prints false, and why it cannot be put in the
 *     Refundable[] array in Main.
 *     বাংলায়: এটা শুধু Payable implement করে। তাই instanceof Refundable
 *     false দেখায়, আর Refundable[] array-তে একে রাখা যায় না।
 *
 *  3. Abstract interface methods are automatically public, so the
 *     class's version must be public too. Remove "public" from pay()
 *     and you get:
 *         error: pay(double) in CashOnDelivery cannot implement pay(double) in Payable
 *           attempting to assign weaker access privileges; was public
 *     বাংলায়: ইন্টারফেসের abstract মেথড নিজে থেকেই public, তাই ক্লাসেও
 *     public লিখতে হয়। public বাদ দিলে ওপরের error আসে।
 *
 *  4. The class has no fields and no constructor. Java adds an empty
 *     default constructor, so  new CashOnDelivery()  works.
 *     বাংলায়: এই ক্লাসে কোনো ফিল্ড বা কনস্ট্রাক্টর নেই। Java নিজেই একটা
 *     খালি default constructor দেয়, তাই new CashOnDelivery() চলে।
 */
