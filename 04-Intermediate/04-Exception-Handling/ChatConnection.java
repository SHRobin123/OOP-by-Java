// =============================================================
// ChatConnection.java (used by Practice.java, Example 5)
// A pretend network connection. Because it implements the
// AutoCloseable interface, it can be used in try-with-resources,
// and Java will call close() for us automatically.
// =============================================================

public class ChatConnection implements AutoCloseable {

    private final String user;

    public ChatConnection(String user) {
        this.user = user;
        System.out.println("  [open]  Chat connection for " + user);
    }

    public void send(String message) {
        if (message.isBlank()) {
            throw new IllegalArgumentException("Cannot send an empty message.");
        }
        System.out.println("  " + user + " says: " + message);
    }

    // The ONE method AutoCloseable requires.
    // (Java's version may throw Exception; ours promises not to, which is allowed.)
    @Override
    public void close() {
        System.out.println("  [close] Chat connection for " + user + " closed");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ChatConnection.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ChatConnection
 *
 *  That is NOT a bug. ChatConnection is a blueprint with no main()
 *  method. Practice.java uses it (Example 5), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ChatConnection একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java (Example 5) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 5 of  java Practice.java)
 * =====================================================================
 *
 *  First try block (Mitu):
 *    the constructor  prints:
 *       [open]  Chat connection for Mitu
 *    send(...) twice  prints:
 *       Mitu says: Hi everyone!
 *       Mitu says: Is the lab test on Sunday?
 *    close()  (called automatically at the end of the try) prints:
 *       [close] Chat connection for Mitu closed
 *
 *  Second try block (Arif):
 *       [open]  Chat connection for Arif
 *       Arif says: Hello!
 *       [close] Chat connection for Arif closed
 *  send("   ") prints nothing: it throws IllegalArgumentException.
 *  The last line, "  Caught: Cannot send an empty message.", is printed
 *  by Practice's catch block.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Look at the ORDER: "[close] ... Arif closed" comes BEFORE
 *     "Caught: ...". try-with-resources closes the resource FIRST, then
 *     runs the catch block. close() runs even though an exception
 *     happened. (Exam favourite.)
 *     বাংলায়: ক্রম খেয়াল করো: "[close]" লাইনটা "Caught:"-এর আগে আসে।
 *     try-with-resources আগে resource বন্ধ করে, তারপর catch চালায়।
 *     exception হলেও close() চলে।
 *
 *  2. "This is never sent." never appears: send("   ") threw, so the
 *     rest of the try block was skipped.
 *     বাংলায়: "This is never sent." কখনো ছাপা হয় না, কারণ send("   ")
 *     throw করায় try-এর বাকি অংশ বাদ পড়েছে।
 *
 *  3. Only an AutoCloseable object can go inside try ( ... ). Remove
 *     "implements AutoCloseable" and Practice gives:
 *         error: incompatible types: try-with-resources not applicable to variable type
 *             (ChatConnection cannot be converted to AutoCloseable)
 *     বাংলায়: try ( ... )-এর ভেতরে শুধু AutoCloseable অবজেক্ট রাখা যায়।
 *     implements AutoCloseable সরালে ওপরের error আসে।
 *
 *  4. "[open]" is followed by TWO spaces in the code, so that "Chat"
 *     lines up under the "[close]" lines.
 *     বাংলায়: কোডে "[open]"-এর পরে দুটো স্পেস আছে, যাতে "[close]" লাইনের
 *     সাথে লেখাগুলো এক সারিতে থাকে।
 */
