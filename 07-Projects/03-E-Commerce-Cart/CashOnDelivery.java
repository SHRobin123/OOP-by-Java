// =============================================================
// Project 03 · E-Commerce Cart
// CashOnDelivery.java: the customer pays the delivery person in cash
// =============================================================

public class CashOnDelivery extends PaymentMethod {

    // static final: one fixed rule shared by every CashOnDelivery object
    public static final double MAX_ORDER_AMOUNT = 10000.0;

    private final String deliveryAddress;

    public CashOnDelivery(String deliveryAddress) {
        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException("Delivery address cannot be empty.");
        }
        this.deliveryAddress = deliveryAddress.trim();
    }

    @Override
    public String getName() {
        return "Cash on Delivery";
    }

    // Cash is collected later, at the door
    @Override
    public boolean isPrepaid() {
        return false;
    }

    // Big cash orders are risky (fake orders, carrying cash), so we refuse them
    @Override
    public String pay(double amount) throws PaymentFailedException {
        checkAmount(amount);
        if (amount > MAX_ORDER_AMOUNT) {
            throw new PaymentFailedException(String.format(
                    "Only orders up to Tk %,.2f can be paid in cash. Please pay by card or bKash.",
                    MAX_ORDER_AMOUNT));
        }
        return String.format("Please pay Tk %,.2f in cash at: %s.", amount, deliveryAddress);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CashOnDelivery.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CashOnDelivery
 *
 *  That is NOT a bug. CashOnDelivery is a blueprint with no main().
 *  Main.java (sections 7, 9, 10) and Practice.java (payment method 3)
 *  use it, so run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CashOnDelivery একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  CashOnDelivery prints NOTHING itself. Its answers appear in Main's
 *  lines:
 *
 *  getName() and isPrepaid() (false), section 7:
 *     Cash on Delivery          (pay at the door)
 *  pay(14450.0) throws (over the 10,000 limit), section 9:
 *     [ERROR] Cash on Delivery: Only orders up to Tk 10,000.00 can be paid in cash. Please pay by card or bKash.
 *  pay(9000.0) works; its name, status and note on the receipt (sec. 10):
 *       Payment  :  Cash on Delivery  [PAY ON DELIVERY]
 *       Note     :  Please pay Tk 9,000.00 in cash at: House 12, Road 5, Dhanmondi, Dhaka.
 *  Section 12 counts only this order as cash still to collect:
 *     Cash to collect : Tk 9,000.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. isPrepaid() overrides the parent's true with false. That one
 *     answer gives "(pay at the door)", the status "PAY ON DELIVERY",
 *     and the 9,000 in "Cash to collect".
 *     বাংলায়: isPrepaid() false ফেরত দেয়; সেজন্যই "pay at the door",
 *     "PAY ON DELIVERY" আর "Cash to collect"-এ 9,000 দেখায়।
 *
 *  2. 14,450 is more than MAX_ORDER_AMOUNT (10,000), so pay() throws and
 *     nothing changes ("Saree stock is still 3"). Karim's 9,000 is under
 *     the limit, so it works.
 *     বাংলায়: 14,450 সীমার (10,000) বেশি, তাই বাতিল; করিমের 9,000 সীমার
 *     মধ্যে, তাই সফল।
 */
