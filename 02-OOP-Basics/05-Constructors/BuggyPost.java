// =============================================================
// Topic 05: Constructors
// Model class: BuggyPost (used by Practice.java, Example 5)
//
// !!! This class contains a bug ON PURPOSE, so you can see it. !!!
// It compiles without any error, but the fields stay null.
// =============================================================

public class BuggyPost {

    // ---------- Attributes ----------
    String author;
    String text;
    int likes;

    // ---------- Constructor ----------
    BuggyPost(String author, String text) {
        author = author;    // BUG: both names mean the PARAMETER, so the parameter is copied into itself
        text = text;        // BUG: same problem. The fields are never touched and stay null.
    }

    // ---------- Methods ----------
    void display() {
        System.out.println(author + " posted: " + text + " (" + likes + " likes)");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java BuggyPost.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: BuggyPost
 *
 *  That is NOT a bug (the real bug is in the constructor, see below).
 *  BuggyPost is a blueprint with no main() method. Practice.java uses
 *  it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এই error কোনো ভুল নয়; BuggyPost-এ main() নেই। Practice.java
 *  এটা ব্যবহার করে, তাই java Practice.java রান করো। আসল বাগটা আছে
 *  কনস্ট্রাক্টরে, নিচে দেখো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 5 of  java Practice.java)
 * =====================================================================
 *
 *  new BuggyPost("Imran", "Who else is studying OOP tonight?") prints
 *  nothing.
 *
 *  badPost.display()  prints:
 *     null posted: null (0 likes)
 *
 *  No "Imran" and no text: the constructor never stored them.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. THE BUG (on purpose): the constructor's parameters are called
 *     author and text, the same as the fields. Inside the constructor,
 *     the plain name means the PARAMETER, so
 *         author = author;
 *     copies the parameter into itself. The fields are never touched
 *     and keep their default value, null.
 *     বাংলায়: ইচ্ছে করে রাখা বাগ: parameter আর ফিল্ডের নাম একই।
 *     কনস্ট্রাক্টরের ভেতরে শুধু author লিখলে parameter বোঝায়, তাই
 *     author = author; মানে parameter-এর মান parameter-এই রাখা।
 *     ফিল্ডে কিছুই যায় না, তাই সেটা null থাকে।
 *
 *  2. It compiles with NO error and NO warning (even with
 *     javac -Xlint:all). That is what makes it dangerous: you only
 *     notice it in the output.
 *     বাংলায়: কোনো error বা warning আসে না, তাই এটা বিপজ্জনক;
 *     শুধু আউটপুট দেখলেই ধরা পড়ে।
 *
 *  3. THE FIX: write  this.author = author;  and  this.text = text;
 *     (exactly like Post.java). Then this line really prints:
 *         Imran posted: Who else is studying OOP tonight? (0 likes)
 *     Another fix is to give the parameters different names, such as
 *     postAuthor and postText.
 *     বাংলায়: সমাধান: this.author = author; আর this.text = text;
 *     লেখো (Post.java-র মতো)। অথবা parameter-এর নাম আলাদা রাখো।
 *
 *  4. "(0 likes)" is correct even here: likes is never set by any
 *     constructor, so it is 0 (the int default) in Post as well.
 *     বাংলায়: "(0 likes)" ঠিকই আছে: likes কোনো কনস্ট্রাক্টরেই সেট হয়
 *     না, তাই int-এর default মান 0।
 */
