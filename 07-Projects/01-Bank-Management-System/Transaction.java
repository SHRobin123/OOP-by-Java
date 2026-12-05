// =============================================================
// Project 01 · Bank Management System
// Transaction.java: one deposit, withdrawal or interest entry
// =============================================================

// A Transaction is a RECORD of something that has already happened.
// History must never change, so every field is final and there are
// no setters. An object that can't change after it is built is called
// "immutable".
public class Transaction {

    // static: ONE counter shared by every Transaction object.
    // Each new transaction takes the next number: T0001, T0002, ...
    private static int nextId = 1;

    private final String transactionId;
    private final TransactionType type;
    private final double amount;
    private final double balanceAfter;   // the balance right after this transaction
    private final String note;           // e.g. "Opening deposit", "ATM withdrawal"

    public Transaction(TransactionType type, double amount, double balanceAfter, String note) {
        this.transactionId = String.format("T%04d", nextId);   // 1 -> "T0001"
        nextId++;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.note = note;
    }

    // ---------- getters only (no setters: history is read-only) ----------

    public String getTransactionId() {
        return transactionId;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public String getNote() {
        return note;
    }

    // One neat line for a statement, for example:
    // T0004  WITHDRAWAL  Tk   3,000.00  balance Tk   4,500.00  ATM withdrawal
    @Override
    public String toString() {
        return String.format("%s  %-10s  Tk %,10.2f  balance Tk %,10.2f  %s",
                transactionId, type, amount, balanceAfter, note);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Transaction.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Transaction
 *
 *  That is NOT a bug. Transaction is a blueprint with no main(). Its
 *  lines appear in Main.java (section 8) and in Practice.java
 *  (option 5), so run one of them instead:
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Transaction একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Transaction prints NOTHING itself. Its toString() builds one
 *  statement line, and Main prints Rahim's four lines (section 8):
 *     T0001  DEPOSIT     Tk   5,000.00  balance Tk   5,000.00  Opening deposit
 *     T0004  DEPOSIT     Tk   2,500.00  balance Tk   7,500.00  Cash deposit
 *     T0006  WITHDRAWAL  Tk   3,000.00  balance Tk   4,500.00  ATM withdrawal
 *     T0011  INTEREST    Tk      22.50  balance Tk   4,522.50  Monthly interest
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Why the gaps (T0001, T0004, T0006, T0011)? nextId is static, so
 *     ONE counter numbers the transactions of ALL accounts. The missing
 *     numbers belong to Nusrat, Karim and Sadia. A refused withdrawal
 *     creates no Transaction, so it uses no number.
 *     বাংলায়: nextId static, তাই সব অ্যাকাউন্টের লেনদেন একটাই কাউন্টারে
 *     গোনা হয়। মাঝের নম্বরগুলো নুসরাত, করিম আর সাদিয়ার লেনদেন।
 *
 *  2. "T%04d" pads the number with zeros to 4 digits (1 -> T0001).
 *     "%-10s" puts the type on the left of a 10-character space, so the
 *     amounts line up. The enum value prints its name, e.g. DEPOSIT.
 *     বাংলায়: "%04d" সামনে শূন্য বসিয়ে ৪ অঙ্ক বানায়; "%-10s" টাইপটাকে ১০
 *     ঘরের মধ্যে বাঁদিকে রাখে, তাই কলামগুলো সোজা থাকে।
 *
 *  3. A Transaction never changes: every field is private final, with no
 *     setters. Writing  t.amount = 5;  from another class gives:
 *         error: amount has private access in Transaction
 *     বাংলায়: লেনদেন একবার তৈরি হলে আর বদলায় না: সব ফিল্ড private final,
 *     কোনো setter নেই।
 */
