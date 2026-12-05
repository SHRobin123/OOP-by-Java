// =============================================================
// BankAccount.java (used by Main.java)
// Instead of printing "refused" itself, this class THROWS an
// exception when something is wrong, and lets the caller decide
// what to do about it.
// =============================================================

public class BankAccount {

    private final String accountNumber;
    private final String holderName;
    private double balance;

    public BankAccount(String accountNumber, String holderName, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative: " + openingBalance);
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    // A bad ARGUMENT is a programming/input mistake:
    // we throw an UNCHECKED exception (IllegalArgumentException).
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive, but was " + amount);
        }
        balance = balance + amount;
        System.out.println(holderName + " deposited " + amount + ". Balance: " + balance);
    }

    // Not enough money is a normal BUSINESS problem the caller must handle:
    // we throw our CHECKED exception, and "throws" announces it.
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive, but was " + amount);
        }
        if (amount > balance) {
            // "throw" stops this method right here: the lines below do NOT run.
            throw new InsufficientBalanceException(
                    "Cannot withdraw " + amount + " from " + accountNumber
                    + ": balance is only " + balance, amount - balance);
        }
        balance = balance - amount;
        System.out.println(holderName + " withdrew " + amount + ". Balance: " + balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java BankAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: BankAccount
 *
 *  That is NOT a bug. BankAccount is a blueprint with no main() method.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BankAccount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Only SUCCESSFUL withdrawals and deposits print a line:
 *     Rahim Uddin withdrew 1000.0. Balance: 4000.0             (STEP 1)
 *     Rahim Uddin withdrew 1500.0. Balance: 2500.0             (STEP 4, "1500")
 *     Rahim Uddin withdrew 1000.0. Balance: 1500.0             (STEP 5)
 *     Sabbir Hossain Robin deposited 1000.0. Balance: 3000.0   (STEP 5)
 *
 *  When something is wrong, this class prints NOTHING. It THROWS an
 *  exception carrying a message, and Main's catch block prints it:
 *    robin.withdraw(3500.0) -> InsufficientBalanceException, Main prints
 *     Error: Cannot withdraw 3500.0 from ACC-1002: balance is only 2000.0
 *    rahim.deposit(-500.0)   -> IllegalArgumentException, Main prints
 *     Error: Deposit amount must be positive, but was -500.0
 *  The same happens for the ATM inputs "-200" and "9000" and for the
 *  second transfer. The words "Error: " and "Transfer failed: " are
 *  added by Main; the rest of the text is built here.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. throw vs throws: "throw new ...(...)" throws an exception RIGHT
 *     NOW and stops the method; the lines after it do not run. That is
 *     why a refused withdrawal prints no "withdrew" line and the balance
 *     does not change. "throws ..." in the method header only WARNS the
 *     caller that this exception may come out.
 *     বাংলায়: throw মানে এখনই exception ছুড়ে মেথড থামিয়ে দেওয়া; এর পরের
 *     লাইনগুলো চলে না, তাই ব্যালান্সও বদলায় না। throws মেথডের হেডারে লিখে
 *     caller-কে আগেই জানিয়ে রাখা হয় যে এই exception আসতে পারে।
 *
 *  2. InsufficientBalanceException is CHECKED, so every caller must
 *     catch it or declare it. Remove "throws InsufficientBalanceException"
 *     from transfer() in Main and you get:
 *         error: unreported exception InsufficientBalanceException; must be caught or declared to be thrown
 *     IllegalArgumentException is UNCHECKED, so deposit() needs no
 *     "throws" at all.
 *     বাংলায়: InsufficientBalanceException checked, তাই caller-কে হয় catch
 *     করতে হবে, নয়তো throws লিখতে হবে; না হলে ওপরের compile error।
 *     IllegalArgumentException unchecked, তাই deposit()-এ throws লাগে না।
 *
 *  3. withdraw() checks "amount <= 0" FIRST, then "amount > balance".
 *     The shortfall sent with the exception is amount - balance, for
 *     example 3500.0 - 2000.0 = 1500.0.
 *     বাংলায়: withdraw() আগে দেখে amount ধনাত্মক কি না, তারপর দেখে
 *     ব্যালান্সে যথেষ্ট টাকা আছে কি না। ঘাটতি = amount - balance।
 *
 *  4. The constructor can also throw (for a negative opening balance),
 *     but Main never does that, so you don't see it in this run.
 *     বাংলায়: কনস্ট্রাক্টরও ঋণাত্মক opening balance পেলে throw করে, তবে
 *     Main এমন কিছু করে না, তাই এই রানে সেটা দেখা যায় না।
 */
