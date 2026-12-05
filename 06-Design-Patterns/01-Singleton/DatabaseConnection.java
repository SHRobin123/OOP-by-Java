// =============================================================
// DatabaseConnection: a LAZY Singleton for a student management
// system. Used by Practice.java (Example 2).
//
// Why a singleton? Opening a database connection is slow and the
// database allows only a limited number of connections. The whole
// program should share one.
// (This is a simulation: no real database is used.)
// =============================================================

public class DatabaseConnection {

    private static DatabaseConnection instance;   // null until first needed

    private String databaseName;
    private int queryCount;

    private DatabaseConnection() {
        this.databaseName = "university_db";
        System.out.println("[DatabaseConnection] Connecting to " + databaseName + "... (slow, done once)");
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public void runQuery(String sql) {
        queryCount++;
        System.out.println("Query #" + queryCount + " on " + databaseName + ": " + sql);
    }

    public int getQueryCount() {
        return queryCount;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java DatabaseConnection.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: DatabaseConnection
 *
 *  That is NOT a bug. DatabaseConnection has no main() method.
 *  Practice.java uses it (Example 2), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। DatabaseConnection-এ main() নেই।
 *  Practice.java (Example 2) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  The first DatabaseConnection.getInstance() call runs the private
 *  constructor, which prints:
 *     [DatabaseConnection] Connecting to university_db... (slow, done once)
 *
 *  Each runQuery(...) call prints one line:
 *     Query #1 on university_db: SELECT * FROM students WHERE dept = 'CSE'
 *     Query #2 on university_db: UPDATE results SET cgpa = 3.90 WHERE id = 261010159
 *     Query #3 on university_db: SELECT COUNT(*) FROM courses
 *
 *  getQueryCount() prints nothing. It returns 3, and Practice prints
 *  "Total queries on one connection: 3".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. LAZY: the connection is opened only when the first query needs
 *     it, so "Connecting..." comes AFTER Practice's line "(App started.
 *     No connection yet...)". getInstance() is called 4 times, but the
 *     constructor runs only on the first call.
 *     বাংলায়: lazy, তাই প্রথম query-র সময়ই কানেকশন খোলে; এজন্য
 *     "Connecting..." লাইনটা "No connection yet" লাইনের পরে আসে।
 *     getInstance() ৪ বার কল হলেও কনস্ট্রাক্টর চলে একবার।
 *
 *  2. The SQL is only a String that gets printed: no real database is
 *     used. "cgpa = 3.90" keeps its last zero because it is part of the
 *     text, not a double.
 *     বাংলায়: SQL লেখাগুলো শুধু String, আসল কোনো ডাটাবেস নেই। "3.90"
 *     লেখার অংশ, double নয়, তাই শেষের শূন্যটা থেকে যায়।
 */
