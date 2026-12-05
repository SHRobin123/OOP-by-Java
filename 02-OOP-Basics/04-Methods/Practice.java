// =============================================================
// Topic 04: Methods (more practice examples)
//
// Files used: Practice.java (this file) + GameCharacter.java,
//             StudentResult.java, ShoppingCart.java, SocialPost.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    // A STATIC method (used in Example 5).
    // It belongs to the class Practice, not to any object, and it
    // works ONLY with the value you pass in. Bangladesh's standard VAT is 15%.
    static double addVat(double amount) {
        return amount + amount * 15 / 100;
    }

    public static void main(String[] args) {

        // ---------- Example 1: A game character (VirtualPet style) ----------
        // Methods change the character's fields; isTired() and buyPotion()
        // return answers that other code can use.
        GameCharacter hero = new GameCharacter();
        hero.name = "Mithila";
        hero.health = 60;
        hero.energy = 80;
        hero.coins = 10;

        System.out.println("=== Example 1: Game Character ===");
        hero.checkStatus();
        hero.work(3);                         // uses 45 energy, earns 60 coins
        hero.buyPotion();                     // costs 50 coins, gives 30 health
        hero.work(3);                         // refused: only 35 energy left
        hero.rest();
        hero.checkStatus();

        boolean bought = hero.buyPotion();    // only 20 coins left: returns false
        if (!bought) {
            System.out.println("Tip: work a bit more to earn coins.");
        }
        System.out.println();

        // ---------- Example 2: Student management ----------
        // Returning methods of four types: int, double, String, boolean.
        // getGrade() calls getAverage(), which calls getTotal(): a chain.
        StudentResult nafisa = new StudentResult();
        nafisa.name = "Nafisa Akter";
        nafisa.studentId = "261010171";
        nafisa.programmingMarks = 85;
        nafisa.mathMarks = 78;
        nafisa.englishMarks = 92;

        StudentResult tanvir = new StudentResult();
        tanvir.name = "Tanvir Hasan";
        tanvir.studentId = "261010172";
        tanvir.programmingMarks = 35;
        tanvir.mathMarks = 42;
        tanvir.englishMarks = 40;

        System.out.println("=== Example 2: Student Results ===");
        nafisa.printReport();
        System.out.println("---");
        tanvir.printReport();

        // A returned value can be used anywhere a value of that type fits
        if (nafisa.getAverage() > tanvir.getAverage()) {
            System.out.println(nafisa.name + " has the higher average.");
        }
        System.out.println();

        // ---------- Example 3: E-commerce cart (method overloading) ----------
        // Java chooses the addItem version by looking at the arguments.
        ShoppingCart cart = new ShoppingCart();
        cart.customerName = "Arif Hossain";

        System.out.println("=== Example 3: Shopping Cart ===");
        cart.addItem("USB Cable", 250.0);           // 2 arguments -> VERSION 1
        cart.addItem("Notebook", 120.0, 3);         // 3 arguments -> VERSION 2
        cart.addItem("Pen", 20.0, 0);               // validation: refused
        cart.checkout();                            // under 1000 Tk: delivery 60

        System.out.println("...adding one more item...");
        cart.addItem("Power Bank", 1200.0);
        cart.checkout();                            // now free delivery
        System.out.println();

        // ---------- Example 4: Social media post ----------
        // The same methods called on two different posts.
        SocialPost post1 = new SocialPost();
        post1.author = "Sadia";
        post1.text = "Passed my first OOP class test!";

        SocialPost post2 = new SocialPost();
        post2.author = "Imran";
        post2.text = "Monday again...";

        System.out.println("=== Example 4: Social Posts ===");
        for (int i = 1; i <= 4; i++) {
            post1.like();                            // 4 likes on post1
        }
        post1.share();
        post1.share();
        post1.share();                               // 3 shares on post1

        post2.like();
        post2.unlike();
        post2.unlike();                              // validation: nothing to remove

        post1.display();
        post2.display();
        System.out.println();

        // ---------- Example 5: Static method vs instance method ----------
        // Instance method: needs an OBJECT, because it uses that object's fields.
        // Static method  : needs NO object; it only uses its parameters.
        System.out.println("=== Example 5: Static vs Instance ===");
        double subtotal = cart.getTotal();           // instance: "cart, what is YOUR total?"
        double withVat = addVat(subtotal);           // static: just a calculation
        System.out.println("Cart subtotal       : " + subtotal + " Tk");
        System.out.println("Subtotal + 15% VAT  : " + withVat + " Tk");
        System.out.println("500 Tk + 15% VAT    : " + Practice.addVat(500) + " Tk");   // ClassName.method() also works

        // You have used static methods before: Math.max() is called on the CLASS Math, not on an object
        System.out.println("Bigger of the two   : " + Math.max(subtotal, 1000.0));
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Game Character ===
 *     Mithila -> health: 60, energy: 80, coins: 10 (ready)
 *     Mithila worked 3 hours and earned 60 coins.
 *     Mithila drank a potion. Health is now 90.
 *     Mithila can't work 3 hours: needs 45 energy, has only 35.
 *     Mithila rested. Energy is now 85.
 *     Mithila -> health: 90, energy: 85, coins: 20 (ready)
 *     Mithila needs 50 coins for a potion, but has only 20.
 *     Tip: work a bit more to earn coins.
 *
 *     === Example 2: Student Results ===
 *     Student : Nafisa Akter (261010171)
 *     Total   : 255 / 300
 *     Average : 85.0
 *     Grade   : A+
 *     Result  : PASSED
 *     ---
 *     Student : Tanvir Hasan (261010172)
 *     Total   : 117 / 300
 *     Average : 39.0
 *     Grade   : F
 *     Result  : FAILED
 *     Nafisa Akter has the higher average.
 *
 *     === Example 3: Shopping Cart ===
 *     Added 1 x USB Cable (250.0 Tk each)
 *     Added 3 x Notebook (120.0 Tk each)
 *     Can't add 0 x Pen: quantity must be at least 1.
 *     Customer : Arif Hossain
 *     Items    : 4
 *     Subtotal : 610.0 Tk
 *     Delivery : 60.0 Tk
 *     To pay   : 670.0 Tk
 *     ...adding one more item...
 *     Added 1 x Power Bank (1200.0 Tk each)
 *     Customer : Arif Hossain
 *     Items    : 5
 *     Subtotal : 1810.0 Tk
 *     Delivery : 0.0 Tk
 *     To pay   : 1810.0 Tk
 *
 *     === Example 4: Social Posts ===
 *     (Imran's post has no likes to remove)
 *     Sadia posted: Passed my first OOP class test!
 *        4 likes, 3 shares, engagement 10 -> VIRAL!
 *     Imran posted: Monday again...
 *        0 likes, 0 shares, engagement 0
 *
 *     === Example 5: Static vs Instance ===
 *     Cart subtotal       : 1810.0 Tk
 *     Subtotal + 15% VAT  : 2081.5 Tk
 *     500 Tk + 15% VAT    : 575.0 Tk
 *     Bigger of the two   : 1810.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1, follow the numbers: work(3) uses 3 x 15 = 45 energy
 *     (80 -> 35) and earns 60 coins (10 -> 70). The potion costs 50
 *     coins (70 -> 20) and gives 30 health (60 -> 90). The second
 *     work(3) needs 45 energy but only 35 is left: refused. rest():
 *     35 + 50 = 85. The last buyPotion() returns false (20 coins), so
 *     !bought is true and Practice prints the "Tip:" line.
 *     বাংলায়: হিসাবটা মিলিয়ে দেখো: energy 80 থেকে 35, coins 10 থেকে
 *     70, potion কিনে 20, health 90। দ্বিতীয়বার কাজ করতে 45 energy
 *     লাগে কিন্তু আছে 35, তাই হয় না। শেষ buyPotion() false ফেরত দেয়,
 *     তাই "Tip:" লাইন ছাপা হয়।
 *
 *  2. Example 2: Nafisa 85 + 78 + 92 = 255, 255 / 3.0 = 85.0 -> A+.
 *     Tanvir 35 + 42 + 40 = 117, 117 / 3.0 = 39.0, which is below 40,
 *     so he gets F and FAILED. The last line comes from Practice
 *     comparing the two returned averages (85.0 > 39.0).
 *     বাংলায়: Nafisa-র গড় 85.0, তাই A+; Tanvir-এর গড় 39.0, 40-এর নিচে,
 *     তাই F আর FAILED। শেষ লাইনটা Practice ছাপে, দুজনের গড় তুলনা করে।
 *
 *  3. Example 3 (overloading): addItem("USB Cable", 250.0) has 2
 *     arguments, so VERSION 1 runs, and it calls VERSION 2 with
 *     quantity 1. That is why it says "Added 1 x USB Cable". Subtotal
 *     250 + 3 x 120 = 610.0 is under 1000, so delivery is 60.0. After
 *     the Power Bank, 1810.0 gets free delivery: 0.0.
 *     বাংলায়: ২টা argument দিলে VERSION 1 চলে, যেটা quantity 1 দিয়ে
 *     VERSION 2 কল করে; তাই "Added 1 x" লেখা আসে। প্রথমে 610.0
 *     (1000-এর কম, ডেলিভারি 60.0), পরে 1810.0 (ডেলিভারি ফ্রি)।
 *
 *  4. Example 4: the line "(Imran's post has no likes to remove)"
 *     comes BEFORE both posts are displayed, because unlike() runs and
 *     prints before display() is called. Sadia's engagement is
 *     4 + 3 x 2 = 10, and the test is >= 10, so it is VIRAL.
 *     বাংলায়: Imran-এর লাইনটা আগে আসে, কারণ display()-এর আগেই unlike()
 *     কল হয়েছে আর তখনই ছাপা হয়েছে। Sadia-র engagement 4 + 3 x 2 = 10,
 *     শর্ত >= 10, তাই VIRAL।
 *
 *  5. Example 5: addVat() is STATIC, so main() calls it with no
 *     object: 1810.0 + 1810.0 * 15 / 100 = 2081.5. addVat(500) passes
 *     an int, but the parameter is a double, so you get 575.0. The
 *     Math.max line has no "Tk" because the code doesn't add it.
 *     বাংলায়: addVat() static, তাই অবজেক্ট ছাড়াই কল করা যায়।
 *     500 পাঠালেও parameter double, তাই ফল 575.0। Math.max-এর লাইনে
 *     "Tk" নেই, কারণ কোডে সেটা যোগ করা হয়নি।
 *
 *  6. Common mistake: if you remove "static" from addVat(), main()
 *     (which is static) can no longer call it without an object:
 *         Practice.java:120: error: non-static method addVat(double) cannot be referenced from a static context
 *     বাংলায়: addVat() থেকে static মুছে দিলে static main() আর অবজেক্ট
 *     ছাড়া এটা কল করতে পারে না, তখন ওপরের error আসে।
 */
