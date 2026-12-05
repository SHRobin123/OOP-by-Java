// =============================================================
// Project 03 · E-Commerce Cart
// PercentageDiscount.java: "X% off, but at most Tk Y" (e.g. an Eid sale)
// =============================================================

public class PercentageDiscount implements DiscountStrategy {

    private final String offerName;     // e.g. "Eid Sale"
    private final double percent;       // e.g. 10 means 10%
    private final double maxDiscount;   // a cap, so a Tk 1,00,000 order doesn't get Tk 10,000 off

    public PercentageDiscount(String offerName, double percent, double maxDiscount) {
        if (offerName == null || offerName.isBlank()) {
            throw new IllegalArgumentException("Offer name cannot be empty.");
        }
        if (percent <= 0 || percent > 90) {
            throw new IllegalArgumentException("Percent must be between 0 and 90.");
        }
        if (maxDiscount <= 0) {
            throw new IllegalArgumentException("Maximum discount must be greater than 0.");
        }
        this.offerName = offerName.trim();
        this.percent = percent;
        this.maxDiscount = maxDiscount;
    }

    @Override
    public double calculateDiscount(Cart cart) {
        double discount = cart.getSubtotal() * percent / 100;
        return Math.min(discount, maxDiscount);   // never more than the cap
    }

    @Override
    public String getDescription() {
        return String.format("%s: %.0f%% off, max Tk %,.2f", offerName, percent, maxDiscount);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PercentageDiscount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PercentageDiscount
 *
 *  That is NOT a bug. PercentageDiscount is a blueprint with no main().
 *  Main.java (sections 6 and 8) and Practice.java (offer 2) use it, so
 *  run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PercentageDiscount একটা ব্লুপ্রিন্ট, এতে
 *  main() নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  PercentageDiscount prints NOTHING itself. It returns the discount
 *  and a description:
 *
 *  getDescription() and calculateDiscount(rahimCart), section 6:
 *     Eid Sale: 10% off, max Tk 500.00               -> discount Tk   484.00
 *  The same Eid offer on Rahim's receipt (section 8):
 *       Discount : -Tk     484.00  (Eid Sale: 10% off, max Tk 500.00)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. 4,840 x 10 / 100 = 484, which is under the 500 cap, so the
 *     discount is 484. A 14,650 cart would give 1,465, cut down to 500
 *     by Math.min().
 *     বাংলায়: 4,840-এর 10% = 484, যা সীমার (500) কম, তাই 484। বড় কার্টে
 *     Math.min() ছাড়কে 500-এ আটকে রাখে।
 *
 *  2. getDescription() uses "%.0f%%": "%.0f" prints 10.0 with no
 *     decimals ("10"), and "%%" prints one % sign.
 *     বাংলায়: "%.0f" দশমিক ছাড়া 10 দেখায়, আর "%%" দিয়ে একটা % চিহ্ন
 *     ছাপা হয়।
 */
