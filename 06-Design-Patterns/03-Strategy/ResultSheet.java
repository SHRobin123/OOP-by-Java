// =============================================================
// ResultSheet: the context (Practice.java, Example 1).
// The strategy is given in the constructor, and can be changed later.
// =============================================================

import java.util.LinkedHashMap;
import java.util.Map;

public class ResultSheet {

    private String courseName;
    private Map<String, Double> marks = new LinkedHashMap<>();   // keeps the order students were added
    private GradingStrategy gradingStrategy;

    public ResultSheet(String courseName, GradingStrategy gradingStrategy) {
        this.courseName = courseName;
        this.gradingStrategy = gradingStrategy;
    }

    public void setGradingStrategy(GradingStrategy gradingStrategy) {
        this.gradingStrategy = gradingStrategy;
    }

    public void addMarks(String student, double mark) {
        marks.put(student, mark);
    }

    public void print(String title) {
        System.out.println(courseName + " (" + title + ")");
        for (Map.Entry<String, Double> entry : marks.entrySet()) {
            String grade = gradingStrategy.grade(entry.getValue());   // delegate to the strategy
            System.out.println("  " + entry.getKey() + " - " + entry.getValue() + " -> " + grade);
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ResultSheet.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ResultSheet
 *
 *  That is NOT a bug. ResultSheet is a blueprint (the context) with no
 *  main() method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ResultSheet একটা ব্লুপ্রিন্ট (context), এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  sheet.print("letter grades")             (LetterGrading)   prints:
 *     CSE-1101 (letter grades)
 *       Nusrat - 86.0 -> A+
 *       Tanvir - 72.5 -> A-
 *       Mitu - 58.0 -> B-
 *       Sabbir - 35.0 -> F
 *  sheet.print("pass/fail, pass mark 40")   (PassFailGrading) prints:
 *     CSE-1101 (pass/fail, pass mark 40)
 *       Nusrat - 86.0 -> PASS
 *       Tanvir - 72.5 -> PASS
 *       Mitu - 58.0 -> PASS
 *       Sabbir - 35.0 -> FAIL
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Same marks, same print() method, different grades: only the
 *     strategy changed (setGradingStrategy). print() hands each mark to
 *     gradingStrategy.grade(...) and prints whatever comes back.
 *     বাংলায়: একই নম্বর, একই print() মেথড, কিন্তু গ্রেড আলাদা; বদলেছে
 *     শুধু strategy। print() প্রতিটা নম্বর grade(...)-কে দেয় আর যা ফেরত
 *     আসে তা-ই ছাপে।
 *
 *  2. 86 prints as 86.0 because the map stores Double values. The
 *     LinkedHashMap keeps the order the students were added; a plain
 *     HashMap would not promise that.
 *     বাংলায়: ম্যাপে Double রাখা হয়, তাই 86 ছাপা হয় 86.0। LinkedHashMap
 *     যোগ করার ক্রম মনে রাখে; সাধারণ HashMap সেই নিশ্চয়তা দেয় না।
 */
