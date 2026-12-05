// =============================================================
// Topic 06-01: Singleton Pattern
// Example: ONE shared configuration and ONE shared logger
//          for a mobile banking app
//
// Files used by this program (all in this folder):
//   AppConfig.java      -> lazy Singleton  (created on the first getInstance() call)
//   AppLogger.java      -> eager Singleton (created when the class is loaded)
//   LoginService.java   -> a part of the app that uses both singletons
//   PaymentService.java -> another part of the app that uses both singletons
//
// How to run (from this folder):
//   java Main.java
// Java 22+ finds and compiles the other .java files automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Ask for the configuration twice.
        // We never write "new AppConfig()": the constructor is private.
        System.out.println("=== STEP 1: Get the configuration twice ===");
        AppConfig config1 = AppConfig.getInstance();   // first call: the object is created
        AppConfig config2 = AppConfig.getInstance();   // second call: the same object comes back

        System.out.println("App name           : " + config1.getAppName());
        System.out.println("config1 == config2 : " + (config1 == config2));   // true -> ONE object
        System.out.println();

        // STEP 2: Different parts of the app use the SAME objects.
        // Neither service receives the config or the logger as a parameter.
        System.out.println("=== STEP 2: Services share the singletons ===");
        LoginService loginService = new LoginService();
        PaymentService paymentService = new PaymentService();

        loginService.login("rahim", 0);         // 0 failed attempts -> OK
        paymentService.pay("rahim", 1500.0);
        loginService.login("karim", 4);         // 4 failed attempts, limit is 3 -> locked
        System.out.println();

        // STEP 3: Change a setting in ONE place...
        System.out.println("=== STEP 3: Admin changes a setting ===");
        config2.setMaxLoginAttempts(5);         // changed through config2
        System.out.println("Max login attempts : " + config1.getMaxLoginAttempts());  // read through config1
        // ...and every part of the app sees the new value immediately
        loginService.login("karim", 4);         // 4 failed attempts, limit is now 5 -> OK
        System.out.println();

        // STEP 4: The logger was shared too, so it counted EVERY entry
        // from both services in one place.
        System.out.println("=== STEP 4: One logger for the whole app ===");
        AppLogger logger = AppLogger.getInstance();
        System.out.println("Total log entries  : " + logger.getEntryCount());
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: Get the configuration twice ===
 *     [AppConfig] Loading settings... (this runs only once)
 *     App name           : SmartBank App
 *     config1 == config2 : true
 *
 *     === STEP 2: Services share the singletons ===
 *     [AppLogger] Logger created (eager: when the class was loaded)
 *     LOG #1 [LoginService] rahim logged in to SmartBank App
 *     LOG #2 [PaymentService] rahim paid 1500.0 BDT
 *     LOG #3 [LoginService] karim is LOCKED (4 failed attempts, limit 3)
 *
 *     === STEP 3: Admin changes a setting ===
 *     Max login attempts : 5
 *     LOG #4 [LoginService] karim logged in to SmartBank App
 *
 *     === STEP 4: One logger for the whole app ===
 *     Total log entries  : 4
 *
 *  The output is exactly the same every time you run it.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "[AppConfig] Loading settings..." prints ONCE, although
 *     AppConfig.getInstance() is called 6 times (twice in Main, and once
 *     inside every login() and pay() call). Only the first call finds
 *     instance == null and runs the private constructor. Every later
 *     call returns the object that already exists.
 *     বাংলায়: getInstance() মোট ৬ বার কল হয়েছে, কিন্তু "Loading
 *     settings..." এসেছে মাত্র একবার। প্রথম কলে instance null ছিল, তাই
 *     তখনই অবজেক্ট তৈরি হয়েছে; পরের সব কলে সেই একই অবজেক্ট ফেরত এসেছে।
 *
 *  2. AppLogger is an EAGER singleton, yet "[AppLogger] Logger created"
 *     appears at the start of STEP 2, not before STEP 1. Java loads a
 *     class only when the program first USES it, and here that happens
 *     inside the first loginService.login(...) call. "Eager" means
 *     "created when the class is loaded", not "when the program starts".
 *     বাংলায়: AppLogger eager হলেও এর মেসেজ STEP 1-এর আগে আসেনি, এসেছে
 *     STEP 2-এর শুরুতে। Java কোনো ক্লাস লোড করে তখনই, যখন সেটা প্রথমবার
 *     ব্যবহার হয় (এখানে প্রথম login() কলের ভেতরে)। eager মানে "ক্লাস
 *     লোড হওয়ার সময় তৈরি", প্রোগ্রাম শুরুর সময় নয়।
 *
 *  3. "config1 == config2 : true". For objects, == asks "are these the
 *     SAME object?", not "do they hold the same values?". true proves
 *     that both variables point to one single AppConfig object.
 *     বাংলায়: অবজেক্টের বেলায় == দেখে দুটো ভেরিয়েবল একই অবজেক্টকে
 *     দেখাচ্ছে কি না (মান এক কি না, তা নয়)। true মানে অবজেক্ট আসলেই
 *     একটাই।
 *
 *  4. STEP 3 changes the limit through config2 and reads it through
 *     config1, and the answer is 5. It is one object, so there is only
 *     ONE maxLoginAttempts. That is also why karim (4 failed attempts)
 *     was LOCKED in STEP 2 (limit 3) but logs in in STEP 3 (limit 5):
 *     LoginService reads the shared config on every call.
 *     বাংলায়: config2 দিয়ে মান বদলে config1 দিয়ে পড়লেও 5 আসে, কারণ
 *     অবজেক্ট একটাই। একই কারণে karim STEP 2-তে LOCKED ছিল (সীমা 3),
 *     কিন্তু STEP 3-তে লগইন করতে পেরেছে (সীমা এখন 5)।
 *
 *  5. The numbers #1, #2, #3, #4 keep counting across TWO services, and
 *     the total is 4. LoginService and PaymentService write to the same
 *     logger object, so there is one entryCount. (1500.0 prints with
 *     ".0" because amount is a double.)
 *     বাংলায়: দুটো আলাদা service লিখলেও লগ নম্বর #1 থেকে #4 টানা
 *     চলেছে, আর মোট 4। logger একটাই, তাই গোনাও একটাই। (amount double,
 *     তাই 1500.0 ছাপা হয়েছে।)
 *
 *  6. Common mistake: writing  new AppConfig()  in Main. It does not
 *     compile:
 *         error: AppConfig() has private access in AppConfig
 *     This error means the pattern is WORKING. Always use
 *     AppConfig.getInstance().
 *     বাংলায়: Main-এ new AppConfig() লিখলে ওপরের error আসে। এই error
 *     আসলে প্রমাণ করে pattern ঠিকমতো কাজ করছে; সবসময় getInstance()
 *     ব্যবহার করো।
 */
