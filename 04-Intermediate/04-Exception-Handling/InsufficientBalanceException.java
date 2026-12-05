// =============================================================
// InsufficientBalanceException.java (used by Main.java)
// Our OWN exception. It extends Exception, so it is a CHECKED
// exception: the compiler forces every caller to deal with it.
// =============================================================

public class InsufficientBalanceException extends Exception {

    // Every exception class is Serializable; this version number stops
    // javac/VS Code from warning about it. You can ignore it for now.
    private static final long serialVersionUID = 1L;

    private final double shortfall;   // how much money was missing

    public InsufficientBalanceException(String message, double shortfall) {
        super(message);               // hand the message to Exception, so getMessage() returns it
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java InsufficientBalanceException.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: InsufficientBalanceException
 *
 *  That is NOT a bug. This is an exception class with no main() method.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। এটা একটা exception class, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  This class prints NOTHING. It only CARRIES information: a message
 *  (getMessage()) and the missing amount (getShortfall()). Main prints
 *  them in these lines:
 *     Error: Cannot withdraw 3500.0 from ACC-1002: balance is only 2000.0
 *     Short by: 1500.0
 *       Cannot withdraw 9000.0 from ACC-1001: balance is only 2500.0
 *     Transfer failed: Cannot withdraw 10000.0 from ACC-1002: balance is only 3000.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. It extends Exception (not RuntimeException), so it is a CHECKED
 *     exception: the compiler forces callers to catch it or declare it
 *     with "throws".
 *     বাংলায়: এটা Exception-কে extend করে, RuntimeException-কে নয়; তাই
 *     এটা checked exception। কম্পাইলার caller-কে catch করতে বা throws
 *     লিখতে বাধ্য করে।
 *
 *  2. super(message) hands the text to Exception, and that is where
 *     getMessage() reads it. Delete super(message) and STEP 2 prints
 *     "Error: null" instead of the real message.
 *     বাংলায়: super(message) মেসেজটা Exception-এর কাছে পাঠায়, আর
 *     getMessage() সেখান থেকেই পড়ে। super(message) না লিখলে STEP 2-এ
 *     "Error: null" ছাপা হয়।
 *
 *  3. A custom exception can carry EXTRA data. shortfall is our own
 *     field, so Main can print "Short by: 1500.0"; built-in exceptions
 *     cannot tell you that.
 *     বাংলায়: নিজের exception-এ বাড়তি তথ্য রাখা যায়; shortfall আমাদের
 *     নিজের ফিল্ড, তাই Main "Short by: 1500.0" ছাপতে পারে।
 *
 *  4. serialVersionUID only keeps the compiler quiet. Without it,
 *     javac -Xlint:all  warns:
 *         warning: [serial] serializable class InsufficientBalanceException has no definition of serialVersionUID
 *     It does not change the output.
 *     বাংলায়: serialVersionUID শুধু কম্পাইলারের warning বন্ধ রাখে; এটা
 *     না থাকলে ওপরের warning আসে, কিন্তু আউটপুট বদলায় না।
 */
