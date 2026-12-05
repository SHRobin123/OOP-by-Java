// =============================================================
// Topic 03: Attributes
// File: VideoPost.java  (model class used by Practice.java)
//
// Shows the difference in LIFETIME between an instance variable
// and a local variable.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class VideoPost {

    String title;
    int totalViews;                 // instance variable: lives as long as the object

    VideoPost(String videoTitle) {
        title = videoTitle;
    }

    void watch() {
        int viewsThisCall = 0;      // local variable: created fresh on EVERY call
        viewsThisCall = viewsThisCall + 1;
        totalViews = totalViews + 1;
        System.out.println(title + " | viewsThisCall = " + viewsThisCall + " | totalViews = " + totalViews);
    }   // viewsThisCall is destroyed here; totalViews stays in the object
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java VideoPost.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: VideoPost
 *
 *  That is NOT a bug. VideoPost is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। VideoPost একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  video.watch()  called three times prints:
 *     Java OOP in 10 minutes | viewsThisCall = 1 | totalViews = 1
 *     Java OOP in 10 minutes | viewsThisCall = 1 | totalViews = 2
 *     Java OOP in 10 minutes | viewsThisCall = 1 | totalViews = 3
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. viewsThisCall is a LOCAL variable: it is created as 0 on EVERY
 *     call, becomes 1, and is destroyed when the call ends. So it is
 *     always 1. totalViews is an INSTANCE variable: it lives as long as
 *     the object, so it keeps counting: 1, 2, 3.
 *     বাংলায়: viewsThisCall local variable: প্রতিটি কলে 0 থেকে শুরু,
 *     1 হয়, তারপর মুছে যায়; তাই সবসময় 1। totalViews instance
 *     variable: অবজেক্ট যতদিন আছে ততদিন থাকে, তাই 1, 2, 3 গোনে।
 *
 *  2. totalViews needs no starting value: a field gets the default 0.
 *     viewsThisCall MUST be given a value (= 0) before it is used,
 *     because local variables get no default value.
 *     বাংলায়: ফিল্ড নিজে থেকেই default 0 পায়, কিন্তু local variable
 *     কোনো default মান পায় না; তাই viewsThisCall = 0 লিখতেই হবে।
 *
 *  3. Exam point: instance variable = inside the class, outside every
 *     method, one copy per object (on the heap). Local variable =
 *     inside a method, lives only during the call (on the stack).
 *     বাংলায়: পরীক্ষার জন্য: instance variable ক্লাসের ভেতরে কিন্তু
 *     মেথডের বাইরে থাকে, প্রতিটি অবজেক্টে একটা কপি (heap-এ)। local
 *     variable থাকে মেথডের ভেতরে, শুধু কল চলার সময় (stack-এ)।
 */
