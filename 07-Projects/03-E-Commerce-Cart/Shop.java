// =============================================================
// Project 03 · E-Commerce Cart
// Shop.java: the service class. It owns the product catalogue
// and the order history, and runs the checkout process.
// =============================================================

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Shop {

    // Shop rules: static final constants (one value, shared, never changes)
    public static final double DELIVERY_CHARGE = 60.0;
    public static final double FREE_DELIVERY_FROM = 5000.0;

    // "No discount" is also a strategy! DiscountStrategy has only ONE abstract
    // method, so a lambda can implement it: "given a cart, the discount is 0".
    public static final DiscountStrategy NO_DISCOUNT = cart -> 0.0;

    private final String name;
    private final Map<String, Product> products = new LinkedHashMap<>();   // id -> product
    private final List<Order> orders = new ArrayList<>();                  // order history

    public Shop(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Shop name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    // ---------- catalogue ----------

    // Add a product to the catalogue; ids must be unique
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product is required.");
        }
        if (products.containsKey(product.getId())) {
            throw new IllegalArgumentException("A product with id " + product.getId() + " already exists.");
        }
        products.put(product.getId(), product);
    }

    // Find by id. The user may type " p101 ", so we trim and upper-case first.
    public Product findProduct(String productId) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        String key = productId.trim().toUpperCase();
        Product product = products.get(key);
        if (product == null) {
            throw new IllegalArgumentException("No product with id " + key + ".");
        }
        return product;
    }

    // A copy of the catalogue, in the order products were added
    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    // Stream + lambda: keep only the products of one category
    // (.toList() returns a read-only list)
    public List<Product> getProductsByCategory(Category category) {
        return products.values().stream()
                .filter(p -> p.getCategory() == category)
                .toList();
    }

    // Case-insensitive search: "RICE", "rice" and "Rice" all find "Miniket Rice 5kg"
    public List<Product> searchByName(String keyword) {
        String wanted = (keyword == null) ? "" : keyword.trim().toLowerCase();
        return products.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(wanted))
                .toList();
    }

    // Comparator: cheapest product first
    public List<Product> getProductsSortedByPrice() {
        return products.values().stream()
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .toList();
    }

    // ---------- checkout ----------

    // Delivery is free for big orders, otherwise a fixed charge
    public double calculateDeliveryCharge(double amountAfterDiscount) {
        return (amountAfterDiscount >= FREE_DELIVERY_FROM) ? 0 : DELIVERY_CHARGE;
    }

    // The whole checkout process. Notice the ORDER of the steps:
    // nothing is changed (stock, cart, order list) until the payment succeeds.
    public Order checkout(Cart cart, DiscountStrategy offer, PaymentMethod payment)
            throws OutOfStockException, PaymentFailedException {
        if (cart == null || offer == null || payment == null) {
            throw new IllegalArgumentException("Cart, offer and payment method are required.");
        }
        if (cart.isEmpty()) {
            throw new IllegalStateException("Cannot check out an empty cart.");
        }

        // Step 1: check the stock AGAIN. Another customer may have bought
        // the last units after this item went into the cart.
        for (CartItem item : cart.getItems()) {
            Product product = item.getProduct();
            if (item.getQuantity() > product.getStock()) {
                throw new OutOfStockException(product.getName(), item.getQuantity(), product.getStock());
            }
        }

        // Step 2: the money. The strategy decides the discount; we only make sure
        // it is between 0 and the subtotal (a buggy strategy can't make the total negative).
        double subtotal = cart.getSubtotal();
        double discount = offer.calculateDiscount(cart);
        discount = Math.max(0, Math.min(discount, subtotal));
        double delivery = calculateDeliveryCharge(subtotal - discount);
        double total = subtotal - discount + delivery;

        // Step 3: take the payment. Polymorphism: card, bKash or COD runs its own pay().
        // If it throws PaymentFailedException we leave here and NOTHING has changed.
        String paymentMessage = payment.pay(total);

        // Step 4: payment succeeded, so now take the units out of the warehouse
        for (CartItem item : cart.getItems()) {
            item.getProduct().reduceStock(item.getQuantity());
        }

        // Step 5: record the order, then empty the cart
        Order order = new Order(cart, discount, offer.getDescription(), delivery, payment, paymentMessage);
        orders.add(order);
        cart.clear();
        return order;
    }

    // Overloaded version: same name, fewer parameters, for "no offer"
    public Order checkout(Cart cart, PaymentMethod payment)
            throws OutOfStockException, PaymentFailedException {
        return checkout(cart, NO_DISCOUNT, payment);
    }

    // ---------- reports ----------

    // Read-only copy of the order history
    public List<Order> getOrders() {
        return List.copyOf(orders);
    }

    // Stream: add up the totals of all orders
    public double getTotalSales() {
        return orders.stream()
                .mapToDouble(Order::getTotal)
                .sum();
    }

    // Stream: money that is still to be collected at the door (COD orders)
    public double getCashToCollect() {
        return orders.stream()
                .filter(order -> !order.isPrepaid())
                .mapToDouble(Order::getTotal)
                .sum();
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Shop.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Shop
 *
 *  That is NOT a bug. Shop is a service class with no main(). Main.java
 *  and Practice.java both create a Shop("Java Bazaar"), so run one of
 *  them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Shop একটা সার্ভিস ক্লাস, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Shop prints NOTHING itself. It returns products, orders and totals,
 *  and Main prints them:
 *
 *  getName() returns "Java Bazaar":
 *     Welcome to Java Bazaar!
 *  searchByName("OIL") returns one product (section 2):
 *       P302  Mustard Oil 1L            Grocery      Tk     290.00  stock: 40
 *  findProduct("P999") throws (section 4):
 *     [ERROR] No product with id P999.
 *  calculateDeliveryCharge(4356.0) returns 60.0 (section 8 receipt):
 *       Delivery :  Tk      60.00
 *  getTotalSales() and getCashToCollect() (section 12):
 *     Total sales     : Tk 27,866.00
 *     Cash to collect : Tk 9,000.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. checkout() works in a fixed order: check stock, work out the
 *     money, take the payment, THEN reduce stock, save the order and
 *     clear the cart. So a failed payment changes nothing, and Sadia's
 *     checkout already stops at step 1 (no watches left).
 *     বাংলায়: checkout()-এর ধাপ: স্টক যাচাই, হিসাব, পেমেন্ট, তারপর স্টক
 *     কমানো, অর্ডার রাখা, কার্ট খালি করা। তাই ব্যর্থ পেমেন্টে কিছুই বদলায় না।
 *
 *  2. Delivery is free from 5,000 AFTER the discount: Rahim 4,840 - 484
 *     = 4,356 pays 60; Nusrat 14,450 and Karim 9,000 get it free.
 *     বাংলায়: ডিসকাউন্টের পরে 5,000 বা তার বেশি হলে ডেলিভারি ফ্রি,
 *     কম হলে 60 টাকা।
 *
 *  3. The two-parameter checkout(cart, payment) is an overloaded
 *     version that uses NO_DISCOUNT, so ORD-1003 says "Discount :  none".
 *     বাংলায়: দুই প্যারামিটারের checkout() overloaded ভার্সন, যা
 *     NO_DISCOUNT ব্যবহার করে; তাই ORD-1003-এ কোনো ডিসকাউন্ট নেই।
 *
 *  4. Total sales 4,416 + 14,450 + 9,000 = 27,866. Cash to collect
 *     counts only orders that are not prepaid: the 9,000 COD order.
 *     বাংলায়: মোট বিক্রি 27,866; শুধু COD অর্ডারের 9,000 টাকা এখনো
 *     তোলা বাকি।
 */
