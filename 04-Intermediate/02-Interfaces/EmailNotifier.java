// =============================================================
// EmailNotifier.java (used by Practice.java, Example 2)
// =============================================================

public class EmailNotifier implements Notifier {

    @Override
    public void send(String to, String message) {
        System.out.println("  [Email] To: " + to + " | Subject: Notice | " + message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java EmailNotifier.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: EmailNotifier
 *
 *  That is NOT a bug. EmailNotifier is a blueprint with no main()
 *  method. Practice.java uses it (Example 2), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। EmailNotifier একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java (Example 2) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  sendToAll() (from Notifier) calls send() twice, and send() prints:
 *       [Email] To: nusrat@dsu.edu | Subject: Notice | CSE 2nd semester results are published.
 *       [Email] To: arif@dsu.edu | Subject: Notice | CSE 2nd semester results are published.
 *
 *  getChannel() prints nothing; it returns "Email", which appears in
 *  the heading "Sending via Email to 2 students:" printed by Notifier.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. EmailNotifier does not write sendToAll(), yet Practice can use it:
 *     it gets the DEFAULT version from Notifier for free.
 *     বাংলায়: EmailNotifier-এ sendToAll() লেখা নেই, তবুও ব্যবহার করা
 *     যায়, কারণ Notifier-এর default ভার্সনটা এটা এমনিই পায়।
 *
 *  2. The email lines start with two spaces because the String in
 *     send() starts with "  [Email]". That makes them look indented
 *     under the heading.
 *     বাংলায়: send()-এর String "  [Email]" দুই স্পেস দিয়ে শুরু, তাই
 *     লাইনগুলো শিরোনামের নিচে একটু ভেতরে সরে থাকে।
 */
