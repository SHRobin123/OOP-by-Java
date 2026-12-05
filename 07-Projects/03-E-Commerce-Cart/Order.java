// =============================================================
// Project 03 · E-Commerce Cart
// Order.java: a placed order (a frozen copy of the cart + the
// money details + how it was paid)
// =============================================================

import java.util.ArrayList;
import java.util.List;

public class Order {

    // static: ONE counter shared by all Order objects, so every order gets
    // the next number: ORD-1001, ORD-1002, ...
    private static int nextOrderNumber = 1001;

    // final: once an order is placed, none of these values may change
    private final String orderId;
    private final String customerName;
    private final List<CartItem> items;         // a COPY of the cart lines
    private final double subtotal;
    private final double discount;
    private final String discountDescription;
    private final double deliveryCharge;
    private final String paymentName;
    private final String paymentMessage;        // the confirmation line from pay()
    private final boolean prepaid;

    // Created by Shop.checkout() only AFTER the payment has succeeded
    public Order(Cart cart, double discount, String discountDescription,
                 double deliveryCharge, PaymentMethod payment, String paymentMessage) {
        this.orderId = "ORD-" + nextOrderNumber;
        nextOrderNumber++;
        this.customerName = cart.getCustomerName();
        this.items = copyItems(cart.getItems());   // later cart changes cannot touch this order
        this.subtotal = cart.getSubtotal();
        this.discount = discount;
        this.discountDescription = discountDescription;
        this.deliveryCharge = deliveryCharge;
        this.paymentName = payment.getName();      // polymorphism: each method names itself
        this.paymentMessage = paymentMessage;
        this.prepaid = payment.isPrepaid();
    }

