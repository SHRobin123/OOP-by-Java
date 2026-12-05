// =============================================================
// PaymentService: another part of the banking app.
// It reads the currency from the shared config and writes to
// the shared logger, exactly like LoginService does.
// =============================================================

public class PaymentService {

    public void pay(String username, double amount) {
        AppConfig config = AppConfig.getInstance();
        AppLogger logger = AppLogger.getInstance();

        logger.log("PaymentService", username + " paid " + amount + " " + config.getCurrency());
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PaymentService.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PaymentService
 *
 *  That is NOT a bug. PaymentService has no main() method. Main.java
 *  uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PaymentService-এ main() নেই। Main.java এটা
 *  ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  paymentService.pay("rahim", 1500.0)  (STEP 2) makes the logger print:
 *     LOG #2 [PaymentService] rahim paid 1500.0 BDT
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. It is #2, not #1, because this class writes to the SAME logger
 *     that LoginService already used for LOG #1.
 *     বাংলায়: এটা #2, কারণ LoginService যে logger-এ #1 লিখেছে, এই
 *     ক্লাসও সেই একই logger-এ লেখে।
 *
 *  2. "1500.0" has ".0" because amount is a double. "BDT" is not typed
 *     here: it comes from the shared config (config.getCurrency()).
 *     বাংলায়: amount double, তাই 1500.0 ছাপা হয়। "BDT" এখানে লেখা নেই;
 *     এটা শেয়ার করা config থেকে আসে।
 */
