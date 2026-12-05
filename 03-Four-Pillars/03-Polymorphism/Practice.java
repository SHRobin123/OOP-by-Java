// =============================================================
// Topic 03: Polymorphism (more practice examples)
//
// Files used: Practice.java (this file) + Shape.java, Circle.java,
//             Rectangle.java, Triangle.java, Post.java,
//             PhotoPost.java, VideoPost.java, Discount.java,
//             PercentageDiscount.java, FlatDiscount.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Shapes and area() (runtime polymorphism) ----------
        // One Shape array, three kinds of shapes. s.area() runs each
        // object's OWN area() method.
        System.out.println("=== Example 1: Shapes ===");
        Shape[] shapes = {
            new Circle(7),
            new Rectangle(4, 5),
            new Triangle(6, 3)
        };

        double totalArea = 0;
        Shape largest = shapes[0];
        for (int i = 0; i < shapes.length; i++) {
            shapes[i].describe();                     // describe() calls the right area()
            totalArea = totalArea + shapes[i].area();
            if (shapes[i].area() > largest.area()) {
                largest = shapes[i];
            }
        }
        System.out.println("Total area   : " + String.format("%.2f", totalArea));
        System.out.println("Largest shape: " + largest.getName());
        System.out.println();

        // ---------- Example 2: Overloading (student management) ----------
        // Three printResult() methods: Java picks one by the ARGUMENT TYPES.
        System.out.println("=== Example 2: Overloaded printResult() ===");
        printResult("Sakib", 78);            // int     -> marks version
        printResult("Sakib", 3.67);          // double  -> CGPA version
        printResult("Sakib", 39, 50);        // 3 args  -> marks out of total
        // You already use overloading every day: println(int), println(double),
        // println(String), println(boolean) ... are all different methods!
        System.out.println();

        // ---------- Example 3: A social media feed ----------
        // showFeed() only knows about Post, yet each post renders its own way.
        System.out.println("=== Example 3: Social Media Feed ===");
        Post[] feed = {
            new Post("rafi_bd", 12),
            new PhotoPost("travel_with_mim", 340, "Sunset at Cox's Bazar", 3),
            new VideoPost("techwithsadia", 1200, "Java OOP in 10 minutes", 600),
            new VideoPost("cook_with_amma", 860, "Perfect khichuri", 300)
        };
        showFeed(feed);

        // Total watch time: only VideoPost has getDurationSeconds(),
        // so we check the real type with pattern-matching instanceof.
        int totalSeconds = 0;
        for (int i = 0; i < feed.length; i++) {
            if (feed[i] instanceof VideoPost video) {
                totalSeconds = totalSeconds + video.getDurationSeconds();
            }
        }
        System.out.println("Videos in feed: " + (totalSeconds / 60) + " minutes of watch time");
        System.out.println();

        // ---------- Example 4: Discounts (e-commerce) ----------
        // printBill() takes ANY Discount. New discount types can be added
        // later without changing printBill() at all.
        System.out.println("=== Example 4: Discounts ===");
        double price = 1800.0;
        printBill(price, new Discount());
        printBill(price, new PercentageDiscount(15));
        printBill(price, new FlatDiscount(250));
        printBill(price, new FlatDiscount(2000));    // can't go below 0
        System.out.println();

        // ---------- Example 5: Compile time vs runtime ----------
        // The variable's TYPE is Shape, but the OBJECT is a Circle.
        System.out.println("=== Example 5: Compile Time vs Runtime ===");
        Shape s = new Circle(1);
        identify(s);                         // OVERLOADING: chosen by the compiler -> uses the variable type (Shape)
        System.out.println("area() = " + String.format("%.2f", s.area()));   // OVERRIDING: chosen at runtime -> Circle's area()
        identify(new Circle(1));             // here the expression's type IS Circle
        // s.getRadius();                    // error: cannot find symbol (the compiler only sees a Shape)
        if (s instanceof Circle c) {
            System.out.println("After the check, radius = " + c.getRadius());
        }
    }

    // ---------- Overloaded methods for Example 2 ----------
    public static void printResult(String name, int marks) {
        System.out.println(name + " scored " + marks + " marks");
    }

    public static void printResult(String name, double cgpa) {
        System.out.println(name + " has a CGPA of " + cgpa);
    }

    public static void printResult(String name, int marks, int totalMarks) {
        System.out.println(name + " scored " + marks + " out of " + totalMarks
                + " (" + (marks * 100 / totalMarks) + "%)");
    }

    // ---------- Helper for Example 3 ----------
    public static void showFeed(Post[] feed) {
        for (int i = 0; i < feed.length; i++) {
            feed[i].render();                // runtime polymorphism
        }
    }

    // ---------- Helper for Example 4 ----------
    public static void printBill(double price, Discount discount) {
        System.out.println(discount.getLabel() + " -> pay " + discount.apply(price) + " Tk");
    }

    // ---------- Overloaded methods for Example 5 ----------
    public static void identify(Shape shape) {
        System.out.println("identify(Shape) was chosen");
    }

    public static void identify(Circle circle) {
        System.out.println("identify(Circle) was chosen");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Shapes ===
 *     Circle with area 153.94
 *     Rectangle with area 20.00
 *     Triangle with area 9.00
 *     Total area   : 182.94
 *     Largest shape: Circle
 *
 *     === Example 2: Overloaded printResult() ===
 *     Sakib scored 78 marks
 *     Sakib has a CGPA of 3.67
 *     Sakib scored 39 out of 50 (78%)
 *
 *     === Example 3: Social Media Feed ===
 *     @rafi_bd shared a post (12 likes)
 *     @travel_with_mim posted 3 photo(s): "Sunset at Cox's Bazar" (340 likes)
 *     @techwithsadia uploaded a video: "Java OOP in 10 minutes" [600s] (1200 likes)
 *     @cook_with_amma uploaded a video: "Perfect khichuri" [300s] (860 likes)
 *     Videos in feed: 15 minutes of watch time
 *
 *     === Example 4: Discounts ===
 *     No discount -> pay 1800.0 Tk
 *     15.0% off -> pay 1530.0 Tk
 *     250.0 Tk off -> pay 1550.0 Tk
 *     2000.0 Tk off -> pay 0.0 Tk
 *
 *     === Example 5: Compile Time vs Runtime ===
 *     identify(Shape) was chosen
 *     area() = 3.14
 *     identify(Circle) was chosen
 *     After the check, radius = 1.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Practice.java uses TEN classes (Shape, Circle, Rectangle,
 *     Triangle, Post, PhotoPost, VideoPost, Discount,
 *     PercentageDiscount, FlatDiscount). None has main(), so you run
 *     Practice.java.
 *     বাংলায়: Practice.java দশটা ক্লাস ব্যবহার করে; কোনোটাতে main()
 *     নেই, তাই রান করতে হবে Practice.java।
 *
 *  2. Example 1: describe() lives in Shape, but it calls each object's
 *     own area(). %.2f gives exactly 2 decimals: 153.94, 20.00, 9.00.
 *     Total = 153.938... + 20.0 + 9.0 = 182.938..., shown as 182.94.
 *     বাংলায়: describe() Shape-এ লেখা, কিন্তু প্রতিটি অবজেক্টের নিজের
 *     area() চলে। "%.2f" ঠিক ২ দশমিক দেখায়, তাই মোট 182.94।
 *
 *  3. Example 2 (overloading): 78 is an int -> the marks version;
 *     3.67 is a double -> the CGPA version; three arguments -> the third
 *     version. 39 x 100 / 50 = 78 (int maths). Exam trap: writing
 *     marks / totalMarks * 100 gives 0, because 39 / 50 is 0 in int
 *     division (tested).
 *     বাংলায়: argument-এর type ও সংখ্যা দেখে compiler মেথড বাছে। 39 x 100
 *     / 50 = 78। কিন্তু আগে ভাগ করলে (39 / 50) int ভাগে 0 হয়, তখন ফল 0।
 *
 *  4. Examples 3 and 4: the same call (render(), apply(), getLabel())
 *     gives different output for each object. Watch time: 900 / 60 = 15
 *     (int division). "15.0% off" and "250.0 Tk off" show ".0" because
 *     those fields are doubles. The last bill is 0.0 because a
 *     FlatDiscount never goes below zero.
 *     বাংলায়: একই মেথড কল, অবজেক্ট অনুযায়ী আলাদা আউটপুট। 900 / 60 = 15
 *     (int ভাগ)। field double বলে "15.0", "250.0"; আর দাম 0-এর নিচে যায়
 *     না বলে শেষ বিল 0.0।
 *
 *  5. Example 5, the key exam point: identify(s) prints
 *     "identify(Shape) was chosen" even though s holds a Circle.
 *     OVERLOADING is decided by the compiler from the VARIABLE type
 *     (Shape). But s.area() gives 3.14, Circle's area: OVERRIDING is
 *     decided at runtime from the OBJECT. identify(new Circle(1)) picks
 *     the Circle version, because that expression's type is Circle.
 *     বাংলায়: সবচেয়ে গুরুত্বপূর্ণ: overloading ঠিক হয় compile time-এ,
 *     variable-এর type (Shape) দেখে; overriding ঠিক হয় runtime-এ, আসল
 *     অবজেক্ট (Circle) দেখে। তাই identify(Shape) কিন্তু area() = 3.14।
 *
 *  6. s.getRadius() does not compile:
 *         error: cannot find symbol
 *           symbol:   method getRadius()
 *           location: variable s of type Shape
 *     After  s instanceof Circle c , c.getRadius() works and prints 1.0.
 *     বাংলায়: Shape variable দিয়ে getRadius() ডাকা যায় না (ওপরের error)।
 *     instanceof দিয়ে Circle নিশ্চিত হলে c.getRadius() চলে, ছাপে 1.0।
 */
