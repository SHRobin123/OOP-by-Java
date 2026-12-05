// =============================================================
// Topic 01: Class
// File: Car.java  (model class used by Practice.java)
//
// The Car class from your class (Car.java + BasicClass.java),
// rewritten with professional camelCase names:
//   Brand -> brand, Model -> model, Color -> color, Drive() -> drive()
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class Car {

    // Fields: what every car HAS
    String brand;
    String model;
    String color;

    // Constructor: sets up a new car
    Car(String carBrand, String carModel, String carColor) {
        brand = carBrand;
        model = carModel;
        color = carColor;
    }

    // Method: what every car can DO
    void drive() {
        System.out.println("The " + color + " " + brand + " " + model + " is moving.");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Car.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Car
 *
 *  That is NOT a bug. Car is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Car একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 5 of  java Practice.java)
 * =====================================================================
 *
 *  toyota.drive()                       prints:
 *     The black Toyota Corolla is moving.
 *  toyota.drive()  (after model = "Supra") prints:
 *     The black Toyota Supra is moving.
 *  ferrari.drive()                      prints:
 *     The red Ferrari F8 is moving.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The lines "black", "F8" and "BMW" in Example 5 do NOT come from
 *     this class. Practice prints those fields directly
 *     (toyota.color, ferrari.model, bmw.brand).
 *     বাংলায়: Example 5-এর "black", "F8", "BMW" লাইনগুলো এই ক্লাসের
 *     কোনো মেথড ছাপে না; Practice সরাসরি ফিল্ডগুলো ছাপে।
 *
 *  2. drive() uses the fields of the car it is CALLED ON. After
 *     toyota.model = "Supra", only toyota says "Supra"; ferrari is
 *     still an F8.
 *     বাংলায়: drive() যে গাড়িতে কল করা হয় সেই গাড়ির ফিল্ড ব্যবহার করে।
 *     toyota-র model বদলালে শুধু toyota বদলায়, ferrari আগের মতোই থাকে।
 *
 *  3. Naming rule: class names start with a CAPITAL letter (Car); field
 *     and method names start small (brand, drive). That is why your
 *     class code's Brand and Drive() became brand and drive() here.
 *     বাংলায়: নিয়ম: ক্লাসের নাম বড় হাতের অক্ষরে শুরু (Car), ফিল্ড আর
 *     মেথডের নাম ছোট হাতের অক্ষরে (brand, drive)।
 */
