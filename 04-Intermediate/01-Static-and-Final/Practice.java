// =============================================================
// Topic 04-01: Static and Final (more practice examples)
// Uses: Student.java, GradeUtils.java, ShopSettings.java,
//       Post.java, Payment.java, CardPayment.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Student management ----------
        // A static counter gives every student a unique, final ID.
        Student s1 = new Student("Sabbir Hossain Robin", "CSE");
        Student s2 = new Student("Arif Hossain", "EEE");
        Student s3 = new Student("Mitu Akter", "CSE");

        System.out.println("=== Example 1: Student Registration ===");
        System.out.println("University: " + Student.UNIVERSITY_NAME);   // constant via class name
        s1.printInfo();
        s2.printInfo();
        s3.printInfo();
        System.out.println("Total students: " + Student.getTotalStudents());

        s2.setName("Arif Hossain Khan");   // the name can change...
        // ...but there is no setStudentId(): the ID is final.
        System.out.println("After correction: " + s2.getStudentId() + " is " + s2.getName());
        System.out.println();

        // ---------- Example 2: A utility class ----------
        // GradeUtils has only static methods: call them on the class name.
        // "new GradeUtils()" would not compile: its constructor is private.
        System.out.println("=== Example 2: Grade Calculator (utility class) ===");
        double[] marksList = {85.0, 72.5, 38.0};
        for (int i = 0; i < marksList.length; i++) {
            double marks = marksList[i];
            System.out.println("Marks " + marks
                    + " -> Grade " + GradeUtils.toLetterGrade(marks)
                    + ", GPA " + GradeUtils.toGradePoint(marks)
                    + ", Passed: " + GradeUtils.isPass(marks));
        }
        System.out.println("Pass mark is " + GradeUtils.PASS_MARK);
        System.out.println();

        // ---------- Example 3: E-commerce settings from a static block ----------
        // Watch WHEN the static block's messages appear: right at the
        // first use of ShopSettings, after this heading.
        System.out.println("=== Example 3: Checkout (static block) ===");
        double subtotal1 = 1200.0;
        double vat1 = ShopSettings.calculateVat(subtotal1);              // static block runs here
        double delivery1 = ShopSettings.getDeliveryCharge(0, subtotal1);
        System.out.println("Order 1 -> Subtotal: " + subtotal1 + ", VAT: " + vat1
                + ", Delivery: " + delivery1 + ", Total: " + (subtotal1 + vat1 + delivery1));

        double subtotal2 = 3500.0;
        double vat2 = ShopSettings.calculateVat(subtotal2);              // static block does NOT run again
        double delivery2 = ShopSettings.getDeliveryCharge(2, subtotal2);
        System.out.println("Order 2 -> Subtotal: " + subtotal2 + ", VAT: " + vat2
                + ", Delivery: " + delivery2 + ", Total: " + (subtotal2 + vat2 + delivery2));
        System.out.println();

        // ---------- Example 4: Social media and a final reference ----------
        // "final" on an object variable locks the VARIABLE, not the object.
        System.out.println("=== Example 4: Social Media Posts ===");
        final Post pinnedPost = new Post("Admin", "Welcome to CampusConnect!");
        Post post2 = new Post("Rafi", "Finished my Java lab!");

        pinnedPost.like();             // allowed: we change the OBJECT's likes
        pinnedPost.like();
        pinnedPost.like();
        post2.like();
        post2.like();
        // pinnedPost = post2;         // NOT allowed: cannot assign a value to final variable pinnedPost

        pinnedPost.printPost();
        post2.printPost();
        System.out.println("Total posts on the platform: " + Post.getTotalPosts());
        System.out.println();

        // ---------- Example 5: A final method in a payment system ----------
        // CardPayment overrides getMethodName(), but it inherits the
        // final calculateServiceFee() unchanged.
        System.out.println("=== Example 5: Payments (final method) ===");
        Payment[] payments = {
            new Payment(1000.0),
            new CardPayment(2500.0, "4321")
        };
        for (int i = 0; i < payments.length; i++) {
            payments[i].printReceipt();   // polymorphism + the same fee rule for all
        }
        System.out.println("Fee rate for every payment: " + Payment.FEE_RATE);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Student Registration ===
 *     University: Dhaka Science University
 *     STU-1 | Sabbir Hossain Robin | CSE
 *     STU-2 | Arif Hossain | EEE
 *     STU-3 | Mitu Akter | CSE
 *     Total students: 3
 *     After correction: STU-2 is Arif Hossain Khan
 *
 *     === Example 2: Grade Calculator (utility class) ===
 *     Marks 85.0 -> Grade A+, GPA 4.0, Passed: true
 *     Marks 72.5 -> Grade A, GPA 3.75, Passed: true
 *     Marks 38.0 -> Grade F, GPA 0.0, Passed: false
 *     Pass mark is 40.0
 *
 *     === Example 3: Checkout (static block) ===
 *     [static block] Loading shop settings...
 *     [static block] 3 delivery zones ready.
 *     Order 1 -> Subtotal: 1200.0, VAT: 180.0, Delivery: 60.0, Total: 1440.0
 *     Order 2 -> Subtotal: 3500.0, VAT: 525.0, Delivery: 0.0, Total: 4025.0
 *
 *     === Example 4: Social Media Posts ===
 *     Admin: "Welcome to CampusConnect!" (3 likes)
 *     Rafi: "Finished my Java lab!" (2 likes)
 *     Total posts on the platform: 2
 *
 *     === Example 5: Payments (final method) ===
 *     Cash | Amount: 1000.0 | Fee: 20.0
 *     Card ending 4321 | Amount: 2500.0 | Fee: 50.0
 *     Fee rate for every payment: 0.02
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Practice.java uses SIX classes from this folder (Student,
 *     GradeUtils, ShopSettings, Post, Payment, CardPayment).
 *     "java Practice.java" compiles them all for you. None of them can
 *     be run alone: they have no main().
 *     বাংলায়: Practice.java এই ফোল্ডারের ছয়টা ক্লাস ব্যবহার করে, আর
 *     "java Practice.java" সবগুলো নিজেই কম্পাইল করে নেয়। ওই ক্লাসগুলোর
 *     কোনোটাই একা রান করা যায় না, কারণ সেগুলোতে main() নেই।
 *
 *  2. Example 3: the two "[static block]" lines appear right AFTER the
 *     Example 3 heading, because ShopSettings is first used there. They
 *     appear only ONCE, although the class is used four times.
 *     Totals: 1200.0 + 180.0 + 60.0 = 1440.0, and
 *     3500.0 + 525.0 + 0.0 = 4025.0 (free delivery from 3000).
 *     বাংলায়: Example 3-এ "[static block]" লাইন দুটো শিরোনামের ঠিক পরে
 *     আসে, কারণ ShopSettings প্রথম ব্যবহার হয়েছে সেখানেই; আর আসে মাত্র
 *     একবার। 3000 বা তার বেশি অর্ডারে ডেলিভারি ফ্রি, তাই Order 2-এ 0.0।
 *
 *  3. Example 1: STU-1, STU-2, STU-3 come from one shared (static)
 *     counter. After setName(), the name changed but the final ID did
 *     not.
 *     বাংলায়: Example 1-এর ID-গুলো একটাই shared (static) কাউন্টার থেকে
 *     এসেছে। setName()-এর পরে নাম বদলেছে, কিন্তু final ID বদলায়নি।
 *
 *  4. Example 2: 72.5 gets "A" and 3.75 because ">= 70" is the first
 *     true test. GPA 4.0 prints as "4.0" (a double), and 38.0 fails
 *     because it is below the pass mark 40.0.
 *     বাংলায়: Example 2-এ 72.5 পেয়েছে "A", কারণ প্রথম সত্য শর্ত ">= 70"।
 *     GPA double, তাই 4 না দেখিয়ে 4.0 দেখায়। 38.0 পাস মার্ক 40-এর কম।
 *
 *  5. Example 4: pinnedPost is a final variable, but its likes still
 *     went from 0 to 3. final locks the VARIABLE, not the object.
 *     "Total posts on the platform: 2" comes from a static counter.
 *     বাংলায়: Example 4-এ pinnedPost final, তবুও লাইক 3 হয়েছে। final
 *     ভেরিয়েবলকে আটকায়, অবজেক্টকে নয়। মোট পোস্ট 2 এসেছে static
 *     কাউন্টার থেকে।
 *
 *  6. Example 5: the same printReceipt() prints "Cash" and then
 *     "Card ending 4321" (overriding), but the fee is always 2%
 *     (20.0 and 50.0) because calculateServiceFee() is final.
 *     বাংলায়: Example 5-এ একই printReceipt() প্রথমে "Cash" আর পরে
 *     "Card ending 4321" ছাপে (override)। কিন্তু ফি সবসময় 2%, কারণ
 *     calculateServiceFee() final।
 */
