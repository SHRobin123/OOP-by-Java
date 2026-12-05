// =============================================================
// VisitorCounter: a THREAD-SAFE lazy Singleton for a news website.
// Used by Practice.java (Example 4).
//
// When many threads (many visitors at the same moment) call
// getInstance() together, a plain lazy singleton could create
// TWO objects. The word "synchronized" lets only one thread
// inside the method at a time, so that can't happen.
// =============================================================

public class VisitorCounter {

    private static VisitorCounter instance;

    private int visits;

    private VisitorCounter() {
        System.out.println("[VisitorCounter] Created (only once, even with 3 threads)");
    }

    // synchronized: one thread at a time may run this method
    public static synchronized VisitorCounter getInstance() {
        if (instance == null) {
            instance = new VisitorCounter();
        }
        return instance;
    }

    // synchronized here too, so two threads can't update "visits"
    // at the same moment and lose a count
    public synchronized void recordVisit() {
        visits++;
    }

    public synchronized int getVisits() {
        return visits;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java VisitorCounter.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: VisitorCounter
 *
 *  That is NOT a bug. VisitorCounter has no main() method. Practice.java
 *  uses it (Example 4), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। VisitorCounter-এ main() নেই। Practice.java
 *  (Example 4) এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  The constructor runs once, on the first getInstance() call by
 *  whichever thread gets there first, and prints:
 *     [VisitorCounter] Created (only once, even with 3 threads)
 *
 *  recordVisit() prints nothing (it runs 3000 times: 1000 per thread).
 *  getVisits() returns 3000, and Practice prints:
 *     Total visits: 3000
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. getInstance() is synchronized: only one thread at a time can be
 *     inside it. So two threads can never both see null and create two
 *     objects. That is why "Created" prints exactly once.
 *     বাংলায়: getInstance() synchronized, তাই একসাথে একটাই thread এর
 *     ভেতরে ঢুকতে পারে। দুটো thread একসাথে null দেখে দুটো অবজেক্ট
 *     বানাতে পারে না; তাই "Created" ঠিক একবার আসে।
 *
 *  2. visits++ is really three steps: read the value, add 1, write it
 *     back. Without synchronized on recordVisit(), two threads can read
 *     the same value, and one visit is lost. Removing it and running
 *     Practice gave totals such as 2920, 2973 and 2994: a different
 *     number on almost every run, instead of 3000.
 *     বাংলায়: visits++ আসলে তিন ধাপ: মান পড়া, ১ যোগ করা, আবার লেখা।
 *     recordVisit()-এ synchronized না থাকলে দুটো thread একই মান পড়ে
 *     ফেলতে পারে, তখন একটা visit হারিয়ে যায়। সরিয়ে চালিয়ে দেখা গেছে
 *     2920, 2973, 2994 এরকম, প্রায় প্রতিবার আলাদা, 3000 নয়।
 */
