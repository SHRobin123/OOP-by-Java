// =============================================================
// MobileWallet.java (used by Main.java)
// Another class that signs both contracts, in its own way.
// =============================================================

public class MobileWallet implements Payable, Refundable {

    private final String phoneNumber;
    private double balance;

    public MobileWallet(String phoneNumber, double balance) {
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (!Payable.isValidAmount(amount)) {
            System.out.println("  Refused: " + amount + " is not a valid amount.");
            return false;
        }
        if (amount > balance) {
            System.out.println("  Refused: wallet balance is only " + balance + " Tk.");
            return false;
        }
        balance = balance - amount;
        System.out.println("  Wallet " + phoneNumber + " paid " + amount
                + " Tk. Balance left: " + balance);
        return true;
    }

    @Override
    public String getMethodName() {
        return "Mobile wallet " + phoneNumber;
    }

    @Override
    public void refund(double amount) {
        balance = balance + amount;
        System.out.println("  Refunded " + amount + " Tk to wallet " + phoneNumber
                + ". Balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java MobileWallet.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: MobileWallet
 *
 *  That is NOT a bug. MobileWallet is a blueprint with no main() method.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। MobileWallet একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  nusratWallet.pay(2500.0)  prints:
 *       Wallet 01700-000111 paid 2500.0 Tk. Balance left: 500.0
 *  printReceipt(2500.0)      (Payable's default version) prints:
 *       Receipt: 2500.0 Tk paid by Mobile wallet 01700-000111
 *  nusratWallet.pay(1000.0)  prints:
 *       Refused: wallet balance is only 500.0 Tk.
 *  refund(500.0)             prints:
 *       Refunded 500.0 Tk to wallet 01700-000111. Balance: 1000.0
 *
 *  getMethodName() returns "Mobile wallet 01700-000111"; Main prints it
 *  as the heading line "Mobile wallet 01700-000111:".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Same contract as CreditCard, different body: the card says
 *     "charged ... Credit left", the wallet says "paid ... Balance
 *     left". The interface says WHAT to do; each class decides HOW.
 *     বাংলায়: CreditCard-এর মতো একই চুক্তি, কিন্তু ভেতরের কাজ আলাদা।
 *     ইন্টারফেস বলে কী করতে হবে, ক্লাস ঠিক করে কীভাবে করবে।
 *
 *  2. pay() returns a boolean. For 1000.0 it returns false, so Main
 *     does not call printReceipt(): there is no receipt in Order 2.
 *     বাংলায়: pay() true/false ফেরত দেয়। 1000.0-এর জন্য false, তাই
 *     Order 2-এ কোনো রসিদ ছাপা হয়নি।
 *
 *  3. Follow the balance: 3000.0 - 2500.0 = 500.0. 1000.0 is more than
 *     500.0, so it is refused. The refund adds 500.0, giving 1000.0.
 *     বাংলায়: ব্যালান্স: 3000 - 2500 = 500। 1000 তার বেশি, তাই বাতিল।
 *     রিফান্ডে 500 যোগ হয়ে 1000.0।
 */
