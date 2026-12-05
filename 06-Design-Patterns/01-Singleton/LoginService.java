// =============================================================
// LoginService: one part of the banking app.
// It does NOT receive the config or the logger as parameters:
// it asks for the shared singletons whenever it needs them.
// =============================================================

public class LoginService {

    // failedAttempts = how many wrong passwords the user has typed so far
    public boolean login(String username, int failedAttempts) {
        AppConfig config = AppConfig.getInstance();   // the SAME config everywhere
        AppLogger logger = AppLogger.getInstance();   // the SAME logger everywhere

        if (failedAttempts >= config.getMaxLoginAttempts()) {
            logger.log("LoginService", username + " is LOCKED (" + failedAttempts
                    + " failed attempts, limit " + config.getMaxLoginAttempts() + ")");
            return false;
        }

        logger.log("LoginService", username + " logged in to " + config.getAppName());
        return true;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java LoginService.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: LoginService
 *
 *  That is NOT a bug. LoginService has no main() method. Main.java uses
 *  it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। LoginService-এ main() নেই। Main.java এটা
 *  ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  login() has no println of its own. It calls logger.log(...), and
 *  the logger prints these lines:
 *
 *  loginService.login("rahim", 0)  (STEP 2, limit 3):
 *     LOG #1 [LoginService] rahim logged in to SmartBank App
 *  loginService.login("karim", 4)  (STEP 2, limit 3):
 *     LOG #3 [LoginService] karim is LOCKED (4 failed attempts, limit 3)
 *  loginService.login("karim", 4)  (STEP 3, limit now 5):
 *     LOG #4 [LoginService] karim logged in to SmartBank App
 *
 *  #2 is missing here because PaymentService wrote LOG #2. login() also
 *  returns true or false, but Main ignores that value, so it never
 *  shows up in the output.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The same call login("karim", 4) gives two different results. The
 *     test is  failedAttempts >= config.getMaxLoginAttempts(): first
 *     4 >= 3 is true (LOCKED); after the admin sets 5, 4 >= 5 is false
 *     (logged in). LoginService asks for the shared config on every
 *     call, so it sees the change at once.
 *     বাংলায়: একই login("karim", 4) কল দুইবার দুই রকম ফল দিয়েছে। প্রথমে
 *     4 >= 3 সত্য, তাই LOCKED; সীমা 5 হওয়ার পর 4 >= 5 মিথ্যা, তাই লগইন
 *     সফল। LoginService প্রতিবার শেয়ার করা config পড়ে, তাই পরিবর্তনটা
 *     সাথে সাথে দেখতে পায়।
 *
 *  2. LoginService itself is NOT a singleton: Main creates it with
 *     new LoginService(). It only USES two singletons, without getting
 *     them as parameters.
 *     বাংলায়: LoginService নিজে singleton নয় (Main এটা new দিয়ে বানায়)।
 *     এটা শুধু দুটো singleton ব্যবহার করে, প্যারামিটার হিসেবে না নিয়েই।
 */
