// =============================================================
// Project 03 · E-Commerce Cart
// DiscountStrategy.java: the Strategy pattern interface.
// Every discount rule ("Eid 10% off", "Tk 200 off") is a separate
// class that implements this ONE method.
// =============================================================

// The checkout code only knows "some DiscountStrategy". It never asks
// WHICH one it got. To add a new offer, we write a new class: the
// checkout code does not change at all.
public interface DiscountStrategy {

    // How much money to take off this cart (return 0 if the offer does not apply)
    double calculateDiscount(Cart cart);

    // A short label for the receipt. Classes override this; a lambda strategy
    // (see Shop.checkout) keeps this default text.
    default String getDescription() {
        return "Special offer";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java DiscountStrategy.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: DiscountStrategy
 *
 *  That is NOT a bug. DiscountStrategy is an interface (a contract)
 *  with no main(). Main.java (section 6) and Practice.java (checkout
 *  offers) use it, so run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। DiscountStrategy একটা interface, এতে main()
 *  নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  An interface prints NOTHING. It only promises calculateDiscount()
 *  and gives a default getDescription(). Section 6 calls both on three
 *  different strategies:
 *     Eid Sale: 10% off, max Tk 500.00               -> discount Tk   484.00
 *     Tk 200.00 off on orders of Tk 2,000.00 or more -> discount Tk   200.00
 *     Special offer                                  -> discount Tk   100.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "Special offer" is the DEFAULT getDescription() written in this
 *     interface. The lambda  cart -> 100  cannot override it, so it
 *     keeps that text.
 *     বাংলায়: "Special offer" হলো এই interface-এর default মেথডের লেখা;
 *     lambda সেটা বদলাতে পারে না।
 *
 *  2. There is only ONE abstract method, so a lambda can be a strategy:
 *     cart -> 100  in Main, and  Shop.NO_DISCOUNT = cart -> 0.0. The
 *     lambda must take one parameter;  (a, b) -> 0.0  gives:
 *         error: incompatible types: incompatible parameter types in lambda expression
 *     বাংলায়: abstract মেথড একটাই, তাই lambda দিয়েও strategy বানানো যায়;
 *     তবে প্যারামিটার একটাই হতে হবে।
 *
 *  3. new DiscountStrategy()  gives:
 *         error: DiscountStrategy is abstract; cannot be instantiated
 *     বাংলায়: interface-এর অবজেক্ট সরাসরি বানানো যায় না।
 */
