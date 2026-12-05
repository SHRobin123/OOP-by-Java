// =============================================================
// Project 03 · E-Commerce Cart
// FlatDiscount.java: "Tk X off when you spend at least Tk Y"
// =============================================================

public class FlatDiscount implements DiscountStrategy {

    private final double amountOff;       // e.g. 200
    private final double minimumSpend;    // e.g. 2000

    public FlatDiscount(double amountOff, double minimumSpend) {
        if (amountOff <= 0) {
            throw new IllegalArgumentException("Amount off must be greater than 0.");
        }
        if (minimumSpend < amountOff) {
            throw new IllegalArgumentException("Minimum spend must be at least the amount off.");
        }
        this.amountOff = amountOff;
        this.minimumSpend = minimumSpend;
    }

    @Override
    public double calculateDiscount(Cart cart) {
        if (cart.getSubtotal() >= minimumSpend) {
            return amountOff;
        }
        return 0;   // offer does not apply: spend more!
    }

    @Override
    public String getDescription() {
        return String.format("Tk %,.2f off on orders of Tk %,.2f or more", amountOff, minimumSpend);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java FlatDiscount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: FlatDiscount
 *
 *  That is NOT a bug. FlatDiscount is a blueprint with no main().
 *  Main.java (sections 6 and 9) and Practice.java (offer 3) use it, so
 *  run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। FlatDiscount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  FlatDiscount prints NOTHING itself. It returns the discount and a
 *  description:
 *
 *  getDescription() and calculateDiscount(rahimCart), section 6:
 *     Tk 200.00 off on orders of Tk 2,000.00 or more -> discount Tk   200.00
 *  The same strategy at Nusrat's checkout (section 9), and in
 *  java Practice.java  with offer 3:
 *       Discount : -Tk     200.00  (Tk 200.00 off on orders of Tk 2,000.00 or more)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The discount is the same 200 for ANY cart of at least 2,000:
 *     4,840, 14,650 and 5,250 all get 200. A smaller cart gets 0, and
 *     the receipt would say "Discount :  none".
 *     বাংলায়: 2,000 বা তার বেশি হলে সবসময় 200 টাকা ছাড়; কম হলে ছাড় 0।
 *
 *  2. The constructor checks its own values: the amount off must be more
 *     than 0, and the minimum spend at least the amount off.
 *     বাংলায়: constructor নিজের মানগুলো যাচাই করে, তাই ভুল অফার তৈরিই
 *     করা যায় না।
 */
