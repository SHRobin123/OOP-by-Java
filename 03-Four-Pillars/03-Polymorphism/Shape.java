// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: Shape.java  (used by Practice.java, Examples 1 and 5)
//
// The parent of Circle, Rectangle and Triangle.
// A plain "shape" has no real area, so area() returns 0.0 here.
// (In 04-Abstraction you'll see a cleaner way: an abstract method.)
// =============================================================

public class Shape {

    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public double area() {
        return 0.0;
    }

    public void describe() {
        // area() here runs the CHILD's version for a Circle, Rectangle, ...
        System.out.println(name + " with area " + String.format("%.2f", area()));
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Shape.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Shape
 *
 *  That is NOT a bug. Shape is a blueprint (the PARENT of Circle,
 *  Rectangle and Triangle) with no main() method. Practice.java uses it
 *  (Examples 1 and 5), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Shape একটা ব্লুপ্রিন্ট (Circle, Rectangle,
 *  Triangle-এর parent), এতে main() নেই। Practice.java এটা ব্যবহার করে,
 *  তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Practice.java  runs)
 * =====================================================================
 *
 *  describe() is called on each shape in Example 1. It is written HERE,
 *  but the area() inside it runs the CHILD's version:
 *     Circle with area 153.94
 *     Rectangle with area 20.00
 *     Triangle with area 9.00
 *
 *  getName() returns "Circle" for the largest shape, and Practice
 *  prints:
 *     Largest shape: Circle
 *
 *  Shape's own area() (which returns 0.0) never runs: every object is a
 *  Circle, a Rectangle or a Triangle, and each overrides area().
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. describe() is written ONCE, in the parent, but it prints a
 *     different area for each shape. Inside describe(), area() means
 *     "the area() of THIS object", and the object is a Circle, a
 *     Rectangle or a Triangle (dynamic method dispatch).
 *     বাংলায়: describe() parent-এ একবারই লেখা, কিন্তু প্রতিটি shape-এর
 *     জন্য আলাদা area ছাপে। কারণ ভেতরের area() আসল অবজেক্টের (child-এর)
 *     version চালায়।
 *
 *  2. String.format("%.2f", ...) always shows exactly 2 decimals and
 *     rounds: 153.938... becomes 153.94, and 20.0 becomes 20.00.
 *     বাংলায়: "%.2f" সবসময় দশমিকের পরে ঠিক ২ অঙ্ক দেখায় এবং round করে:
 *     153.938... হয় 153.94, আর 20.0 হয় 20.00।
 *
 *  3. The names "Circle", "Rectangle", "Triangle" are stored here, but
 *     they are sent by each child's constructor with super("Circle")
 *     and so on.
 *     বাংলায়: নামগুলো এই ক্লাসের field-এ থাকে, কিন্তু প্রতিটি child
 *     constructor super("Circle")-এর মতো করে নামটা পাঠায়।
 *
 *  4. If a child forgets to override area() (or misspells it without
 *     @Override), there is no error: Shape's 0.0 is used silently. With
 *     Circle's method renamed to Area(), Example 1 prints
 *     "Circle with area 0.00" and the largest shape becomes Rectangle
 *     (tested).
 *     বাংলায়: child যদি area() override করতে ভুলে যায়, কোনো error আসে
 *     না; চুপচাপ Shape-এর 0.0 ব্যবহার হয়, আর আউটপুট ভুল হয়।
 */
