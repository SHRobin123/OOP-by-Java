// =============================================================
// Topic 06-01: Singleton Pattern (more practice examples)
//
// Classes used (each in its own file in this folder):
//   OrderIdGenerator.java   -> Example 1 (eager)
//   DatabaseConnection.java -> Example 2 (lazy)
//   ThemeSettings.java      -> Example 3 (lazy)
//   VisitorCounter.java     -> Example 4 (lazy + thread-safe)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    // "throws InterruptedException" is needed only because Example 4
    // waits for threads with join()
    public static void main(String[] args) throws InterruptedException {

        // ---------- Example 1: E-commerce order numbers (eager) ----------
        // The website and the mobile app both create orders.
        // They share ONE generator, so an order number is never repeated.
        System.out.println("=== Example 1: Order ID Generator ===");
        OrderIdGenerator website = OrderIdGenerator.getInstance();
        OrderIdGenerator mobileApp = OrderIdGenerator.getInstance();

        System.out.println("Website order    : " + website.nextId());     // ORD-1001
        System.out.println("Mobile app order : " + mobileApp.nextId());   // ORD-1002, not 1001!
        System.out.println("Website order    : " + website.nextId());     // ORD-1003
        System.out.println("Same generator?  : " + (website == mobileApp));
        System.out.println();

        // ---------- Example 2: Student management database (lazy) ----------
        // Three different features run queries. Only the FIRST getInstance()
        // call opens the connection; the others reuse it.
        System.out.println("=== Example 2: Database Connection ===");
        System.out.println("(App started. No connection yet: lazy means 'wait until needed'.)");

        DatabaseConnection.getInstance().runQuery("SELECT * FROM students WHERE dept = 'CSE'");
        DatabaseConnection.getInstance().runQuery("UPDATE results SET cgpa = 3.90 WHERE id = 261010159");
        DatabaseConnection.getInstance().runQuery("SELECT COUNT(*) FROM courses");
        System.out.println("Total queries on one connection: " + DatabaseConnection.getInstance().getQueryCount());
        System.out.println();

        // ---------- Example 3: Social media app theme ----------
        // The user turns on dark mode in the Settings screen.
        // The Feed and Profile screens read the SAME settings object.
        System.out.println("=== Example 3: Theme Settings ===");
        showScreen("Feed");                       // still light mode

        ThemeSettings settings = ThemeSettings.getInstance();   // Settings screen
        settings.setDarkMode(true);
        settings.setFontSize(16);
        System.out.println("(User switched on dark mode and font size 16 in Settings)");

        showScreen("Feed");                       // now dark mode
        showScreen("Profile");                    // dark mode here too
        System.out.println();

        // ---------- Example 4: Thread-safe singleton ----------
        // A thread is a separate path of execution: all three threads below
        // run at the SAME time. Each one records 1000 visits.
        // Because getInstance() and recordVisit() are synchronized,
        // there is exactly one counter and no visit is lost.
        System.out.println("=== Example 4: Thread-Safe Visitor Counter ===");
        Runnable visitorTask = () -> {
            for (int i = 0; i < 1000; i++) {
                VisitorCounter.getInstance().recordVisit();
            }
        };

        Thread t1 = new Thread(visitorTask);
        Thread t2 = new Thread(visitorTask);
        Thread t3 = new Thread(visitorTask);
        t1.start();
        t2.start();
        t3.start();

        t1.join();   // wait until each thread has finished
        t2.join();
        t3.join();

        System.out.println("Total visits: " + VisitorCounter.getInstance().getVisits());   // 3000
    }

    // A tiny "screen" that reads the shared theme settings.
    // Notice: it receives NO settings parameter. It asks the singleton.
    private static void showScreen(String screenName) {
        ThemeSettings theme = ThemeSettings.getInstance();
        String mode = theme.isDarkMode() ? "DARK" : "LIGHT";
        System.out.println(screenName + " screen -> " + mode + " mode, font " + theme.getFontSize() + "px");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Order ID Generator ===
 *     Website order    : ORD-1001
 *     Mobile app order : ORD-1002
 *     Website order    : ORD-1003
 *     Same generator?  : true
 *
 *     === Example 2: Database Connection ===
 *     (App started. No connection yet: lazy means 'wait until needed'.)
 *     [DatabaseConnection] Connecting to university_db... (slow, done once)
 *     Query #1 on university_db: SELECT * FROM students WHERE dept = 'CSE'
 *     Query #2 on university_db: UPDATE results SET cgpa = 3.90 WHERE id = 261010159
 *     Query #3 on university_db: SELECT COUNT(*) FROM courses
 *     Total queries on one connection: 3
 *
 *     === Example 3: Theme Settings ===
 *     Feed screen -> LIGHT mode, font 14px
 *     (User switched on dark mode and font size 16 in Settings)
 *     Feed screen -> DARK mode, font 16px
 *     Profile screen -> DARK mode, font 16px
 *
 *     === Example 4: Thread-Safe Visitor Counter ===
 *     [VisitorCounter] Created (only once, even with 3 threads)
 *     Total visits: 3000
 *
 *  The output is the same on every run, even the part with threads
 *  (see note 5).
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: the mobile app gets ORD-1002, not ORD-1001. website and
 *     mobileApp are two variables for ONE generator object, so they
 *     share one nextNumber. "Same generator?  : true" confirms it.
 *     বাংলায়: website আর mobileApp দুটো ভেরিয়েবল, কিন্তু generator
 *     অবজেক্ট একটাই, তাই nextNumber-ও একটা। এজন্য মোবাইল অ্যাপ পেয়েছে
 *     ORD-1002, আর true প্রমাণ করে দুটো একই অবজেক্ট।
 *
 *  2. Example 2 shows LAZY creation through the ORDER of the lines. The
 *     "(App started. No connection yet...)" line comes FIRST, and
 *     "[DatabaseConnection] Connecting..." comes only when the first
 *     query asks for the connection. getInstance() is called 4 times,
 *     but "Connecting" prints once, and all 3 queries are counted on the
 *     same object (Query #1, #2, #3, total 3).
 *     বাংলায়: লাইনের ক্রম দেখো: আগে "No connection yet", তারপর
 *     "Connecting..."। প্রথম query আসার আগে কানেকশন তৈরিই হয়নি; এটাই
 *     lazy। getInstance() ৪ বার কল হলেও কানেকশন হয়েছে একবার।
 *
 *  3. Example 3: the first Feed line says LIGHT and 14px. Those are the
 *     starting values: a boolean field starts as false, and fontSize is
 *     set to 14 in the class. After the Settings screen changes the ONE
 *     shared object, both Feed and Profile show DARK and 16px.
 *     showScreen() gets no parameter: it just asks
 *     ThemeSettings.getInstance().
 *     বাংলায়: প্রথমে LIGHT আর 14px, কারণ boolean ফিল্ডের ডিফল্ট মান
 *     false আর fontSize শুরুতেই 14। Settings একই অবজেক্ট বদলানোর পর
 *     Feed আর Profile দুটোই DARK, 16px দেখায়।
 *
 *  4. Example 4: "[VisitorCounter] Created" prints once, although 3
 *     threads call getInstance() 3000 times at the same moment. The
 *     total is exactly 3000 because recordVisit() is synchronized. If
 *     you remove synchronized from recordVisit(), two threads can do
 *     visits++ at the same moment and one count is lost. Trying that
 *     gave totals such as 2920, 2973 and 2994: a different number on
 *     almost every run (sometimes 3000, just by luck).
 *     বাংলায়: ৩টা thread একসাথে চললেও অবজেক্ট তৈরি হয়েছে একবার, আর
 *     synchronized থাকায় মোট ঠিক 3000। recordVisit() থেকে synchronized
 *     সরালে কিছু visit হারিয়ে যায়: চালিয়ে দেখা গেছে 2920, 2973, 2994
 *     এরকম, প্রায় প্রতিবার আলাদা সংখ্যা (কখনো ভাগ্যক্রমে 3000)।
 *
 *  5. Threads often make the output order unpredictable, but not here.
 *     The threads print nothing except the one "Created" line, and
 *     t1.join(), t2.join(), t3.join() make main WAIT until all three
 *     have finished. So "Total visits" always comes last and is always
 *     3000.
 *     বাংলায়: thread থাকলে সাধারণত আউটপুটের ক্রম বদলাতে পারে, কিন্তু
 *     এখানে না। thread-গুলো শুধু "Created" লাইনটা ছাপে, আর join()
 *     main-কে সব thread শেষ হওয়া পর্যন্ত অপেক্ষা করায়। তাই "Total
 *     visits" সবসময় শেষে আসে, আর সবসময় 3000।
 */
