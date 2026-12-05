// =============================================================
// Topic 02: Inheritance (more practice examples)
//
// Files used: Practice.java (this file) + Person.java,
//             Student.java, GraduateStudent.java, Product.java,
//             Electronics.java, Clothing.java, User.java,
//             VerifiedUser.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Multilevel inheritance (student management) ----------
        // Person -> Student -> GraduateStudent
        // Creating ONE GraduateStudent runs THREE constructors, top to bottom.
        System.out.println("=== Example 1: Multilevel Inheritance ===");
        GraduateStudent grad = new GraduateStudent("Tanvir Ahmed", 25, "M-2401", "CSE",
                "Bangla speech recognition", "Dr. Farzana Rahman");
        System.out.println();
        grad.introduce();    // each level adds its own lines via super.introduce()
        System.out.println();

        // ---------- Example 2: Hierarchical inheritance (e-commerce) ----------
        // Product -> Electronics and Product -> Clothing
        System.out.println("=== Example 2: Hierarchical Inheritance ===");
        Electronics laptop = new Electronics("Laptop", 85000, 24);
        Clothing panjabi = new Clothing("Panjabi", 2500, "L");

        laptop.applyDiscount(10);      // inherited from Product
        panjabi.applyDiscount(20);     // inherited from Product

        // println(object) calls the object's toString() automatically
        System.out.println(laptop);    // Electronics' toString(), which uses super.toString()
        System.out.println(panjabi);   // Clothing's toString()
        System.out.println("Warranty only exists on electronics: " + laptop.getWarrantyMonths() + " months");
        System.out.println();

        // ---------- Example 3: protected and super.method() (social media) ----------
        System.out.println("=== Example 3: Social Media Users ===");
        User normal = new User("rafi_bd", 320);
        VerifiedUser creator = new VerifiedUser("techwithsadia", 12000, "Tech Creator");

        normal.post("Exam week, wish me luck!");
        creator.post("New video: Java OOP in 10 minutes");   // overridden: adds [verified]

        normal.showProfile();
        creator.showProfile();
        creator.runGiveaway();         // uses the protected field 'followers' directly
        creator.showProfile();
        System.out.println();

        // ---------- Example 4: Every class extends Object ----------
        // getClass().getSuperclass() asks Java: "who is your parent?"
        System.out.println("=== Example 4: The Chain Up to Object ===");
        System.out.println(grad.getClass().getSimpleName());
        System.out.println("  extends " + grad.getClass().getSuperclass().getSimpleName());
        System.out.println("    extends " + grad.getClass().getSuperclass().getSuperclass().getSimpleName());
        System.out.println("      extends " + grad.getClass().getSuperclass().getSuperclass().getSuperclass().getSimpleName());

        // Product has no "extends" at all, but Java adds "extends Object" for us
        Product pen = new Product("Pen", 20);
        System.out.println("Parent of Product: " + pen.getClass().getSuperclass().getSimpleName());
        // So every object has toString(), equals() and more, inherited from Object:
        System.out.println("laptop.equals(laptop)  : " + laptop.equals(laptop));
        System.out.println("laptop.equals(panjabi) : " + laptop.equals(panjabi));
        System.out.println();

        // ---------- Example 5: IS-A in action ----------
        // printIdCard() asks for a Person. A Student IS-A Person and a
        // GraduateStudent IS-A Person, so all three can be passed in.
        System.out.println("=== Example 5: One Method for Every Kind of Person ===");
        Person guest = new Person("Mr. Kamal", 45);
        Student fresher = new Student("Mim", 19, "261010300", "EEE");
        System.out.println();
        printIdCard(guest);
        printIdCard(fresher);
        printIdCard(grad);
    }

    // Works for Person AND every class that extends Person
    public static void printIdCard(Person p) {
        System.out.println("[ID CARD] " + p.getName() + ", age " + p.getAge());
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Multilevel Inheritance ===
 *       1) Person constructor: Tanvir Ahmed
 *       2) Student constructor: M-2401
 *       3) GraduateStudent constructor: Bangla speech recognition
 *
 *     Hi, I'm Tanvir Ahmed, 25 years old.
 *     I study CSE (ID M-2401).
 *     My thesis is on Bangla speech recognition, supervised by Dr. Farzana Rahman.
 *     (Tanvir Ahmed is a graduate student.)
 *
 *     === Example 2: Hierarchical Inheritance ===
 *     Laptop: 10.0% off, new price 76500.0
 *     Panjabi: 20.0% off, new price 2000.0
 *     Laptop | 76500.0 Tk | warranty 24 months
 *     Panjabi | 2000.0 Tk | size L
 *     Warranty only exists on electronics: 24 months
 *
 *     === Example 3: Social Media Users ===
 *     @rafi_bd: Exam week, wish me luck!
 *     @techwithsadia: [verified] New video: Java OOP in 10 minutes
 *     @rafi_bd | followers: 320
 *     @techwithsadia | followers: 12000
 *       Verified Tech Creator
 *     Giveaway done! @techwithsadia gained 1200 followers.
 *     @techwithsadia | followers: 13200
 *       Verified Tech Creator
 *
 *     === Example 4: The Chain Up to Object ===
 *     GraduateStudent
 *       extends Student
 *         extends Person
 *           extends Object
 *     Parent of Product: Object
 *     laptop.equals(laptop)  : true
 *     laptop.equals(panjabi) : false
 *
 *     === Example 5: One Method for Every Kind of Person ===
 *       1) Person constructor: Mr. Kamal
 *       1) Person constructor: Mim
 *       2) Student constructor: 261010300
 *
 *     [ID CARD] Mr. Kamal, age 45
 *     [ID CARD] Mim, age 19
 *     [ID CARD] Tanvir Ahmed, age 25
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Practice.java uses EIGHT classes (Person, Student,
 *     GraduateStudent, Product, Electronics, Clothing, User,
 *     VerifiedUser). None of them has main(), so you run Practice.java.
 *     বাংলায়: Practice.java আটটা ক্লাস ব্যবহার করে; ওগুলোর কোনোটাতে
 *     main() নেই, তাই রান করতে হবে Practice.java।
 *
 *  2. Example 1: ONE "new GraduateStudent(...)" prints THREE constructor
 *     lines, numbered 1), 2), 3): Person first, GraduateStudent last.
 *     introduce() prints 4 lines in the same top-down order, because
 *     each level calls super.introduce() before its own line.
 *     বাংলায়: একটা GraduateStudent বানালে তিনটা constructor চলে, ওপর
 *     থেকে নিচে (1, 2, 3)। introduce()-ও একই ক্রমে ৪টা লাইন ছাপে, কারণ
 *     প্রত্যেক ধাপ আগে super.introduce() ডাকে।
 *
 *  3. Example 2: "10.0%" and "20.0%" have ".0" because applyDiscount()
 *     takes a double. println(laptop) calls toString() automatically;
 *     each child adds its own part ("warranty ...", "size ...") to
 *     Product's "name | price Tk".
 *     বাংলায়: percent double, তাই 10.0%, 20.0%। println(laptop) নিজেই
 *     toString() ডাকে; প্রত্যেক child Product-এর লেখার সাথে নিজের অংশ
 *     যোগ করে।
 *
 *  4. Example 3: only the creator's lines have "[verified]" and the
 *     extra "  Verified Tech Creator" line: those come from the
 *     overriding methods in VerifiedUser. Giveaway: 12000 x 10 / 100 =
 *     1200 new followers, so 12000 becomes 13200.
 *     বাংলায়: শুধু creator-এর লাইনে "[verified]" আর বাড়তি লাইন আছে,
 *     কারণ VerifiedUser মেথডগুলো override করেছে। 12000-এর 10% = 1200,
 *     তাই মোট 13200।
 *
 *  5. Example 4: getSimpleName() prints a class name without anything
 *     else. Every chain ends at Object, even for Product, which has no
 *     "extends". equals() comes from Object: true for the same object,
 *     false for two different objects.
 *     বাংলায়: প্রতিটি চেইন শেষ হয় Object-এ; extends না লিখলেও Product-এর
 *     parent হলো Object। Object-এর equals(): একই অবজেক্ট হলে true, আলাদা
 *     হলে false।
 *
 *  6. Example 5: new Person prints only the "1)" line; new Student
 *     prints "1)" and "2)". printIdCard(grad) prints no constructor
 *     lines, because grad was created back in Example 1. The blank line
 *     after the constructor lines comes from System.out.println().
 *     বাংলায়: Person বানালে শুধু "1)", Student বানালে "1)" আর "2)"।
 *     grad আগেই (Example 1-এ) তৈরি, তাই তার জন্য নতুন কোনো constructor
 *     লাইন নেই। মাঝের ফাঁকা লাইনটা System.out.println() থেকে।
 */
