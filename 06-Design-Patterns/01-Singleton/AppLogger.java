// =============================================================
// AppLogger: an EAGER Singleton
// The one and only object is created when Java loads this class,
// so getInstance() only has to return it. No if-check needed.
// =============================================================

public class AppLogger {

    // 1) The single instance, created right here, immediately.
    //    final -> this variable can never point to another object
    private static final AppLogger INSTANCE = new AppLogger();

    // How many messages have been logged by the WHOLE app
    private int entryCount;

    // 2) PRIVATE constructor: nobody else can create a logger
    private AppLogger() {
        System.out.println("[AppLogger] Logger created (eager: when the class was loaded)");
    }

    // 3) The global access point: simply return the ready-made object
    public static AppLogger getInstance() {
        return INSTANCE;
    }

    // Every part of the app writes through this one method
    public void log(String source, String message) {
        entryCount++;
        System.out.println("LOG #" + entryCount + " [" + source + "] " + message);
    }

    public int getEntryCount() {
        return entryCount;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java AppLogger.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: AppLogger
 *
 *  That is NOT a bug. AppLogger has no main() method: it is the one
 *  shared logger of the banking app. LoginService and PaymentService
 *  write to it, and Main.java uses them, so run that instead (from
 *  this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। AppLogger-এ main() নেই; এটা পুরো অ্যাপের
 *  একমাত্র logger। Main.java এটা (আর এটা ব্যবহারকারী service দুটো)
 *  ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  The constructor runs once, when Java loads the class (during the
 *  first login() call in STEP 2), and prints:
 *     [AppLogger] Logger created (eager: when the class was loaded)
 *
 *  log(...) prints one line per call. In this run it is called 4 times:
 *     LOG #1 [LoginService] rahim logged in to SmartBank App
 *     LOG #2 [PaymentService] rahim paid 1500.0 BDT
 *     LOG #3 [LoginService] karim is LOCKED (4 failed attempts, limit 3)
 *     LOG #4 [LoginService] karim logged in to SmartBank App
 *
 *  getEntryCount() prints nothing. It returns 4, and Main prints
 *  "Total log entries  : 4".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Eager does not mean "at program start". The object is created
 *     when the class is LOADED, and Java loads a class the first time
 *     it is used. That is why "Logger created" appears in STEP 2, after
 *     STEP 1 has already printed.
 *     বাংলায়: eager মানে প্রোগ্রাম শুরুতেই নয়, ক্লাস লোড হওয়ার সময়।
 *     Java ক্লাস লোড করে প্রথম ব্যবহারের সময়, তাই মেসেজটা STEP 2-তে আসে।
 *
 *  2. entryCount++ runs BEFORE the println, so the first line is #1,
 *     not #0. There is only one logger object, so the count continues
 *     across both services: #1, #2 (PaymentService), #3, #4.
 *     বাংলায়: আগে entryCount++ হয়, তারপর প্রিন্ট; তাই প্রথম লাইন #1।
 *     logger একটাই, তাই দুই service মিলিয়ে গোনা টানা চলে।
 *
 *  3. INSTANCE is final, so it can never point to another object. If
 *     you copy the lazy "if (INSTANCE == null) INSTANCE = new AppLogger();"
 *     into getInstance(), it does not compile:
 *         error: cannot assign a value to static final variable INSTANCE
 *     An eager singleton needs no if: just  return INSTANCE;
 *     বাংলায়: INSTANCE final, তাই এতে আর নতুন অবজেক্ট বসানো যায় না।
 *     lazy-র মতো if লিখে আবার মান দিতে গেলে ওপরের error আসে। eager-এ if
 *     লাগে না, শুধু return INSTANCE।
 */
