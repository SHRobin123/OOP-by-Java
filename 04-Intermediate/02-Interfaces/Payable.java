// =============================================================
// Payable.java (used by Main.java)
// The CONTRACT every payment method must follow.
// Shows: abstract methods, a constant, a default method and a
// static method inside an interface.
// =============================================================

public interface Payable {

    // Constant: automatically public static final (see 01-Static-and-Final)
    double MAX_AMOUNT = 50000.0;

    // Abstract methods: automatically public abstract.
    // Every class that implements Payable MUST write these two.
    boolean pay(double amount);

    String getMethodName();

    // Default method: it HAS a body. Every implementing class gets it
    // for free, and may override it if it needs something different.
    default void printReceipt(double amount) {
        System.out.println("  Receipt: " + amount + " Tk paid by " + getMethodName());
    }

    // Static method: belongs to the interface itself.
    // Call it on the interface name: Payable.isValidAmount(...)
    static boolean isValidAmount(double amount) {
        return amount > 0 && amount <= MAX_AMOUNT;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Payable.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Payable
 *
 *  (The message says "class" even though Payable is an interface.)
 *  That is NOT a bug. Payable is a contract with no main() method.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Payable একটা ইন্টারফেস (চুক্তি), এতে main()
 *  নেই। error-এ "class" লেখা থাকলেও এটা আসলে interface। Main.java এটা
 *  ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Only the DEFAULT method printReceipt() prints anything. It runs for
 *  the card and the wallet in Order 1:
 *       Receipt: 2500.0 Tk paid by Credit card ****4321
 *       Receipt: 2500.0 Tk paid by Mobile wallet 01700-000111
 *  (Cash on delivery overrides it, so its receipt line comes from
 *  CashOnDelivery.java.)
 *
 *  pay() and getMethodName() have no body here, so they print nothing
 *  in this file; the classes' own versions print. The constant and the
 *  static method give values that Main prints:
 *      Payable.MAX_AMOUNT             -> 50000.0
 *      Payable.isValidAmount(1200.0)  -> true
 *      Payable.isValidAmount(75000.0) -> false
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. An interface is a CONTRACT, not a real thing, so you cannot make
 *     an object of it. new Payable() gives:
 *         error: Payable is abstract; cannot be instantiated
 *     বাংলায়: ইন্টারফেস একটা চুক্তি, তাই এর অবজেক্ট বানানো যায় না;
 *     new Payable() লিখলে ওপরের error আসে।
 *
 *  2. The default printReceipt() calls getMethodName(). Payable has no
 *     body for it, so Java uses the version of the REAL object. That is
 *     why one receipt says "Credit card ****4321" and the other says
 *     "Mobile wallet 01700-000111".
 *     বাংলায়: default printReceipt() ভেতরে getMethodName() ডাকে, আর Java
 *     আসল অবজেক্টের ভার্সন চালায়। তাই একই মেথড দুই রসিদে দুই নাম ছাপে।
 *
 *  3. A field in an interface is automatically public static final.
 *     Payable.MAX_AMOUNT = 1.0;  gives:
 *         error: cannot assign a value to static final variable MAX_AMOUNT
 *     বাংলায়: ইন্টারফেসের ফিল্ড নিজে থেকেই public static final, তাই এর মান
 *     বদলানো যায় না।
 *
 *  4. A static interface method must be called with the INTERFACE name.
 *     rahimCard.isValidAmount(1200.0)  gives:
 *         error: cannot find symbol
 *     because static methods of an interface are NOT inherited by the
 *     classes that implement it. (Exam point: this is different from
 *     static methods of a normal class.)
 *     বাংলায়: ইন্টারফেসের static মেথড শুধু ইন্টারফেসের নাম দিয়ে ডাকতে হয়।
 *     implement করা ক্লাস এটা পায় না, তাই rahimCard দিয়ে ডাকলে
 *     "cannot find symbol" আসে।
 */
