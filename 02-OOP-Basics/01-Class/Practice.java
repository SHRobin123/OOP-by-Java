// =============================================================
// Topic 01: Class (more practice examples)
//
// Classes used here, each in its own file in this folder:
//   Student.java, MobileWallet.java, CartItem.java, Post.java, Car.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Student management: many students, one class ----------
        // Without a class we would need name1, id1, cgpa1, name2, id2, cgpa2 ...
        // With the Student class, each student is ONE value of type Student,
        // so a whole batch fits in one array and one loop handles them all.
        Student[] batch = {
            new Student("Sabbir Hossain Robin", "261010159", "CSE", 3.85),
            new Student("Rafi Ahmed", "261010126", "CSE", 3.40),
            new Student("Tasnim Akter", "261010171", "CSE", 3.92)
        };

        System.out.println("=== Example 1: Many Students, One Class ===");
        double totalCgpa = 0;
        for (int i = 0; i < batch.length; i++) {
            System.out.println((i + 1) + ". " + batch[i].name + " (" + batch[i].id + ") CGPA " + batch[i].cgpa);
            totalCgpa = totalCgpa + batch[i].cgpa;
        }
        System.out.println("Average CGPA: " + (totalCgpa / batch.length));
        System.out.println();

        // ---------- Example 2: Banking: a mobile wallet ----------
        // The class bundles the DATA (owner, phone, balance) with the
        // ACTIONS that change it (cashIn, payBill).
        MobileWallet wallet = new MobileWallet("Sadia Islam", "01712-345678", 500.0);

        System.out.println("=== Example 2: Mobile Wallet ===");
        wallet.showBalance();
        wallet.cashIn(1000.0);
        wallet.payBill("electricity", 1200.0);
        wallet.payBill("internet", 800.0);     // only 300.0 left: refused
        wallet.showBalance();
        System.out.println();

        // ---------- Example 3: E-commerce: shopping cart lines ----------
        // Every CartItem knows how to calculate its own subtotal.
        CartItem shirt = new CartItem("Cotton T-Shirt", 450.0, 2);
        CartItem mouse = new CartItem("Wireless Mouse", 650.0, 1);

        System.out.println("=== Example 3: Shopping Cart ===");
        shirt.showLine();
        mouse.showLine();
        double cartTotal = shirt.getSubtotal() + mouse.getSubtotal();
        System.out.println("Cart total: " + cartTotal + " Tk");
        System.out.println();

        // ---------- Example 4: Social media: posts and likes ----------
        // Two posts made from the same class keep separate like counts.
        Post post1 = new Post("rafi_dev", "Finished my first Java class!");
        Post post2 = new Post("tasnim.codes", "OOP finally makes sense.");

        post1.like();
        post1.like();
        post1.like();
        post2.like();

        System.out.println("=== Example 4: Social Media Posts ===");
        post1.show();
        post2.show();
        System.out.println();

        // ---------- Example 5: Your class code, with professional names ----------
        // The same idea as BasicClass.java in class: three cars from
        // one Car class, then one car's model is changed.
        Car toyota = new Car("Toyota", "Corolla", "black");
        Car ferrari = new Car("Ferrari", "F8", "red");
        Car bmw = new Car("BMW", "X7", "white");

        System.out.println("=== Example 5: Cars From One Blueprint ===");
        System.out.println(toyota.color);
        System.out.println(ferrari.model);
        System.out.println(bmw.brand);
        toyota.drive();
        toyota.model = "Supra";               // change ONE car only
        toyota.drive();
        ferrari.drive();
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Many Students, One Class ===
 *     1. Sabbir Hossain Robin (261010159) CGPA 3.85
 *     2. Rafi Ahmed (261010126) CGPA 3.4
 *     3. Tasnim Akter (261010171) CGPA 3.92
 *     Average CGPA: 3.723333333333333
 *
 *     === Example 2: Mobile Wallet ===
 *     Sadia Islam (01712-345678) balance: 500.0 Tk
 *     Sadia Islam cashed in 1000.0 Tk
 *     Sadia Islam paid the electricity bill: 1200.0 Tk
 *     Sadia Islam cannot pay the internet bill: not enough balance
 *     Sadia Islam (01712-345678) balance: 300.0 Tk
 *
 *     === Example 3: Shopping Cart ===
 *     Cotton T-Shirt x2 @ 450.0 = 900.0 Tk
 *     Wireless Mouse x1 @ 650.0 = 650.0 Tk
 *     Cart total: 1550.0 Tk
 *
 *     === Example 4: Social Media Posts ===
 *     rafi_dev: "Finished my first Java class!"
 *        Likes: 3
 *     tasnim.codes: "OOP finally makes sense."
 *        Likes: 1
 *
 *     === Example 5: Cars From One Blueprint ===
 *     black
 *     F8
 *     BMW
 *     The black Toyota Corolla is moving.
 *     The black Toyota Supra is moving.
 *     The red Ferrari F8 is moving.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Practice.java uses FIVE classes (Student, MobileWallet, CartItem,
 *     Post, Car). "java Practice.java" compiles all of them for you,
 *     because they are in the same folder. None of those five files can
 *     be run alone: they have no main().
 *     বাংলায়: Practice.java পাঁচটা ক্লাস ব্যবহার করে। একই ফোল্ডারে
 *     থাকায় "java Practice.java" সবগুলো নিজেই কম্পাইল করে নেয়। ওই
 *     পাঁচটা ফাইলের কোনোটাই একা রান করা যায় না, কারণ সেগুলোতে main() নেই।
 *
 *  2. Average CGPA: (3.85 + 3.4 + 3.92) / 3 = 11.17 / 3 = 3.7233...
 *     A double prints ALL its digits, so you see 3.723333333333333.
 *     To show 2 decimals, use:
 *         System.out.printf("Average CGPA: %.2f%n", totalCgpa / batch.length);
 *     which prints "Average CGPA: 3.72".
 *     বাংলায়: double সব অঙ্ক দেখায়, তাই এত লম্বা সংখ্যা আসে। দুই
 *     দশমিক পর্যন্ত দেখাতে printf("%.2f") ব্যবহার করো, তখন 3.72 ছাপা হবে।
 *
 *  3. Example 1 stores OBJECTS in an array: Student[] batch. batch[i] is
 *     one student, and batch[i].name is that student's name. One loop
 *     handles every student.
 *     বাংলায়: Example 1-এ অবজেক্টগুলো একটা array-তে রাখা হয়েছে।
 *     batch[i] মানে একজন স্টুডেন্ট, আর batch[i].name তার নাম। একটা
 *     লুপেই সবার কাজ হয়ে যায়।
 *
 *  4. Example 2: the internet bill is refused because only 300.0 Tk is
 *     left (500 + 1000 - 1200 = 300), and 800 is more than that.
 *     বাংলায়: Example 2-এ ইন্টারনেট বিল দেওয়া যায়নি, কারণ ব্যালান্স
 *     ছিল মাত্র 300 টাকা, আর বিল 800 টাকা।
 *
 *  5. Example 5: toyota.model = "Supra" changes only the toyota object.
 *     Three cars came from ONE Car class, but each car has its own
 *     brand, model and color.
 *     বাংলায়: Example 5-এ শুধু toyota-র model বদলেছে। তিনটা গাড়ি একই
 *     Car ক্লাস থেকে তৈরি, কিন্তু প্রত্যেকের brand, model, color আলাদা।
 */
