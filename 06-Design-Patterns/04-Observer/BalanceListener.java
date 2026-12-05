// =============================================================
// BalanceListener: observer interface (Practice.java, Example 1).
// Anything that wants to know about a bank account's transactions.
// =============================================================

public interface BalanceListener {

    void onTransaction(String accountNo, String type, double amount, double newBalance);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java BalanceListener.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: BalanceListener
 *
 *  That is NOT a bug. BalanceListener is an interface (a contract) with
 *  no main() method. Practice.java uses it, so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BalanceListener একটা interface, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! It only promises onTransaction(...). The two classes that
 *  implement it print the indented lines, for example:
 *       [SMS to 01711-000111] A/C 1001-2345: WITHDRAW of 60000.00 Tk. Balance: 12000.00 Tk
 *       [Fraud check] Large withdrawal of 60000.00 Tk from A/C 1001-2345 flagged for review
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. PUSH style: the subject pushes ALL the data (accountNo, type,
 *     amount, newBalance) in the call. Compare StockSubscriber, which is
 *     PULL style (it gets the subject and reads what it needs).
 *     বাংলায়: এটা PUSH পদ্ধতি: subject সব তথ্য প্যারামিটারে পাঠিয়ে দেয়।
 *     StockSubscriber হলো PULL পদ্ধতি: সে subject-টাই পায়, তারপর দরকারি
 *     তথ্য নিজে পড়ে নেয়।
 *
 *  2. MonitoredAccount only knows this interface, so a new listener (an
 *     email service, say) can be added without changing MonitoredAccount.
 *     বাংলায়: MonitoredAccount শুধু এই interface চেনে, তাই MonitoredAccount
 *     না বদলেই নতুন listener (যেমন ইমেইল সার্ভিস) যোগ করা যায়।
 */
