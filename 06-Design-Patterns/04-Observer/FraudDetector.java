// =============================================================
// FraudDetector: an observer (Practice.java, Example 1).
// Reacts ONLY to large withdrawals. Each observer decides for
// itself what is interesting: the subject just reports everything.
// =============================================================

public class FraudDetector implements BalanceListener {

    private static final double LIMIT = 50000;

    @Override
    public void onTransaction(String accountNo, String type, double amount, double newBalance) {
        if (type.equals("WITHDRAW") && amount >= LIMIT) {
            System.out.println("  [Fraud check] Large withdrawal of " + String.format("%.2f", amount)
                    + " Tk from A/C " + accountNo + " flagged for review");
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java FraudDetector.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: FraudDetector
 *
 *  That is NOT a bug. FraudDetector is a blueprint (an observer) with no
 *  main() method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। FraudDetector একটা ব্লুপ্রিন্ট (observer), এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  It is called 3 times but prints only ONCE, for account.withdraw(60000):
 *       [Fraud check] Large withdrawal of 60000.00 Tk from A/C 1001-2345 flagged for review
 *  For the 25000 deposit and the 3000 withdrawal it prints nothing.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Both tests must be true: type is "WITHDRAW" AND amount >= 50000.
 *     So a 70000 DEPOSIT is ignored, and a withdrawal of exactly 50000
 *     IS flagged (because of >=).
 *     বাংলায়: দুটো শর্তই সত্য হতে হবে: WITHDRAW এবং amount >= 50000। তাই
 *     70000 টাকার DEPOSIT উপেক্ষা হয়, আর ঠিক 50000 তোলা হলেও ধরা পড়ে।
 *
 *  2. Its line comes after the SMS line only because it was added
 *     second. Add FraudDetector first and the "[Fraud check]" line
 *     prints above the "[SMS to ...]" line.
 *     বাংলায়: এর লাইন SMS-এর পরে আসে শুধু কারণ এটা দ্বিতীয়তে যোগ
 *     হয়েছে। আগে যোগ করলে "[Fraud check]" লাইন SMS-এর ওপরে আসত।
 */
