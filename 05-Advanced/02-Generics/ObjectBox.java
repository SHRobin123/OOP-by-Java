// =============================================================
// ObjectBox: the OLD way, before generics (used by Main.java, STEP 1)
// It stores an Object, so it accepts ANYTHING, and every get()
// needs a cast. Mistakes are only found when the program runs.
// =============================================================

public class ObjectBox {

    private Object item;

    public ObjectBox(Object item) {
        this.item = item;
    }

    public Object get() {
        return item;
    }

    public void put(Object item) {
        this.item = item;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ObjectBox.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ObjectBox
 *
 *  That is NOT a bug. ObjectBox is a blueprint with no main() method.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ObjectBox একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (STEP 1 of  java Main.java)
 * =====================================================================
 *
 *  ObjectBox prints NOTHING itself. get() returns the item as an
 *  Object, and Main casts it to String:
 *
 *  (String) oldBox.get() while the box holds "Laptop":
 *     Product: Laptop
 *
 *  (String) oldBox.get() after oldBox.put(85000): the cast FAILS with a
 *  ClassCastException, and Main's catch block prints:
 *     Runtime crash: ClassCastException (an Integer is not a String)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Object can hold ANYTHING, so the compiler cannot check what is
 *     inside. put(85000) is accepted (the int becomes an Integer, which
 *     is an Object). The error only appears at RUN time. Without Main's
 *     try/catch you would see (one long line):
 *         Exception in thread "main" java.lang.ClassCastException: class
 *         java.lang.Integer cannot be cast to class java.lang.String (...)
 *     বাংলায়: Object-এ সবকিছুই রাখা যায়, তাই কম্পাইলার ভেতরের জিনিস
 *     যাচাই করতে পারে না। ভুল ধরা পড়ে প্রোগ্রাম চলার সময়, cast করতে
 *     গিয়ে।
 *
 *  2. get() returns Object, so EVERY call needs a cast. Without the
 *     (String) cast, Main does not even compile:
 *         error: incompatible types: Object cannot be converted to String
 *     বাংলায়: get() Object ফেরত দেয়, তাই প্রতিবার cast লাগে। cast না
 *     দিলে ওপরের compile error আসে।
 *
 *  3. Compare with Box<T>: the generic version needs no cast and catches
 *     the wrong type at COMPILE time. This class exists only to show the
 *     old problem.
 *     বাংলায়: Box<T>-এ cast লাগে না, আর ভুল টাইপ কম্পাইলের সময়েই ধরা
 *     পড়ে। এই ক্লাসটা শুধু পুরোনো সমস্যাটা দেখানোর জন্য।
 */
