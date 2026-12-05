// =============================================================
// CreditCard.java (used by Main.java)
// ONE class that signs TWO contracts: Payable and Refundable.
// =============================================================

public class CreditCard implements Payable, Refundable {

    private final String holderName;
    private final String lastFourDigits;
    private double availableCredit;     // how much can still be spent

    public CreditCard(String holderName, String lastFourDigits, double creditLimit) {
        this.holderName = holderName;
        this.lastFourDigits = lastFourDigits;
        this.availableCredit = creditLimit;
    }

    // ---------- from Payable ----------

    @Override
    public boolean pay(double amount) {
        // The interface's static method, called on the interface name
        if (!Payable.isValidAmount(amount)) {
            System.out.println("  Refused: " + amount + " is not a valid amount.");
            return false;
        }
        if (amount > availableCredit) {
            System.out.println("  Refused: only " + availableCredit + " Tk credit left.");
            return false;
        }
        availableCredit = availableCredit - amount;
        System.out.println("  Card ****" + lastFourDigits + " charged " + amount
                + " Tk. Credit left: " + availableCredit);
        return true;
    }

    @Override
    public String getMethodName() {
        return "Credit card ****" + lastFourDigits;
    }

    // printReceipt() is NOT written here: CreditCard uses the default
    // version from Payable as it is.

    // ---------- from Refundable ----------

    @Override
    public void refund(double amount) {
        availableCredit = availableCredit + amount;
        System.out.println("  Refunded " + amount + " Tk to card ****" + lastFourDigits
                + ". Credit left: " + availableCredit);
    }

    // ---------- the class's own methods ----------

    public String getHolderName() {
        return holderName;
    }

    public double getAvailableCredit() {
        return availableCredit;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CreditCard.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CreditCard
 *
 *  That is NOT a bug. CreditCard is a blueprint with no main() method.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CreditCard একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  rahimCard.pay(2500.0)   prints:
 *       Card ****4321 charged 2500.0 Tk. Credit left: 17500.0
 *  printReceipt(2500.0)    is NOT written here; Payable's default
 *  version prints:
 *       Receipt: 2500.0 Tk paid by Credit card ****4321
 *  rahimCard.pay(75000.0)  prints:
 *       Refused: 75000.0 is not a valid amount.
 *  refund(500.0)           prints:
 *       Refunded 500.0 Tk to card ****4321. Credit left: 18000.0
 *
 *  getMethodName() returns "Credit card ****4321" and getHolderName()
 *  returns "Rahim Uddin". Main prints them, for example in the last
 *  line: "Credit card ****4321 belongs to Rahim Uddin".
 *  The line "Refused: only ... Tk credit left." never appears in this
 *  run.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. CreditCard signs TWO contracts, so it must write EVERY abstract
 *     method of both: pay(), getMethodName() (Payable) and refund()
 *     (Refundable). Delete refund() and you get:
 *         error: CreditCard is not abstract and does not override abstract method refund(double) in Refundable
 *     বাংলায়: CreditCard দুটো ইন্টারফেস implement করে, তাই দুটোরই সব
 *     abstract মেথড লিখতে হয়। refund() মুছে দিলে ওপরের error আসে।
 *
 *  2. Follow the credit: 20000.0 - 2500.0 = 17500.0. pay(75000.0)
 *     changes nothing (it is refused). The refund adds 500.0, giving
 *     18000.0.
 *     বাংলায়: ক্রেডিট: 20000 - 2500 = 17500। 75000 বাতিল হওয়ায় কিছু
 *     বদলায়নি। রিফান্ডে 500 যোগ হয়ে 18000.0।
 *
 *  3. pay() checks Payable.isValidAmount() FIRST. 75000.0 is above
 *     MAX_AMOUNT, so the message is "not a valid amount", and the
 *     credit check never runs. Change the order of the two ifs and the
 *     message changes too.
 *     বাংলায়: pay() আগে isValidAmount() দেখে। 75000.0 সীমার বেশি, তাই
 *     "not a valid amount" আসে; ক্রেডিটের শর্ত আর দেখাই হয় না।
 */
