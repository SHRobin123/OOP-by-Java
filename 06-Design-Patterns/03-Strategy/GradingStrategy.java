// =============================================================
// GradingStrategy: strategy interface (Practice.java, Example 1).
// Turns marks out of 100 into a grade.
// =============================================================

public interface GradingStrategy {

    String grade(double marks);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java GradingStrategy.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: GradingStrategy
 *
 *  That is NOT a bug. GradingStrategy is an interface (a contract) with
 *  no main() method. Practice.java uses it, so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। GradingStrategy একটা interface, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! It only promises  String grade(double marks).  The grade at
 *  the end of each line comes from whichever class implements it:
 *       Nusrat - 86.0 -> A+      (from LetterGrading)
 *       Nusrat - 86.0 -> PASS    (from PassFailGrading)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. An implementing class must copy the method EXACTLY. Writing
 *     grade(int marks) in LetterGrading gives:
 *         error: LetterGrading is not abstract and does not override abstract method grade(double) in GradingStrategy
 *         error: method does not override or implement a method from a supertype
 *     বাংলায়: interface-এর মেথড হুবহু কপি করতে হয়। grade(int marks)
 *     লিখলে ওপরের দুটো error আসে (দ্বিতীয়টা @Override-এর কারণে)।
 *
 *  2. It has one abstract method, so a lambda would also work, even
 *     without @FunctionalInterface. That annotation only asks javac to
 *     double-check.
 *     বাংলায়: এতে একটাই abstract মেথড, তাই @FunctionalInterface না
 *     লিখলেও lambda চলবে। ওই annotation শুধু javac-কে যাচাই করতে বলে।
 */
