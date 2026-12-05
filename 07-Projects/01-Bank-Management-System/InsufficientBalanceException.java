// =============================================================
// Project 01 · Bank Management System
// InsufficientBalanceException.java: thrown when a withdrawal asks
// for more money than the account allows
// =============================================================

// "extends Exception" makes this a CHECKED exception: the compiler forces
// every caller of withdraw() to either handle it (try/catch) or pass it
// on (throws). A bank must never simply "forget" a failed withdrawal.
public class InsufficientBalanceException extends Exception {

    // Exceptions are Serializable; this number only keeps the compiler's
    // -Xlint warnings quiet. You can ignore this line.
    private static final long serialVersionUID = 1L;

    private final String accountNumber;
    private final double requestedAmount;
    private final double availableAmount;   // the most that could be withdrawn

    public InsufficientBalanceException(String accountNumber, double requestedAmount,
                                        double availableAmount) {
        // super(message) stores the message; getMessage() returns it later
        super(String.format("Cannot withdraw Tk %,.2f from %s. Available to withdraw: Tk %,.2f",
                requestedAmount, accountNumber, availableAmount));
        this.accountNumber = accountNumber;
        this.requestedAmount = requestedAmount;
        this.availableAmount = availableAmount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getRequestedAmount() {
        return requestedAmount;
    }

    public double getAvailableAmount() {
        return availableAmount;
    }

    // How much more money would have been needed
    public double getShortfall() {
        return requestedAmount - availableAmount;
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
 *  That is NOT a bug. This is an exception class with no main().
 *  Account.withdraw() throws it, and both of these files catch it, so
 *  run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। এটা একটা exception ক্লাস, এতে main() নেই।
 *  Account.withdraw() এটা throw করে, আর Main ও Practice এটা catch করে।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces
 * =====================================================================
 *
 *  It prints NOTHING itself. Its constructor builds the message, and the
 *  catch block prints e.getMessage() after "[ERROR] ".
 *
 *  java Main.java, section 3 (Rahim asks for 4,000):
 *     [ERROR] Cannot withdraw Tk 4,000.00 from ACC-1001. Available to withdraw: Tk 3,500.00
 *  getShortfall() returns 500.0 (4,000 - 3,500), used in:
 *             Short by Tk 500.00. Balance is still Tk 4,500.00
 *  java Main.java, section 4 (Karim asks for 8,000):
 *     [ERROR] Cannot withdraw Tk 8,000.00 from ACC-1003. Available to withdraw: Tk 5,000.00
 *  java Practice.java, option 4 with ACC-1001 and 4500:
 *     [ERROR] Cannot withdraw Tk 4,500.00 from ACC-1001. Available to withdraw: Tk 4,000.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "[ERROR] " is added by the catch block; the rest is the message
 *     made with String.format("%,.2f"), which is why 4000 shows as
 *     "4,000.00".
 *     বাংলায়: "[ERROR] " অংশটা catch ব্লক যোগ করে; বাকিটা exception-এর
 *     message, যা "%,.2f" দিয়ে বানানো, তাই 4000 দেখায় "4,000.00"।
 *
 *  2. It extends Exception, so it is CHECKED. Calling withdraw() without
 *     try/catch does not compile:
 *         error: unreported exception InsufficientBalanceException; must be caught or declared to be thrown
 *     বাংলায়: এটা checked exception; try/catch ছাড়া withdraw() কল করলে
 *     কম্পাইলই হয় না, ওপরের error আসে।
 *
 *  3. withdraw() throws BEFORE it changes the balance. That is why the
 *     output says "Balance is still Tk 4,500.00" and the refused amount
 *     never appears in the statement.
 *     বাংলায়: ব্যালান্স বদলানোর আগেই exception হয়, তাই ব্যালান্স 4,500.00-ই
 *     থাকে আর বাতিল উত্তোলন স্টেটমেন্টে আসে না।
 */
