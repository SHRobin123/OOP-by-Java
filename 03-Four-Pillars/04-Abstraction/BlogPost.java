// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: BlogPost.java  (used by Practice.java, Example 4)
//
// A blog post can be shared, so it implements Shareable.
// =============================================================

public class BlogPost implements Shareable {

    private String title;
    private String author;

    public BlogPost(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public void share(String platform) {
        System.out.println("Shared blog post \"" + title + "\" by " + author + " on " + platform);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java BlogPost.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: BlogPost
 *
 *  That is NOT a bug. BlogPost is a blueprint (it implements Shareable)
 *  with no main() method. Practice.java uses it (Example 4), so run
 *  that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BlogPost একটা ব্লুপ্রিন্ট (Shareable
 *  implement করে), এতে main() নেই। Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  things[0].share("Facebook")  prints:
 *     Shared blog post "10 Java tips for beginners" by Sadia on Facebook
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "implements Shareable" is a promise. Because of it, this class
 *     MUST have  public void share(String platform) , and it can be put
 *     in a Shareable[] array.
 *     বাংলায়: "implements Shareable" একটা প্রতিশ্রুতি; তাই এই ক্লাসে
 *     public void share(String) থাকতেই হবে, আর একে Shareable[] array-তে
 *     রাখা যায়।
 *
 *  2. BlogPost and Product have NO common parent class (apart from
 *     Object), yet they sit in the same array, because both implement
 *     Shareable.
 *     বাংলায়: BlogPost আর Product-এর কোনো common parent ক্লাস নেই, তবু
 *     দুজনেই Shareable বলে একই array-তে থাকে।
 *
 *  3. The quotes around the title come from  \"  inside the String.
 *     বাংলায়: শিরোনামের চারপাশের কোট আসে String-এর ভেতরের \" থেকে।
 */
