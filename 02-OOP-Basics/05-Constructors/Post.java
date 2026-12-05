// =============================================================
// Topic 05: Constructors
// Model class: Post (used by Practice.java, Example 5)
//
// The CORRECT way: this.field = parameter;
// Compare it with BuggyPost.java.
// =============================================================

public class Post {

    // ---------- Attributes ----------
    String author;
    String text;
    int likes;

    // ---------- Constructor ----------
    Post(String author, String text) {
        this.author = author;    // this.author = the field, author = the parameter
        this.text = text;
        // likes is not set here, so it starts at 0 (its default value): fine for a new post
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
 *  If you type  java Post.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Post
 *
 *  That is NOT a bug. Post is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Post একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 5 of  java Practice.java)
 * =====================================================================
 *
 *  goodPost.display()  prints:
 *     Sadia posted: Finished my constructors homework! (0 likes)
 *
 *  The constructor itself prints nothing.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. this.author = author;  The left side, this.author, is the FIELD
 *     of the new object. The right side, author, is the PARAMETER.
 *     This is the correct way when both have the same name.
 *     বাংলায়: বাঁ দিকের this.author হলো নতুন অবজেক্টের ফিল্ড, ডান দিকের
 *     author হলো parameter। নাম একই হলে এভাবেই লিখতে হয়।
 *
 *  2. likes is not set in the constructor, so it is 0, the default
 *     value of an int. That is right for a new post: "(0 likes)".
 *     বাংলায়: likes সেট করা হয়নি, তাই int-এর default মান 0; নতুন
 *     পোস্টের জন্য এটাই ঠিক।
 *
 *  3. Compare with BuggyPost, which prints "null posted: null (0
 *     likes)". The ONLY difference in the code is the word "this.".
 *     বাংলায়: BuggyPost ছাপে "null posted: null"; দুই কোডের মধ্যে
 *     পার্থক্য শুধু this. শব্দটা।
 */
