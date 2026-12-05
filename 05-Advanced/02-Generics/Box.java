// =============================================================
// Box<T>: a generic class (used by Main.java)
// T is a TYPE PARAMETER: a placeholder for a real type.
// Box<String> holds a String, Box<Integer> holds an Integer, ...
// =============================================================

public class Box<T> {

    private T item;                 // the type of item is "whatever T is"

    public Box(T item) {
        this.item = item;
    }

    public T get() {                // returns a T, so callers need no cast
        return item;
    }

    public void put(T item) {       // only accepts a T: the compiler checks it
        this.item = item;
    }

    public boolean isEmpty() {
        return item == null;
    }

    @Override
    public String toString() {
        return "Box[" + item + "]";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Box.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Box
 *
 *  That is NOT a bug. Box is a blueprint with no main() method.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Box একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (STEP 2 and 3 of  java Main.java)
 * =====================================================================
 *
 *  Box prints NOTHING itself. get() returns the item, isEmpty() returns
 *  true or false, and toString() returns "Box[...]". Main prints them:
 *
 *  productBox.get() returns "Laptop":
 *     Product: Laptop
 *     Name length: 6
 *
 *  quantityBox + " x " + priceBox uses toString() on both boxes:
 *     Box[3] x Box[1250.0] = 3750.0
 *
 *  emptyBox.isEmpty() returns true (its item is null):
 *     Is the empty box empty? true
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. T is a placeholder. In Box<String>, T means String everywhere in
 *     the class: get() returns a String and put() only accepts a String.
 *     That is why productBox.get().length() works without a cast, and
 *     productBox.put(85000) fails to compile:
 *         error: incompatible types: int cannot be converted to String
 *     বাংলায়: T একটা জায়গা-রাখা নাম। Box<String>-এ সব জায়গায় T মানে
 *     String, তাই cast ছাড়াই length() চলে, আর int দিলে compile error।
 *
 *  2. The SAME class makes Box<String>, Box<Integer> and Box<Double>.
 *     toString() prints the item as it is: 3 for an Integer, 1250.0 for
 *     a Double.
 *     বাংলায়: একটাই ক্লাস দিয়ে আলাদা আলাদা টাইপের বাক্স তৈরি হয়।
 *     Integer হলে 3, Double হলে 1250.0 ছাপে।
 *
 *  3. isEmpty() is true only when the item is null. A box holding an
 *     empty String "" is NOT empty by this test.
 *     বাংলায়: item null হলেই শুধু isEmpty() true দেয়। "" (খালি String)
 *     থাকলে সেটা খালি ধরা হয় না।
 */
