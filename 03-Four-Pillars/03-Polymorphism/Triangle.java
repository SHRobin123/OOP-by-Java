// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: Triangle.java  (used by Practice.java, Example 1)
// =============================================================

public class Triangle extends Shape {

    private double base;
    private double height;

    public Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Triangle.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Triangle
 *
 *  That is NOT a bug. Triangle is a blueprint (a CHILD of Shape) with no
 *  main() method. Practice.java uses it (Example 1), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Triangle একটা ব্লুপ্রিন্ট (Shape-এর child),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  This class has no println. Shape's describe() calls THIS area() for
 *  new Triangle(6, 3) and prints:
 *     Triangle with area 9.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Area = 0.5 x 6.0 x 3.0 = 9.0, printed as "9.00" because describe()
 *     uses %.2f.
 *     বাংলায়: ক্ষেত্রফল = 0.5 x 6.0 x 3.0 = 9.0; "%.2f"-এর কারণে 9.00।
 *
 *  2. Exam trap: do NOT write  1 / 2 * base * height. 1 / 2 is int
 *     division and gives 0, so the area would be 0.0 (tested). Use 0.5
 *     or 1.0 / 2.
 *     বাংলায়: পরীক্ষার ফাঁদ: 1 / 2 লিখলে int ভাগে ফল 0, তখন ক্ষেত্রফল
 *     0.0 হয়ে যায়। তাই 0.5 বা 1.0 / 2 লেখো।
 *
 *  3. Total area in Practice = 153.938... + 20.0 + 9.0 = 182.938...,
 *     printed as "182.94".
 *     বাংলায়: মোট ক্ষেত্রফল 182.938..., ছাপা হয় 182.94।
 */
