// =============================================================
// AppConfig: a LAZY Singleton
// The one and only object is created the FIRST time someone
// calls AppConfig.getInstance(), not before.
// =============================================================

public class AppConfig {

    // 1) The single instance.
    //    static  -> belongs to the class itself, not to any object
    //    private -> nobody outside can replace or set it to null
    //    It starts as null: nothing is created until someone asks.
    private static AppConfig instance;

    // Normal private fields: the settings themselves
    private String appName;
    private String currency;
    private int maxLoginAttempts;

    // 2) PRIVATE constructor: code outside this class can NOT write
    //    "new AppConfig()". This is what makes "only one" possible.
    private AppConfig() {
        // Imagine this reads a settings file or a database: slow work
        // that we want to do only ONCE for the whole app.
        System.out.println("[AppConfig] Loading settings... (this runs only once)");
        this.appName = "SmartBank App";
        this.currency = "BDT";
        this.maxLoginAttempts = 3;
    }

    // 3) The global access point.
    //    static -> you call it on the class: AppConfig.getInstance()
    public static AppConfig getInstance() {
        if (instance == null) {          // first call? then create the object
            instance = new AppConfig();  // allowed here: we are INSIDE the class
        }
        return instance;                 // every call returns the SAME object
    }

    // ----- ordinary getters and setters -----

    public String getAppName() {
        return appName;
    }

    public String getCurrency() {
        return currency;
    }

    public int getMaxLoginAttempts() {
        return maxLoginAttempts;
    }

    public void setMaxLoginAttempts(int maxLoginAttempts) {
        this.maxLoginAttempts = maxLoginAttempts;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java AppConfig.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: AppConfig
 *
 *  That is NOT a bug. AppConfig has no main() method: it is the shared
 *  settings object of the banking app. Main.java uses it (directly, and
 *  through LoginService and PaymentService), so run that instead (from
 *  this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। AppConfig-এ main() নেই; এটা ব্যাংকিং
 *  অ্যাপের শেয়ার করা সেটিংস অবজেক্ট। Main.java এটা ব্যবহার করে, তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  The FIRST AppConfig.getInstance() call (config1, in STEP 1) runs the
 *  private constructor, which prints:
 *     [AppConfig] Loading settings... (this runs only once)
 *
 *  That is the ONLY line this class ever prints. The getters print
 *  nothing; they give back (return) values that other classes print:
 *     getAppName()          returns "SmartBank App"
 *        (Main's "App name" line and LoginService's log lines)
 *     getCurrency()         returns "BDT"
 *        (PaymentService's log line)
 *     getMaxLoginAttempts() returns 3, and 5 after setMaxLoginAttempts(5)
 *        (the LOCKED check and Main's "Max login attempts : 5")
 *
 *  The full output is at the bottom of Main.java.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The constructor is private, so only code INSIDE AppConfig may
 *     write new AppConfig(). If Main tries, it does not compile:
 *         error: AppConfig() has private access in AppConfig
 *     বাংলায়: কনস্ট্রাক্টর private, তাই শুধু AppConfig-এর ভেতরের কোডই
 *     new AppConfig() লিখতে পারে। বাইরে লিখলে ওপরের error আসে।
 *
 *  2. LAZY: instance starts as null. The first getInstance() call sees
 *     null and creates the object; every later call skips the if and
 *     returns the same object. That is why "Loading settings..." prints
 *     right after the STEP 1 heading, and never again.
 *     বাংলায়: lazy মানে দরকার হলে তবেই তৈরি। instance শুরুতে null;
 *     প্রথম কলে অবজেক্ট তৈরি হয়, পরের কলগুলো if এড়িয়ে একই অবজেক্ট
 *     ফেরত দেয়। তাই মেসেজটা STEP 1-এ একবারই আসে।
 *
 *  3. instance is static: there is ONE copy for the whole class, not
 *     one per object. That is also why the static method getInstance()
 *     is allowed to use it.
 *     বাংলায়: instance static, অর্থাৎ পুরো ক্লাসের জন্য একটাই কপি।
 *     এজন্যই static মেথড getInstance() এটা ব্যবহার করতে পারে।
 */