    // ---------- getters ----------

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    // Copies again, so nobody can change the quantities of a placed order
    public List<CartItem> getItems() {
        return copyItems(items);
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getDeliveryCharge() {
        return deliveryCharge;
    }

    // Calculated from the stored values: subtotal - discount + delivery
    public double getTotal() {
        return subtotal - discount + deliveryCharge;
    }

    public String getPaymentName() {
        return paymentName;
    }

    public boolean isPrepaid() {
        return prepaid;
    }

    // Card and bKash orders are already paid; COD is paid at the door
    public String getStatus() {
        return prepaid ? "PAID" : "PAY ON DELIVERY";
    }

    // Total number of units in the order
    public int getItemCount() {
        int count = 0;
        for (CartItem item : items) {
            count = count + item.getQuantity();
        }
        return count;
    }

    // Print a full receipt
    public void printReceipt() {
        System.out.println("------------------------------------------------------------------");
        System.out.println("Order " + orderId + "   Customer: " + customerName);
        for (CartItem item : items) {
            System.out.println("  " + item);
        }
        System.out.printf("  Subtotal :  Tk %,10.2f%n", subtotal);
        if (discount > 0) {
            System.out.printf("  Discount : -Tk %,10.2f  (%s)%n", discount, discountDescription);
        } else {
            System.out.println("  Discount :  none");
        }
        if (deliveryCharge > 0) {
            System.out.printf("  Delivery :  Tk %,10.2f%n", deliveryCharge);
        } else {
            System.out.println("  Delivery :  free");
        }
        System.out.printf("  TOTAL    :  Tk %,10.2f%n", getTotal());
        System.out.println("  Payment  :  " + paymentName + "  [" + getStatus() + "]");
        System.out.println("  Note     :  " + paymentMessage);
        System.out.println("------------------------------------------------------------------");
    }

    // One line for order lists, e.g.
    // ORD-1001  Rahim Uddin             5 items  Tk   4,416.00  PAID
    @Override
    public String toString() {
        return String.format("%s  %-22s %2d items  Tk %,10.2f  %s",
                orderId, customerName, getItemCount(), getTotal(), getStatus());
    }

    // Helper: make brand-new CartItem objects with the same product and quantity
    private static List<CartItem> copyItems(List<CartItem> source) {
        List<CartItem> copy = new ArrayList<>();
        for (CartItem item : source) {
            copy.add(new CartItem(item.getProduct(), item.getQuantity()));
        }
        return copy;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Order.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Order
 *
 *  That is NOT a bug. Order is a blueprint with no main(). Shop creates
 *  orders; Main.java and Practice.java (checkout and option 9) print
 *  them. Run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Order একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  order.printReceipt()  (section 8, ORD-1001) prints:
 *     ------------------------------------------------------------------
 *     Order ORD-1001   Customer: Rahim Uddin
 *       P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
 *       P301  Miniket Rice 5kg            2 x Tk    420.00 = Tk     840.00
 *       P401  Java OOP Made Easy          2 x Tk    750.00 = Tk   1,500.00
 *       Subtotal :  Tk   4,840.00
 *       Discount : -Tk     484.00  (Eid Sale: 10% off, max Tk 500.00)
 *       Delivery :  Tk      60.00
 *       TOTAL    :  Tk   4,416.00
 *       Payment  :  bKash 017*****678  [PAID]
 *       Note     :  Tk 4,416.00 paid from bKash 017*****678. Wallet balance left: Tk 1,584.00.
 *     ------------------------------------------------------------------
 *  order.printReceipt()  (section 9, ORD-1002) prints:
 *     ------------------------------------------------------------------
 *     Order ORD-1002   Customer: Sabbir Hossain Robin
 *       P202  Jamdani Saree               2 x Tk  6,500.00 = Tk  13,000.00
 *       P201  Cotton Panjabi              1 x Tk  1,650.00 = Tk   1,650.00
 *       Subtotal :  Tk  14,650.00
 *       Discount : -Tk     200.00  (Tk 200.00 off on orders of Tk 2,000.00 or more)
 *       Delivery :  free
 *       TOTAL    :  Tk  14,450.00
 *       Payment  :  Card **** **** **** 1111  [PAID]
 *       Note     :  Tk 14,450.00 charged to Sabbir Hossain Robin's card **** **** **** 1111.
 *     ------------------------------------------------------------------
 *  order.printReceipt()  (section 10, ORD-1003) prints:
 *     ------------------------------------------------------------------
 *     Order ORD-1003   Customer: Karim Traders
 *       P103  Smart Watch                 2 x Tk  4,500.00 = Tk   9,000.00
 *       Subtotal :  Tk   9,000.00
 *       Discount :  none
 *       Delivery :  free
 *       TOTAL    :  Tk   9,000.00
 *       Payment  :  Cash on Delivery  [PAY ON DELIVERY]
 *       Note     :  Please pay Tk 9,000.00 in cash at: House 12, Road 5, Dhanmondi, Dhaka.
 *     ------------------------------------------------------------------
 *  toString() gives one line per order (section 12):
 *     ORD-1001  Rahim Uddin             5 items  Tk   4,416.00  PAID
 *     ORD-1002  Sabbir Hossain Robin    3 items  Tk  14,450.00  PAID
 *     ORD-1003  Karim Traders           2 items  Tk   9,000.00  PAY ON DELIVERY
 *
 *  In  java Practice.java,  checkout and option 9 call the same methods.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. TOTAL = subtotal - discount + delivery. ORD-1001: 4,840 - 484 + 60
 *     = 4,416 (delivery is charged because 4,356 is under 5,000).
 *     ORD-1002: 14,650 - 200 = 14,450, so delivery is "free".
 *     বাংলায়: মোট = subtotal - ডিসকাউন্ট + ডেলিভারি। 5,000-এর কম হলে
 *     60 টাকা ডেলিভারি, বেশি হলে "free"।
 *
 *  2. The minus in "-Tk     484.00" is plain text in the printf format
 *     ("-Tk %,10.2f"); the discount value itself is positive. With no
 *     discount, the else branch prints "Discount :  none" (ORD-1003).
 *     বাংলায়: "-Tk"-এর মাইনাস চিহ্ন printf-এর লেখার অংশ; ডিসকাউন্টের মান
 *     নিজে ধনাত্মক। ডিসকাউন্ট না থাকলে "none" ছাপা হয়।
 *
 *  3. nextOrderNumber is static, so orders get ORD-1001, 1002, 1003.
 *     Sadia's checkout failed before an Order was created, so it used no
 *     number.
 *     বাংলায়: static কাউন্টার থেকে অর্ডার নম্বর আসে; সাদিয়ার চেকআউট
 *     ব্যর্থ হয়েছে, তাই কোনো নম্বর খরচ হয়নি।
 *
 *  4. An Order keeps its OWN copy of the cart lines. After checkout the
 *     cart is cleared, yet the order list still says "5 items".
 *     বাংলায়: Order কার্টের লাইনগুলোর নিজস্ব কপি রাখে, তাই কার্ট খালি
 *     হলেও অর্ডারে আইটেমগুলো থেকে যায়।
 */
