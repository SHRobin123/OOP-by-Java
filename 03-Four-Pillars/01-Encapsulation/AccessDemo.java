// =============================================================
// Topic 01: Encapsulation (03 · Four Pillars)
// File: AccessDemo.java  (used by Practice.java, Example 5)
//
// One field for each access modifier, ONLY to show who can see
// what. In a real class you would keep fields private.
//
// Important: all files in this folder are in the same (default)
// package, so default and protected behave like "same package"
// here: Practice.java can see both of them.
// =============================================================

public class AccessDemo {

    private String privateNote = "private   -> only AccessDemo itself";
    String defaultNote = "default   -> any class in the same package";
    protected String protectedNote = "protected -> same package + subclasses";
    public String publicNote = "public    -> every class, everywhere";

    // The only way for other classes to READ the private field
    public String getPrivateNote() {
        return privateNote;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java AccessDemo.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: AccessDemo
 *
 *  That is NOT a bug. AccessDemo is a blueprint with no main() method.
 *  Practice.java uses it (Example 5), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। AccessDemo একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে (Example 5), তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 5 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING itself: it has no println at all. It only
 *  holds four Strings. Practice reads them and prints them:
 *
 *  demo.publicNote        gives:
 *     public    -> every class, everywhere
 *  demo.protectedNote     gives:
 *     protected -> same package + subclasses
 *  demo.defaultNote       gives:
 *     default   -> any class in the same package
 *  demo.getPrivateNote()  returns:
 *     private   -> only AccessDemo itself
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The lines come out in the order Practice PRINTS them (public,
 *     protected, default, private), not in the order the fields are
 *     written in this class (private first).
 *     বাংলায়: লাইনগুলো আসে Practice যে ক্রমে ছাপে সেই ক্রমে, এই ক্লাসে
 *     field যে ক্রমে লেখা আছে সেই ক্রমে নয়।
 *
 *  2. The extra spaces in "public    ->" are inside the Strings
 *     themselves. They make the four arrows line up in the output.
 *     বাংলায়: "public    ->"-এর বাড়তি স্পেসগুলো String-এর ভেতরেই
 *     আছে, তাই আউটপুটে চারটা তীর (->) এক লাইনে সোজা দেখায়।
 *
 *  3. privateNote can only be read through getPrivateNote(). Reading
 *     demo.privateNote directly in Practice gives:
 *         error: privateNote has private access in AccessDemo
 *     বাংলায়: privateNote শুধু getPrivateNote() দিয়ে পড়া যায়; সরাসরি
 *     demo.privateNote লিখলে ওপরের error আসে।
 *
 *  4. defaultNote and protectedNote are visible here only because all
 *     files in this folder share ONE package. A class in another package
 *     could not see defaultNote, and could see protectedNote only if it
 *     were a subclass.
 *     বাংলায়: এই ফোল্ডারের সব ফাইল একই package-এ, তাই default আর
 *     protected দেখা যাচ্ছে। অন্য package-এর ক্লাস defaultNote দেখতে
 *     পেত না, আর protectedNote দেখত শুধু subclass হলে।
 */
