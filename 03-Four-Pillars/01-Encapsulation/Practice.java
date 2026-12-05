// =============================================================
// Topic 01: Encapsulation (more practice examples)
//
// Files used: Practice.java (this file) + Student.java,
//             Product.java, UserAccount.java, Course.java,
//             AccessDemo.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Your lab, improved (student management) ----------
        // In your lab, cgpa was private but name was not, so
        // s1.name = "Sifat" worked. Now EVERY field is private,
        // so we use the setter instead.
        System.out.println("=== Example 1: Student Record (your lab, improved) ===");
        Student s1 = new Student("Sifat", "261010159", 3.65);
        s1.info();

        s1.setCgpa(3.80);            // valid: accepted
        s1.setCgpa(5.20);            // invalid: rejected, CGPA stays 3.80
        s1.setName("Sifat Hasan");   // instead of s1.name = "Sifat Hasan";
        s1.info();
        // s1.cgpa = 5.20;           // error: cgpa has private access in Student
        // s1.name = "Sifat";        // error: name has private access in Student

        Student s2 = new Student("Nusrat", "261010160", -1.0);   // bad CGPA in the constructor
        s2.info();                   // CGPA is still the default 0.0
        System.out.println("Read-only ID: " + s2.getId());
        System.out.println();

        // ---------- Example 2: E-commerce product stock ----------
        // There is no setStock(): stock changes only through sell()/restock().
        System.out.println("=== Example 2: Product Stock ===");
        Product phone = new Product("P-501", "Walton Phone", 15999.0, 5);
        phone.sell(3);               // 5 -> 2
        phone.sell(4);               // only 2 left: rejected
        phone.sell(-1);              // nonsense quantity: rejected
        phone.restock(10);           // 2 -> 12
        phone.setPrice(-200);        // rejected
        phone.setPrice(14999.0);     // accepted (a discount)
        System.out.println(phone.getName() + " | Price: " + phone.getPrice()
                + " | Stock: " + phone.getStock() + " | In stock: " + phone.isInStock());
        System.out.println();

        // ---------- Example 3: Social media account ----------
        // username: read-only, password: write-only, followers: read-only.
        System.out.println("=== Example 3: Social Media Account ===");
        UserAccount user = new UserAccount("tasnim_codes", "dhaka2025");
        user.gainFollower();
        user.gainFollower();
        user.gainFollower();
        user.loseFollower();
        System.out.println("@" + user.getUsername() + " has " + user.getFollowers() + " followers");

        System.out.println("Login with 'hello123'  : " + user.login("hello123"));
        System.out.println("Login with 'dhaka2025' : " + user.login("dhaka2025"));
        user.changePassword("dhaka2025", "abc");             // too short
        user.changePassword("dhaka2025", "javaIsFun#25");    // accepted
        System.out.println("Old password works now? " + user.login("dhaka2025"));
        // System.out.println(user.password);   // error: password has private access in UserAccount
        System.out.println();

        // ---------- Example 4: Course seats (student management) ----------
        // enrolledCount is private, so the seat limit can't be broken.
        System.out.println("=== Example 4: Course Enrollment ===");
        Course oop = new Course("CSE-1201", 2);   // only 2 seats
        oop.enroll("Arif");
        oop.enroll("Mitu");
        oop.enroll("Jamal");                      // full: rejected
        oop.drop("Arif");
        oop.enroll("Jamal");                      // now there is a seat
        System.out.println(oop.getCourseCode() + ": " + oop.getEnrolledCount()
                + " enrolled, " + oop.getAvailableSeats() + " seat(s) free");
        System.out.println();

        // ---------- Example 5: Access modifiers in one package ----------
        // All files in this folder share ONE package (the default package),
        // so Practice can see default and protected members too.
        System.out.println("=== Example 5: Access Modifiers ===");
        AccessDemo demo = new AccessDemo();
        System.out.println(demo.publicNote);         // public: always visible
        System.out.println(demo.protectedNote);      // protected: visible (same package)
        System.out.println(demo.defaultNote);        // default: visible (same package)
        System.out.println(demo.getPrivateNote());   // private: only through a public method
        // System.out.println(demo.privateNote);     // error: privateNote has private access in AccessDemo
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Student Record (your lab, improved) ===
 *     Name: Sifat | ID: 261010159 | CGPA: 3.65
 *     Invalid CGPA 5.2 for Sifat. It must be between 0.0 and 4.0.
 *     Name: Sifat Hasan | ID: 261010159 | CGPA: 3.8
 *     Invalid CGPA -1.0 for Nusrat. It must be between 0.0 and 4.0.
 *     Name: Nusrat | ID: 261010160 | CGPA: 0.0
 *     Read-only ID: 261010160
 *
 *     === Example 2: Product Stock ===
 *     Sold 3 x Walton Phone. Stock left: 2
 *     Sale rejected: only 2 Walton Phone left in stock.
 *     Sale rejected: quantity must be at least 1.
 *     Restocked 10 x Walton Phone. Stock now: 12
 *     Price rejected for Walton Phone: price must be more than 0.
 *     Walton Phone | Price: 14999.0 | Stock: 12 | In stock: true
 *
 *     === Example 3: Social Media Account ===
 *     @tasnim_codes has 2 followers
 *     Login with 'hello123'  : false
 *     Login with 'dhaka2025' : true
 *     Password change rejected: use at least 8 characters.
 *     Password changed for @tasnim_codes.
 *     Old password works now? false
 *
 *     === Example 4: Course Enrollment ===
 *     Arif enrolled in CSE-1201.
 *     Mitu enrolled in CSE-1201.
 *     Jamal could not enroll: CSE-1201 is full.
 *     Arif dropped CSE-1201.
 *     Jamal enrolled in CSE-1201.
 *     CSE-1201: 2 enrolled, 0 seat(s) free
 *
 *     === Example 5: Access Modifiers ===
 *     public    -> every class, everywhere
 *     protected -> same package + subclasses
 *     default   -> any class in the same package
 *     private   -> only AccessDemo itself
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Practice.java uses FIVE classes: Student, Product, UserAccount,
 *     Course and AccessDemo. None of them has main(), so you run
 *     Practice.java (or Main.java), never one of those five files.
 *     বাংলায়: Practice.java পাঁচটা ক্লাস ব্যবহার করে। ওগুলোর কোনোটাতেই
 *     main() নেই, তাই রান করতে হবে Practice.java (বা Main.java)।
 *
 *  2. Example 1: s1.setCgpa(5.20) is rejected, so the next info() still
 *     shows 3.8. Notice that 5.20 prints as "5.2" and 3.80 as "3.8": a
 *     double does not keep zeros at the end.
 *     বাংলায়: 5.20 বাতিল হয়েছে, তাই পরের info()-তেও CGPA 3.8 থাকে।
 *     double শেষের শূন্য রাখে না, তাই 5.20 ছাপা হয় 5.2, আর 3.80 হয় 3.8।
 *
 *  3. "Invalid CGPA -1.0 for Nusrat" is printed by the CONSTRUCTOR of s2
 *     (the constructor calls setCgpa), so it comes BEFORE Nusrat's info()
 *     line. The bad value is rejected, so her CGPA stays 0.0, the
 *     default value of a double field.
 *     বাংলায়: এই লাইনটা s2-এর constructor ছাপে (constructor নিজেই
 *     setCgpa() ডাকে), তাই এটা info()-র আগে আসে। ভুল মান বাতিল হয়েছে,
 *     তাই CGPA থেকে যায় double field-এর default মান 0.0।
 *
 *  4. Some calls print NOTHING: the accepted setPrice(14999.0),
 *     gainFollower() and loseFollower(). So 3 gains - 1 loss = 2
 *     followers, but you see only the final line, not each step.
 *     বাংলায়: কিছু মেথড কিছুই ছাপে না, যেমন সফল setPrice(14999.0),
 *     gainFollower() আর loseFollower()। তাই ৩ - ১ = ২ জন follower হলেও
 *     প্রতিটি ধাপ দেখা যায় না, শুধু শেষ লাইনটা দেখা যায়।
 *
 *  5. "true" and "false" come from methods that RETURN a boolean:
 *     login() and isInStock(). Practice prints what they give back.
 *     isInStock() has no field behind it; it just checks stock > 0
 *     (a computed getter, like getAvailableSeats() in Example 4).
 *     বাংলায়: true/false আসে login() আর isInStock() থেকে, এরা boolean
 *     return করে। isInStock()-এর জন্য আলাদা কোনো field নেই; এটা শুধু
 *     stock > 0 কিনা দেখে (computed getter)।
 *
 *  6. Example 5 works only because every file here is in the SAME
 *     (default) package, so Practice can read the protected and default
 *     fields too. The private note is reached only through
 *     getPrivateNote(). Un-comment  demo.privateNote  and you get:
 *         error: privateNote has private access in AccessDemo
 *     বাংলায়: সব ফাইল একই (default) package-এ, তাই protected আর
 *     default field-ও Practice দেখতে পায়। private field শুধু
 *     getPrivateNote() দিয়েই পড়া যায়; সরাসরি পড়লে ওপরের error আসে।
 */
