// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: Circle.java  (used by Practice.java, Examples 1 and 5)
// =============================================================

public class Circle extends Shape {

    private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;     // Math.PI = 3.14159...
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Circle.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Circle
 *
 *  That is NOT a bug. Circle is a blueprint (a CHILD of Shape) with no
 *  main() method. Practice.java uses it (Examples 1 and 5), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Circle একটা ব্লুপ্রিন্ট (Shape-এর child),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Practice.java  runs)
 * =====================================================================
 *
 *  Example 1, Shape's describe() calls THIS area() for new Circle(7):
 *     Circle with area 153.94
 *  It is the biggest area, so Practice also prints:
 *     Largest shape: Circle
 *
 *  Example 5, s.area() for new Circle(1) returns 3.14159..., and
 *  Practice prints:
 *     area() = 3.14
 *  c.getRadius() returns 1.0, and Practice prints:
 *     After the check, radius = 1.0
 *
 *  (The "identify(...) was chosen" lines are printed by Practice's own
 *  identify() methods, not by this class.)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Area = Math.PI x 7 x 7 = 153.93804002589985. describe() formats
 *     it with %.2f, so you see 153.94. Without formatting, all those
 *     digits would be printed.
 *     বাংলায়: ক্ষেত্রফল = PI x 7 x 7 = 153.938...; "%.2f" দিয়ে ছাপা হয়
 *     বলে 153.94 দেখায়।
 *
 *  2. radius is a double, so new Circle(1) stores 1.0, and getRadius()
 *     prints "1.0", not "1".
 *     বাংলায়: radius double, তাই Circle(1) দিলে মান হয় 1.0।
 *
 *  3. @Override catches typos. Rename area() to Area() and the compiler
 *     says:
 *         error: method does not override or implement a method from a supertype
 *     Without @Override, the typo would silently give area 0.00.
 *     বাংলায়: @Override থাকলে বানান ভুল সাথে সাথে ধরা পড়ে; না থাকলে
 *     চুপচাপ ভুল আউটপুট (0.00) আসত।
 *
 *  4. getRadius() is Circle-only. Through a Shape variable,
 *     s.getRadius()  gives:
 *         error: cannot find symbol
 *     Practice checks  s instanceof Circle c  first, then calls
 *     c.getRadius().
 *     বাংলায়: getRadius() শুধু Circle-এর; Shape variable দিয়ে ডাকলে error।
 *     তাই আগে instanceof দিয়ে Circle কিনা দেখা হয়।
 */
