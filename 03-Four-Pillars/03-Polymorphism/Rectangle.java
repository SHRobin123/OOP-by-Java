// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: Rectangle.java  (used by Practice.java, Example 1)
// =============================================================

public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Rectangle.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Rectangle
 *
 *  That is NOT a bug. Rectangle is a blueprint (a CHILD of Shape) with
 *  no main() method. Practice.java uses it (Example 1), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Rectangle একটা ব্লুপ্রিন্ট (Shape-এর child),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  This class has no println. Shape's describe() calls THIS area() for
 *  new Rectangle(4, 5) and prints:
 *     Rectangle with area 20.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. 4 and 5 are ints, but the parameters are doubles, so the area is
 *     4.0 x 5.0 = 20.0. describe() formats it with %.2f, so it prints
 *     "20.00", not "20.0".
 *     বাংলায়: 4 আর 5 int হলেও parameter double, তাই ক্ষেত্রফল 20.0;
 *     "%.2f" দিয়ে ছাপা হয় বলে দেখায় 20.00।
 *
 *  2. This class only GIVES a number (return width * height); the
 *     printing is done by the parent's describe(). The 20.0 is also
 *     added into Practice's "Total area".
 *     বাংলায়: এই ক্লাস শুধু একটা সংখ্যা ফেরত দেয়; ছাপার কাজ করে parent-এর
 *     describe()। এই 20.0 মোট ক্ষেত্রফলেও যোগ হয়।
 *
 *  3. 20.00 is less than the circle's 153.94, so Rectangle is not the
 *     largest shape.
 *     বাংলায়: 20.00 বৃত্তের 153.94-এর চেয়ে ছোট, তাই Rectangle সবচেয়ে বড়
 *     shape নয়।
 */
