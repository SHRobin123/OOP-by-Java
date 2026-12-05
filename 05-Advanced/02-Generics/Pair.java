// =============================================================
// Pair<K, V>: a generic class with TWO type parameters (used by Main.java)
// K = type of the key, V = type of the value.
// =============================================================

public class Pair<K, V> {

    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return key + " = " + value;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Pair.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Pair
 *
 *  That is NOT a bug. Pair is a blueprint with no main() method.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Pair একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (STEP 4 and 5 of  java Main.java)
 * =====================================================================
 *
 *  Pair prints NOTHING itself. toString() returns key + " = " + value:
 *     Student CGPA : Sabbir Hossain Robin = 3.85
 *     Stock        : Keyboard = 25
 *     Order status : 1001 = Delivered
 *
 *  getValue() returns 3.85 (a Double) and 25 (an Integer), used in:
 *     CGPA + 0.10 = 3.95, units - 5 = 20
 *
 *  getKey() and getValue() on each cart line in STEP 5:
 *       Mouse x2
 *       USB Cable x3
 *       Monitor x1
 *     Total units: 6
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. K and V are two separate type parameters, so they can be
 *     different types, in any order: Pair<String, Double>,
 *     Pair<Integer, String> (key 1001, value "Delivered").
 *     বাংলায়: K আর V দুটো আলাদা টাইপ প্যারামিটার, তাই key আর value
 *     ভিন্ন টাইপের হতে পারে, যেকোনো ক্রমে।
 *
 *  2. Type parameters need OBJECT types. Pair<String, int> fails:
 *         error: unexpected type
 *           required: reference
 *           found:    int
 *     Use the wrapper class Integer instead.
 *     বাংলায়: জেনেরিক্সে primitive (int, double) চলে না; Integer,
 *     Double এর মতো wrapper class লিখতে হয়।
 *
 *  3. The " = " in the output comes from Pair's toString(), not from a
 *     Map. A Pair is just one key and one value kept together.
 *     বাংলায়: আউটপুটের " = " আসে Pair-এর toString() থেকে; এটা কোনো
 *     Map নয়, শুধু একজোড়া মান একসাথে রাখা।
 */
