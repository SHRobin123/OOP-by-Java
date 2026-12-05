// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: CardPayment.java  (used by Main.java)
//
// CardPayment IS-A Payment. It overrides pay() and adds
// a method of its own: getLastFourDigits().
// =============================================================

public class CardPayment extends Payment {

    private String lastFourDigits;     // we never store the full card number

    public CardPayment(String customerName, String lastFourDigits) {
        super(customerName);
        this.lastFourDigits = lastFourDigits;
    }

    // Only CardPayment has this method
    public String getLastFourDigits() {
        return lastFourDigits;
    }

    @Override
    public void pay(double amount) {
        double bankFee = amount * 1.5 / 100;     // example fee: 1.5%
        System.out.println("[Card]  " + getCustomerName() + ": " + amount + " Tk charged to card ****"
                + lastFourDigits + " (bank fee " + bankFee + " Tk)");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CardPayment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CardPayment
 *
 *  That is NOT a bug. CardPayment is a blueprint (a CHILD of Payment)
 *  with no main() method. Main.java uses it, so run that instead (from
 *  this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CardPayment একটা ব্লুপ্রিন্ট (Payment-এর
 *  child), এতে main() নেই। Main.java এটা ব্যবহার করে, তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Part 2, payment.pay(2000)  (a Payment variable) prints:
 *     [Card]  Rahim: 2000.0 Tk charged to card ****4821 (bank fee 30.0 Tk)
 *
 *  Part 3, processPayment(payments[0], 1200.0)  prints:
 *     [Card]  Nusrat: 1200.0 Tk charged to card ****1234 (bank fee 18.0 Tk)
 *
 *  Part 5, card.getLastFourDigits() returns "1234", and Main prints:
 *     Card on file for Nusrat: ****1234
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Bank fee = amount x 1.5 / 100: 2000 -> 30.0, 1200 -> 18.0.
 *     বাংলায়: ব্যাংক ফি = amount x 1.5 / 100: 2000-এ 30.0, 1200-এ 18.0।
 *
 *  2. In Part 2 the variable type is Payment, yet THIS pay() runs. The
 *     object decides which overridden method runs, not the variable.
 *     বাংলায়: Part 2-এ variable-এর type Payment, তবু এই ক্লাসের pay()
 *     চলে; কোন override চলবে তা অবজেক্ট ঠিক করে।
 *
 *  3. getLastFourDigits() exists only here. Main can call it only after
 *     checking  payments[i] instanceof CardPayment card , which also
 *     gives a CardPayment variable named card.
 *     বাংলায়: getLastFourDigits() শুধু এই ক্লাসে আছে; তাই Main আগে
 *     instanceof দিয়ে যাচাই করে, তারপর card variable দিয়ে এটা ডাকে।
 *
 *  4. "****" is plain text in the String, and "[Card]" is followed by
 *     two spaces so the names line up with the "[bKash] " line.
 *     বাংলায়: "****" শুধু লেখা; "[Card]"-এর পরে দুটো স্পেস, যাতে নামগুলো
 *     "[bKash] " লাইনের সাথে সোজা থাকে।
 */
