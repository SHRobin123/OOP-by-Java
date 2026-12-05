// =============================================================
// Project 03 · E-Commerce Cart
// BkashPayment.java: pay from a bKash mobile wallet
// =============================================================

public class BkashPayment extends PaymentMethod {

    private final String walletNumber;   // 11 digits, starts with "01", e.g. 01712345678
    private double walletBalance;        // simulated money in the wallet

    public BkashPayment(String walletNumber, double walletBalance) {
        String number = (walletNumber == null) ? "" : walletNumber.trim();
        if (!isDigits(number, 11) || !number.startsWith("01")) {
            throw new IllegalArgumentException("A bKash number must have 11 digits and start with 01.");
        }
        if (walletBalance < 0) {
            throw new IllegalArgumentException("Wallet balance cannot be negative.");
        }
        this.walletNumber = number;
        this.walletBalance = walletBalance;
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    // "017*****678": hide the middle digits
    public String getMaskedNumber() {
        return walletNumber.substring(0, 3) + "*****" + walletNumber.substring(8);
    }

    @Override
    public String getName() {
        return "bKash " + getMaskedNumber();
    }

    @Override
    public String pay(double amount) throws PaymentFailedException {
        checkAmount(amount);
        if (amount > walletBalance) {
            throw new PaymentFailedException(String.format(
                    "bKash balance too low: need Tk %,.2f, wallet has Tk %,.2f.", amount, walletBalance));
        }
        walletBalance = walletBalance - amount;
        return String.format("Tk %,.2f paid from bKash %s. Wallet balance left: Tk %,.2f.",
                amount, getMaskedNumber(), walletBalance);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java BkashPayment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: BkashPayment
 *
 *  That is NOT a bug. BkashPayment is a blueprint with no main().
 *  Main.java (sections 7 to 9) and Practice.java (payment method 2) use
 *  it, so run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BkashPayment একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  BkashPayment prints NOTHING itself. It returns Strings (or throws),
 *  and other code prints them:
 *
 *  getName() (with the masked number), section 7:
 *     bKash 017*****678         (pay now)
 *  The constructor refuses "1712345678" (10 digits, no leading 0):
 *     [ERROR] A bKash number must have 11 digits and start with 01.
 *  pay(4416.0) returns the note printed on the receipt, section 8:
 *       Note     :  Tk 4,416.00 paid from bKash 017*****678. Wallet balance left: Tk 1,584.00.
 *  pay(14450.0) throws, section 9:
 *     [ERROR] bKash 017*****678: bKash balance too low: need Tk 14,450.00, wallet has Tk 1,584.00.
 *  java Practice.java (wallet 5,000, total 5,050) prints:
 *     [ERROR] Payment failed: bKash balance too low: need Tk 5,050.00, wallet has Tk 5,000.00. Your cart is unchanged.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. getMaskedNumber(): substring(0, 3) gives "017", then "*****",
 *     then substring(8) gives "678". So 01712345678 prints as
 *     017*****678; the full number is never printed.
 *     বাংলায়: প্রথম ৩টা আর শেষের ৩টা অঙ্ক দেখায়, মাঝখানে *****; পুরো
 *     নম্বর কখনো ছাপা হয় না।
 *
 *  2. The wallet REMEMBERS what was spent: 6,000 - 4,416 = 1,584, so
 *     Nusrat's later 14,450 fails. pay() throws BEFORE it changes the
 *     balance, so a failed payment takes no money.
 *     বাংলায়: wallet খরচ মনে রাখে: 6,000 - 4,416 = 1,584। পেমেন্ট ব্যর্থ
 *     হলে ব্যালান্স বদলানোর আগেই exception হয়, তাই কোনো টাকা কাটে না।
 *
 *  3. Main prints the names with "%-25s", so every name takes 25
 *     characters and "(pay now)" lines up.
 *     বাংলায়: "%-25s" প্রতিটি নামকে ২৫ ঘর জায়গা দেয়, তাই ব্র্যাকেটগুলো
 *     এক লাইনে থাকে।
 */
