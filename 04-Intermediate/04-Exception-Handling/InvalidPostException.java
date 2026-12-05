// =============================================================
// InvalidPostException.java (used by Practice.java, Example 4)
// A CHECKED exception for a social media app.
// =============================================================

public class InvalidPostException extends Exception {

    // Every exception class is Serializable; this version number stops
    // javac/VS Code from warning about it. You can ignore it for now.
    private static final long serialVersionUID = 1L;

    public InvalidPostException(String message) {
        super(message);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java InvalidPostException.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: InvalidPostException
 *
 *  That is NOT a bug. This is an exception class with no main() method.
 *  Practice.java uses it (Example 4), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। এটা একটা exception class, এতে main() নেই।
 *  Practice.java (Example 4) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING. validatePost() throws it with a message,
 *  and main's catch block prints that message:
 *       main: could not publish: A post cannot be empty.
 *       main: could not publish: A post can have at most 40 characters, but this one has 48.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. It is CHECKED, so EVERY method it passes through must declare it:
 *     validatePost() AND publishPost(). Remove "throws
 *     InvalidPostException" from publishPost() and you get two errors:
 *         error: exception InvalidPostException is never thrown in body of corresponding try statement
 *         error: unreported exception InvalidPostException; must be caught or declared to be thrown
 *     বাংলায়: এটা checked, তাই যে মেথডগুলোর মধ্য দিয়ে এটা যায়, সবগুলোতে
 *     throws লিখতে হয়। publishPost() থেকে throws সরালে ওপরের দুটো error
 *     আসে।
 *
 *  2. The exception travels validatePost() -> publishPost() -> main().
 *     For the two bad posts, publishPost()'s "published ->" line is
 *     skipped, and main prints "could not publish" instead.
 *     বাংলায়: exception validatePost() থেকে publishPost() হয়ে main()-এ
 *     যায়। খারাপ পোস্ট দুটোর বেলায় "published ->" লাইন বাদ পড়ে।
 *
 *  3. serialVersionUID only keeps  javac -Xlint:all  quiet. Without it:
 *         warning: [serial] serializable class InvalidPostException has no definition of serialVersionUID
 *     বাংলায়: serialVersionUID শুধু warning বন্ধ রাখে; আউটপুটে এর কোনো
 *     প্রভাব নেই।
 */
