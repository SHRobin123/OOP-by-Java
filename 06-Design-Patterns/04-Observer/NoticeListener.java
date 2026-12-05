// =============================================================
// NoticeListener: observer interface (Practice.java, Example 3).
// Only ONE abstract method, so any lambda can be an observer.
// =============================================================

@FunctionalInterface
public interface NoticeListener {

    void onNotice(String notice);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java NoticeListener.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: NoticeListener
 *
 *  That is NOT a bug. NoticeListener is an interface (a contract) with no
 *  main() method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। NoticeListener একটা interface, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! The three lambdas in Practice implement onNotice(), and
 *  they print lines like these (for the first notice):
 *       [Student app] Mid-term exam routine published for CSE-2nd year
 *       [Guardian SMS] Mid-term exam routine published for CSE-2nd year
 *       [Website banner] Mid-term exam routine published for CSE-2nd year
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. ONE abstract method (@FunctionalInterface), so each observer can
 *     be a short lambda instead of a whole class.
 *     বাংলায়: একটাই abstract মেথড (@FunctionalInterface), তাই প্রতিটা
 *     observer পুরো ক্লাস না লিখে ছোট একটা lambda দিয়েই বানানো যায়।
 *
 *  2. A lambda observer can filter too: the guardian lambda prints only
 *     when the notice contains "exam", so it skips "Campus will remain
 *     closed on Friday".
 *     বাংলায়: lambda observer-ও ছাঁকতে পারে: guardian lambda শুধু "exam"
 *     থাকলে ছাপে, তাই "Campus will remain closed" নোটিশে চুপ থাকে।
 */
