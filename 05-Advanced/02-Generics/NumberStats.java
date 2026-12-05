// =============================================================
// NumberStats<T extends Number>: a BOUNDED generic class
// (used by Practice.java, Example 3).
// T can be Integer, Double, Long ... but NOT String.
// Because every T is a Number, we may call doubleValue() on it.
// =============================================================

import java.util.ArrayList;

public class NumberStats<T extends Number> {

    private ArrayList<T> values = new ArrayList<>();

    public void add(T value) {
        values.add(value);
    }

    public double total() {
        double sum = 0;
        for (T v : values) {
            sum = sum + v.doubleValue();   // allowed: T is guaranteed to be a Number
        }
        return sum;
    }

    public double average() {
        if (values.isEmpty()) {
            return 0;
        }
        return total() / values.size();
    }

    // Assumes at least one value has been added
    public T largest() {
        T best = values.get(0);
        for (T v : values) {
            if (v.doubleValue() > best.doubleValue()) {
                best = v;
            }
        }
        return best;                       // returns the original T (Integer stays Integer)
    }

    public int count() {
        return values.size();
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java NumberStats.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: NumberStats
 *
 *  That is NOT a bug. NumberStats is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। NumberStats একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  NumberStats prints NOTHING itself. Its methods return numbers:
 *  marks:        total() 323.0,  average() 80.75,  largest() 92
 *  transactions: total() 8000.0, average() 2000.0, largest() 5000.0
 *
 *  Practice puts them into these two lines:
 *     Marks    -> total 323.0, average 80.75, best 92
 *     Deposits -> total 8000.0, average 2000.0, largest 5000.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. <T extends Number> is a BOUND: T may be Integer, Double, Long ...
 *     That is what makes v.doubleValue() legal inside the class. A
 *     NumberStats<String> does not compile:
 *         error: type argument String is not within bounds of type-variable T
 *     বাংলায়: <T extends Number> মানে T অবশ্যই কোনো সংখ্যার টাইপ। তাই
 *     doubleValue() কল করা যায়, আর String দিলে compile error আসে।
 *
 *  2. total() and average() return double, so the marks total prints as
 *     323.0. largest() returns T, the ORIGINAL type, so for marks it is
 *     an Integer (92, no .0) and for deposits a Double (5000.0).
 *     বাংলায়: total() আর average()-এর return type double, তাই 323.0।
 *     largest() মূল টাইপ T ফেরত দেয়, তাই marks-এর বেলায় 92 (.0 ছাড়া)।
 *
 *  3. average() checks isEmpty() first and returns 0 for an empty list.
 *     largest() has no such check: on an empty NumberStats it crashes:
 *         Exception in thread "main" java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
 *     বাংলায়: average() খালি লিস্টে 0 দেয়, কিন্তু largest() খালি
 *     লিস্টে values.get(0) করতে গিয়ে ক্র্যাশ করে।
 */
