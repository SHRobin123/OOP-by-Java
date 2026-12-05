// =============================================================
// Topic 06: Arrays
// Example: a class result sheet (student marks)
//
// How to run (from this folder):
//   javac Main.java    -> compiles Main.java into Main.class
//   java Main          -> runs the program
// Or in one step:
//   java Main.java
// =============================================================

import java.util.Arrays;   // a helper class: Arrays.toString, Arrays.sort, Arrays.copyOf

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create arrays with values
        // names[i] and marks[i] belong to the SAME student (same index).
        String[] names = {"Rahim", "Karim", "Nusrat", "Tania", "Sabbir"};
        int[] marks = {78, 92, 65, 88, 71};

        // STEP 2: Index and length
        System.out.println("=== STEP 2: Index and length ===");
        System.out.println("Number of students : " + marks.length);
        System.out.println("First student      : " + names[0] + " (" + marks[0] + ")");
        System.out.println("Last student       : " + names[marks.length - 1]
                + " (" + marks[marks.length - 1] + ")");

        // Change one element: Tania's paper was re-checked (+4 marks)
        marks[3] = marks[3] + 4;                 // 88 -> 92
        System.out.println("Tania after re-check: " + marks[3]);

        // STEP 3: Traverse with a for loop (we need the index i)
        System.out.println();
        System.out.println("=== STEP 3: Result sheet ===");
        for (int i = 0; i < marks.length; i++) {
            System.out.println((i + 1) + ". " + names[i] + " : " + marks[i]);
        }

        // STEP 4: Sum and average with a for-each loop (we only need the values)
        int sum = 0;
        for (int mark : marks) {                 // "for each mark in marks"
            sum = sum + mark;
        }
        double average = (double) sum / marks.length;   // cast: avoid integer division

        // STEP 5: Highest and lowest (index loop, because we want the NAME too)
        int maxIndex = 0;                        // assume the first student is the topper
        int minIndex = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > marks[maxIndex]) {
                maxIndex = i;
            }
            if (marks[i] < marks[minIndex]) {
                minIndex = i;
            }
        }

        System.out.println();
        System.out.println("=== STEP 4 and 5: Statistics ===");
        System.out.println("Total   : " + sum);
        System.out.println("Average : " + average);
        System.out.println("Highest : " + marks[maxIndex] + " (" + names[maxIndex] + ")");
        System.out.println("Lowest  : " + marks[minIndex] + " (" + names[minIndex] + ")");

        // STEP 6: Linear search -> who got exactly 71?
        int target = 71;
        int foundIndex = -1;                     // -1 means "not found (yet)"
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] == target) {
                foundIndex = i;
                break;                           // found it: stop searching
            }
        }

        System.out.println();
        System.out.println("=== STEP 6: Linear search ===");
        if (foundIndex != -1) {
            System.out.println(target + " was scored by " + names[foundIndex]
                    + " (index " + foundIndex + ")");
        } else {
            System.out.println("Nobody scored " + target);
        }

        // STEP 7: The Arrays helper class
        // Sort a COPY, so marks[i] still matches names[i] in the original.
        int[] sortedMarks = Arrays.copyOf(marks, marks.length);
        Arrays.sort(sortedMarks);                // ascending: smallest first

        System.out.println();
        System.out.println("=== STEP 7: Arrays.toString, copyOf, sort ===");
        System.out.println("Original : " + Arrays.toString(marks));
        System.out.println("Sorted   : " + Arrays.toString(sortedMarks));

        // STEP 8: A 2D array -> a marks table (rows = students, columns = subjects)
        String[] subjects = {"Math", "Physics", "Java"};
        int[][] table = {
            {78, 85, 90},     // row 0: Rahim
            {92, 88, 79},     // row 1: Karim
            {65, 70, 58}      // row 2: Nusrat
        };

        System.out.println();
        System.out.println("=== STEP 8: 2D marks table ===");
        System.out.println("Subjects: " + Arrays.toString(subjects));
        for (int row = 0; row < table.length; row++) {            // each student
            int rowTotal = 0;
            System.out.print(names[row] + " :");
            for (int col = 0; col < table[row].length; col++) {   // each subject
                System.out.print(" " + table[row][col]);
                rowTotal = rowTotal + table[row][col];
            }
            System.out.println("  -> total " + rowTotal);
        }
        System.out.println("Karim's Java mark: " + table[1][2]);  // row 1, column 2
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 2: Index and length ===
 *     Number of students : 5
 *     First student      : Rahim (78)
 *     Last student       : Sabbir (71)
 *     Tania after re-check: 92
 *
 *     === STEP 3: Result sheet ===
 *     1. Rahim : 78
 *     2. Karim : 92
 *     3. Nusrat : 65
 *     4. Tania : 92
 *     5. Sabbir : 71
 *
 *     === STEP 4 and 5: Statistics ===
 *     Total   : 398
 *     Average : 79.6
 *     Highest : 92 (Karim)
 *     Lowest  : 65 (Nusrat)
 *
 *     === STEP 6: Linear search ===
 *     71 was scored by Sabbir (index 4)
 *
 *     === STEP 7: Arrays.toString, copyOf, sort ===
 *     Original : [78, 92, 65, 92, 71]
 *     Sorted   : [65, 71, 78, 92, 92]
 *
 *     === STEP 8: 2D marks table ===
 *     Subjects: [Math, Physics, Java]
 *     Rahim : 78 85 90  -> total 253
 *     Karim : 92 88 79  -> total 259
 *     Nusrat : 65 70 58  -> total 193
 *     Karim's Java mark: 79
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Indexes start at 0. names[0] is Rahim, and the last element is at
 *     marks.length - 1 = 4 (Sabbir). marks.length is 5 and has no
 *     brackets: for an array, length is not a method. Asking for
 *     marks[marks.length] (index 5) crashes the program:
 *         Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
 *     বাংলায়: index শুরু হয় 0 থেকে, তাই শেষ উপাদান marks.length - 1 = 4
 *     নম্বরে। অ্যারের length-এর পরে () বসে না। marks[5] চাইলে ওপরের
 *     exception দিয়ে প্রোগ্রাম থেমে যায়।
 *
 *  2. The result sheet shows 1 to 5, but the indexes are 0 to 4: the code
 *     prints (i + 1). Tania shows 92, not 88, because marks[3] was changed
 *     BEFORE the loop.
 *     বাংলায়: স্ক্রিনে 1 থেকে 5 দেখায়, কারণ কোডে (i + 1) ছাপা হয়; আসল
 *     index 0 থেকে 4। Tania-র নম্বর লুপের আগেই বদলানো হয়েছে, তাই 92।
 *
 *  3. "Total   : 398", "Average : 79.6": 78 + 92 + 65 + 92 + 71 = 398, and
 *     (double) sum / 5 = 79.6. Without the (double) cast, the division
 *     would be int division and the average would print as 79.0.
 *     বাংলায়: যোগফল 398, আর (double) দেওয়ায় 398 / 5 = 79.6। cast না
 *     দিলে int ভাগ হয়ে আসত 79.0।
 *
 *  4. "Highest : 92 (Karim)", not Tania, though both have 92. The test
 *     is > (strictly bigger). Tania's 92 is not bigger than Karim's 92, so
 *     the first topper stays. With >= the LAST one (Tania) would win.
 *     বাংলায়: দুজনেরই 92, কিন্তু শর্ত > (কঠোরভাবে বড়), তাই আগে পাওয়া
 *     Karim-ই থাকে। >= দিলে শেষেরজন Tania জিতত।
 *
 *  5. STEP 7: "Original" keeps the old order, because Arrays.sort() sorted
 *     the COPY (sortedMarks). So names[i] and marks[i] still belong
 *     together. Arrays.toString() prints the values inside [ ] with
 *     commas.
 *     বাংলায়: sort করা হয়েছে কপিটা, তাই মূল marks আগের ক্রমেই আছে, আর
 *     names[i]-এর সাথে marks[i] এখনো মেলে। Arrays.toString() মানগুলো
 *     [ ]-এর ভেতরে কমা দিয়ে দেখায়।
 *
 *  6. STEP 8: table.length is 3 (rows) and table[row].length is 3
 *     (columns). table[1][2] means row 1 (Karim), column 2 (Java): 79.
 *     Each row's marks stay on one line because of print(), and
 *     println("  -> total ...") ends the line. Only 3 names print because
 *     the table has only 3 rows.
 *     বাংলায়: table[1][2] মানে row 1 (Karim), column 2 (Java), তাই 79।
 *     print() দিয়ে নম্বরগুলো এক লাইনে থাকে, শেষে println() লাইন শেষ করে।
 *     টেবিলে ৩টা row, তাই ৩ জনের নামই আসে।
 */
