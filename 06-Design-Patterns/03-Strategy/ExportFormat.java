// =============================================================
// ExportFormat: strategy interface (Practice.java, Example 4).
// Turns one student record into a line of text in some format.
// One abstract method, so every strategy can be a lambda.
// =============================================================

@FunctionalInterface
public interface ExportFormat {

    String format(String id, String name, double cgpa);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ExportFormat.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ExportFormat
 *
 *  That is NOT a bug. ExportFormat is an interface (a contract) with no
 *  main() method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ExportFormat একটা interface, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! The three lambdas in Practice (CSV, JSON, TEXT) implement
 *  format(); each RETURNS a String, and Practice prints
 *  choice + " -> " + that String:
 *     JSON -> {"id": "261010159", "name": "Sabbir Hossain Robin", "cgpa": 3.85}
 *     CSV -> 261010159,Sabbir Hossain Robin,3.85
 *     TEXT -> Sabbir Hossain Robin (261010159) has a CGPA of 3.85
 *     XML -> Sabbir Hossain Robin (261010159) has a CGPA of 3.85
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. No class file is written for CSV, JSON or TEXT: each strategy is a
 *     lambda stored in a Map. That works because ExportFormat has only
 *     ONE abstract method.
 *     বাংলায়: CSV, JSON, TEXT-এর জন্য আলাদা কোনো ক্লাস নেই; প্রতিটা
 *     strategy একটা lambda, Map-এ রাখা। ExportFormat-এ একটাই abstract
 *     মেথড, তাই এটা সম্ভব।
 *
 *  2. There is no XML strategy. getOrDefault() falls back to TEXT, so
 *     the XML line is the same as the TEXT line.
 *     বাংলায়: XML strategy নেই। getOrDefault() তখন TEXT দেয়, তাই XML
 *     লাইনটা TEXT লাইনের মতোই।
 */
