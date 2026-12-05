// =============================================================
// Topic 04-04: Exception Handling
// Example: a bank account that throws exceptions, and a Main
//          class that catches and handles them (BankAccount.java,
//          InsufficientBalanceException.java)
//
// How to run (from this folder):
//   java Main.java
// Java finds BankAccount.java and InsufficientBalanceException.java
// in the same folder and compiles them automatically.
// =============================================================

public class Main {

    // "throws": transfer() does NOT handle the problem itself.
    // It passes the exception on to whoever called it.
    public static void transfer(BankAccount from, BankAccount to, double amount)
            throws InsufficientBalanceException {
        System.out.println("Transferring " + amount + " from " + from.getHolderName()
                + " to " + to.getHolderName() + "...");
        from.withdraw(amount);      // if this throws, the two lines below never run
        to.deposit(amount);
        System.out.println("Transfer complete.");
    }

    public static void main(String[] args) {

        BankAccount rahim = new BankAccount("ACC-1001", "Rahim Uddin", 5000.0);
        BankAccount robin = new BankAccount("ACC-1002", "Sabbir Hossain Robin", 2000.0);

        // STEP 1: A try block where nothing goes wrong
        // No exception is thrown, so the catch block is simply skipped.
        System.out.println("=== STEP 1: Everything works ===");
        try {
            rahim.withdraw(1000.0);
            System.out.println("Withdrawal successful.");
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // STEP 2: Catching our own CHECKED exception
        // withdraw() throws, the rest of the try block is skipped,
        // and Java jumps straight into the matching catch block.
        System.out.println();
        System.out.println("=== STEP 2: Not enough money ===");
        try {
            robin.withdraw(3500.0);
            System.out.println("This line is skipped.");
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Short by: " + e.getShortfall());   // extra info from OUR exception
        }

        // STEP 3: Catching an UNCHECKED exception thrown with "throw"
        System.out.println();
        System.out.println("=== STEP 3: Invalid amount ===");
        try {
            rahim.deposit(-500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // STEP 4: Multiple catch blocks + finally
        // Amounts typed at an ATM arrive as TEXT and must be converted.
        System.out.println();
        System.out.println("=== STEP 4: ATM inputs (multiple catch + finally) ===");
        String[] atmInputs = {"1500", "abc", "-200", "9000"};
        for (int i = 0; i < atmInputs.length; i++) {
            System.out.println("ATM input: \"" + atmInputs[i] + "\"");
            try {
                int amount = Integer.parseInt(atmInputs[i]);   // may throw NumberFormatException
                rahim.withdraw(amount);                         // may throw two other kinds
            } catch (NumberFormatException e) {
                // Must come BEFORE IllegalArgumentException: it is a child class of it.
                System.out.println("  Please type digits only.");
            } catch (IllegalArgumentException e) {
                System.out.println("  " + e.getMessage());
            } catch (InsufficientBalanceException e) {
                System.out.println("  " + e.getMessage());
            } finally {
                System.out.println("  Card returned.");        // runs EVERY time
            }
        }

        // STEP 5: "throws" in action
        // The exception travels up: withdraw() -> transfer() -> main(), where it is caught.
        System.out.println();
        System.out.println("=== STEP 5: Transfers (an exception travels up) ===");
        try {
            transfer(rahim, robin, 1000.0);
            transfer(robin, rahim, 10000.0);
            System.out.println("Both transfers done.");                // skipped
        } catch (InsufficientBalanceException e) {
            System.out.println("Transfer failed: " + e.getMessage());
        }

        // STEP 6: The program is still alive
        // Every exception was caught, so we reach the end normally.
        System.out.println();
        System.out.println("=== Summary ===");
        System.out.println(rahim.getHolderName() + "  : " + rahim.getBalance());
        System.out.println(robin.getHolderName() + " : " + robin.getBalance());
        System.out.println("The program ended normally: every exception was handled.");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: Everything works ===
 *     Rahim Uddin withdrew 1000.0. Balance: 4000.0
 *     Withdrawal successful.
 *
 *     === STEP 2: Not enough money ===
 *     Error: Cannot withdraw 3500.0 from ACC-1002: balance is only 2000.0
 *     Short by: 1500.0
 *
 *     === STEP 3: Invalid amount ===
 *     Error: Deposit amount must be positive, but was -500.0
 *
 *     === STEP 4: ATM inputs (multiple catch + finally) ===
 *     ATM input: "1500"
 *     Rahim Uddin withdrew 1500.0. Balance: 2500.0
 *       Card returned.
 *     ATM input: "abc"
 *       Please type digits only.
 *       Card returned.
 *     ATM input: "-200"
 *       Withdrawal amount must be positive, but was -200.0
 *       Card returned.
 *     ATM input: "9000"
 *       Cannot withdraw 9000.0 from ACC-1001: balance is only 2500.0
 *       Card returned.
 *
 *     === STEP 5: Transfers (an exception travels up) ===
 *     Transferring 1000.0 from Rahim Uddin to Sabbir Hossain Robin...
 *     Rahim Uddin withdrew 1000.0. Balance: 1500.0
 *     Sabbir Hossain Robin deposited 1000.0. Balance: 3000.0
 *     Transfer complete.
 *     Transferring 10000.0 from Sabbir Hossain Robin to Rahim Uddin...
 *     Transfer failed: Cannot withdraw 10000.0 from ACC-1002: balance is only 3000.0
 *
 *     === Summary ===
 *     Rahim Uddin  : 1500.0
 *     Sabbir Hossain Robin : 3000.0
 *     The program ended normally: every exception was handled.
 *
 *  (Everything above goes to normal output. Nothing is printed on the
 *  error stream (stderr) and you see NO stack trace, because every
 *  exception is caught.)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. STEP 2: the line "This line is skipped." never appears. As soon
 *     as withdraw() throws, the rest of the try block is skipped and
 *     Java jumps into the catch block. "Short by: 1500.0" is
 *     3500.0 - 2000.0, read from OUR exception with getShortfall().
 *     বাংলায়: STEP 2-তে "This line is skipped." কখনো ছাপা হয় না।
 *     withdraw() exception throw করলেই try-এর বাকি অংশ বাদ যায়, Java
 *     সরাসরি catch-এ চলে যায়। "Short by: 1500.0" আসে আমাদের নিজের
 *     exception-এর getShortfall() থেকে।
 *
 *  2. STEP 4: "Card returned." appears FOUR times, once per input,
 *     because finally runs EVERY time: with or without an exception.
 *     "abc" fails in Integer.parseInt() (NumberFormatException), "-200"
 *     fails in withdraw() (IllegalArgumentException), and "9000" is more
 *     than the 2500.0 left (InsufficientBalanceException).
 *     বাংলায়: STEP 4-এ "Card returned." চারবার আসে, কারণ exception হোক
 *     বা না হোক, finally প্রতিবার চলে। "abc" সংখ্যা নয়, "-200" ঋণাত্মক,
 *     আর "9000" ব্যালান্স 2500-এর বেশি।
 *
 *  3. The ATM amounts are ints (1500, -200, 9000), but they print as
 *     "1500.0", "-200.0", "9000.0". withdraw() takes a double, so Java
 *     widens the int to a double automatically.
 *     বাংলায়: ATM-এর amount int, কিন্তু withdraw()-এর প্যারামিটার double,
 *     তাই Java নিজে থেকে double বানিয়ে নেয়; সেজন্য "1500.0" ছাপে।
 *
 *  4. Catch order matters. NumberFormatException is a CHILD of
 *     IllegalArgumentException, so it must be caught first. Swap the two
 *     catch blocks and the program does not compile:
 *         error: exception NumberFormatException has already been caught
 *     বাংলায়: catch-এর ক্রম গুরুত্বপূর্ণ। NumberFormatException হলো
 *     IllegalArgumentException-এর child, তাই আগে ধরতে হয়; উল্টালে ওপরের
 *     compile error আসে।
 *
 *  5. STEP 5: the exception TRAVELS UP: withdraw() -> transfer() ->
 *     main(). In the second transfer, "Transferring 10000.0 ..." prints,
 *     then withdraw() throws, so "Transfer complete." and "Both transfers
 *     done." are skipped. Final balances: Rahim 5000 - 1000 - 1500 -
 *     1000 = 1500.0; Robin 2000 + 1000 = 3000.0.
 *     বাংলায়: STEP 5-এ exception withdraw() থেকে transfer() হয়ে main()-এ
 *     পৌঁছায়। দ্বিতীয় transfer-এ withdraw() throw করায় "Transfer complete."
 *     আর "Both transfers done." বাদ পড়ে।
 *
 *  6. Uncaught = program stops. If you delete the try/catch around
 *     rahim.deposit(-500.0) in STEP 3 (keeping only that call), the
 *     output stops after "=== STEP 3: Invalid amount ===" and this
 *     appears on stderr (each "at" line starts with a tab):
 *         Exception in thread "main" java.lang.IllegalArgumentException: Deposit amount must be positive, but was -500.0
 *             at BankAccount.deposit(BankAccount.java:27)
 *             at Main.main(Main.java:57)
 *     The "Summary" is never printed.
 *     বাংলায়: exception ধরা না হলে প্রোগ্রাম সেখানেই থেমে যায়। STEP 3-এর
 *     try/catch মুছে দিলে stderr-এ ওপরের stack trace আসে, আর Summary আর
 *     ছাপা হয় না। এই ফাইলে সব exception ধরা হয়েছে, তাই প্রোগ্রাম
 *     স্বাভাবিকভাবে শেষ হয়েছে।
 */
