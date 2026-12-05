# 06 · Arrays: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own **first**, even if your code doesn't fully work yet. Struggling with a problem is where most of the learning happens. Then compare: your solution can be different and still be correct.

> **বাংলায়:** ⚠️ **সতর্কতা:** এখানে পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী **আগে** নিজে চেষ্টা করো, তোমার কোড পুরোপুরি কাজ না করলেও। সমস্যা নিয়ে নিজে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়। তারপর মিলিয়ে দেখো: তোমার সমাধান আলাদা হয়েও সঠিক হতে পারে।

---

## Exercise 1: Grocery List

```java
public class Exercise1 {

    public static void main(String[] args) {
        // Parallel arrays: items[i] costs prices[i]
        String[] items = {"Rice (5 kg)", "Lentils (1 kg)", "Soybean Oil (2 L)", "Eggs (12)", "Tea (400 g)"};
        double[] prices = {450.0, 140.0, 380.0, 155.0, 210.0};

        // Numbered list: index loop, because we need i for BOTH arrays
        System.out.println("===== Grocery List =====");
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i] + " - " + prices[i]);
        }

        // Total: for-each, because we only need the values
        double total = 0.0;
        for (double price : prices) {
            total = total + price;
        }

        System.out.println();
        System.out.println("Items      : " + items.length);
        System.out.println("Total      : " + total);
        System.out.println("First item : " + items[0]);
        System.out.println("Last item  : " + items[items.length - 1]);   // works for any length
    }
}
```

**Output:**

```
===== Grocery List =====
1. Rice (5 kg) - 450.0
2. Lentils (1 kg) - 140.0
3. Soybean Oil (2 L) - 380.0
4. Eggs (12) - 155.0
5. Tea (400 g) - 210.0

Items      : 5
Total      : 1335.0
First item : Rice (5 kg)
Last item  : Tea (400 g)
```

**Key idea:** choose the loop by what you need. The list needs the **index** (to read `items[i]` and `prices[i]` together), so it's a `for` loop. The total only needs the **values**, so for-each is shorter and can't go out of bounds. Because nothing says `5`, you can add a sixth item to both arrays and every line still works.

> **বাংলায়:** কী দরকার, সেটা দেখে লুপ বাছো। তালিকার জন্য **index** লাগে (`items[i]` আর `prices[i]` একসাথে পড়তে), তাই `for` লুপ। মোট দামের জন্য শুধু **মানগুলো** লাগে, তাই for-each ছোট আর নিরাপদ। কোথাও `5` লেখা নেই বলে দুটো অ্যারেতে ষষ্ঠ একটি পণ্য যোগ করলেও প্রতিটি লাইন ঠিকঠাক কাজ করবে।

---

## Exercise 2: Find and Fix the Bugs

```java
public class Exercise2 {
    public static void main(String[] args) {
        // Goal: print every mark, then the correct average (71.4)
        int[] marks = {70, 85, 90, 60, 52};       // Fix 1: the size never goes in the declaration
        int total = 0;                            // Fix 2: total needs a starting value
        for (int i = 0; i < marks.length; i++) {  // Fix 3: <= went one past the end (index 5 doesn't exist)
            System.out.println("Mark " + (i + 1) + ": " + marks[i]);
            total = total + marks[i];
        }
        double average = (double) total / marks.length;  // Fix 4: arrays use .length, not .length()
                                                         // Fix 5: (double) avoids integer division (71.0)
        System.out.println("Average: " + average);
    }
}
```

**Output:**

```
Mark 1: 70
Mark 2: 85
Mark 3: 90
Mark 4: 60
Mark 5: 52
Average: 71.4
```

**What Java reports along the way** (real messages, one round at a time):

| Round | Java says | Bug |
|---|---|---|
| 1 | `Exercise2.java:4: error: ']' expected` (plus `not a statement` and `';' expected`) | Fix 1 |
| 2 | `Exercise2.java:10: error: cannot find symbol … symbol: method length() … location: variable marks of type int[]` | Fix 4 |
| 3 | `Exercise2.java:8: error: variable total might not have been initialized` (twice) | Fix 2 |
| run | Prints the 5 marks, then `Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5` | Fix 3 |
| run | `Average: 71.0` | Fix 5: `357 / 5` is integer division |

**Key idea:** bugs come in three kinds. **Compile errors** are found by `javac`. **Runtime crashes** happen while the program runs, and the message tells you the exact index and line. **Logic errors** give no message at all: only checking the answer (`71.0` should be `71.4`) reveals them.

> **বাংলায়:** বাগ তিন ধরনের। **কম্পাইল error** `javac` নিজেই ধরে (এখানে `int marks[5]`, `length()`, আর `total`-এর শুরুর মান না থাকা)। **রানটাইম ক্র্যাশ** প্রোগ্রাম চলার সময় হয়, আর মেসেজে ঠিক কোন index আর কোন লাইন সেটা লেখা থাকে (`<=` দেওয়ায় index 5)। **লজিক error** কোনো মেসেজই দেয় না; শুধু উত্তর মিলিয়ে দেখলেই ধরা পড়ে (`71.0` হওয়ার কথা `71.4`, কারণ `(double)` ছাড়া `357 / 5` পূর্ণসংখ্যার ভাগ)।

---

## Exercise 3: Class Result Analyzer

```java
import java.util.Arrays;

public class Exercise3 {

    public static void main(String[] args) {
        // Roll number = index + 1
        int[] marks = {72, 45, 88, 39, 91, 66, 54, 80, 33, 77};
        final int PASS_MARK = 40;

        // 1. Sum, highest, lowest, passed/failed in ONE loop
        int sum = 0;
        int highest = marks[0];      // start with the first element, not 0
        int lowest = marks[0];
        int passed = 0;

        for (int mark : marks) {
            sum = sum + mark;
            if (mark > highest) {
                highest = mark;
            }
            if (mark < lowest) {
                lowest = mark;
            }
            if (mark >= PASS_MARK) {
                passed++;
            }
        }
        int failed = marks.length - passed;
        double average = (double) sum / marks.length;

        // 2. How many are above the average? (needs a SECOND loop:
        //    we can't know the average until the first loop is finished)
        int aboveAverage = 0;
        for (int mark : marks) {
            if (mark > average) {
                aboveAverage++;
            }
        }

        // 3. Linear search: roll number of the FIRST student who failed
        int firstFailRoll = -1;
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < PASS_MARK) {
                firstFailRoll = i + 1;   // roll numbers start at 1
                break;
            }
        }

        // 4. Sorted copy: the original order (roll numbers) must not change
        int[] sorted = Arrays.copyOf(marks, marks.length);
        Arrays.sort(sorted);

        System.out.println("===== Class Result Analysis =====");
        System.out.println("Students        : " + marks.length);
        System.out.println("Average         : " + average);
        System.out.println("Highest         : " + highest);
        System.out.println("Lowest          : " + lowest);
        System.out.println("Passed / Failed : " + passed + " / " + failed);
        System.out.println("Above average   : " + aboveAverage);
        if (firstFailRoll != -1) {
            System.out.println("First fail      : roll " + firstFailRoll);
        } else {
            System.out.println("First fail      : nobody failed");
        }
        System.out.println("Original order  : " + Arrays.toString(marks));
        System.out.println("Sorted          : " + Arrays.toString(sorted));
    }
}
```

**Output:**

```
===== Class Result Analysis =====
Students        : 10
Average         : 64.5
Highest         : 91
Lowest          : 33
Passed / Failed : 8 / 2
Above average   : 6
First fail      : roll 4
Original order  : [72, 45, 88, 39, 91, 66, 54, 80, 33, 77]
Sorted          : [33, 39, 45, 54, 66, 72, 77, 80, 88, 91]
```

**Key idea:** one loop can do several jobs at once (sum, max, min, count), but "above average" needs a **second pass**, because the average only exists **after** the first loop has seen every mark. The search uses an index loop, because the roll number comes from the index (`i + 1`). And we sort a **copy**: sorting `marks` itself would destroy the link between position and roll number.

**Another way:** `failed` could be counted in the loop with its own `if (mark < PASS_MARK)`, but `marks.length - passed` is shorter and can never disagree with `passed`.

> **বাংলায়:** একটি লুপে একসাথে অনেক কাজ করা যায় (যোগফল, সর্বোচ্চ, সর্বনিম্ন, গোনা), কিন্তু "গড়ের চেয়ে বেশি" গুনতে **দ্বিতীয়বার** অ্যারের ওপর দিয়ে যেতে হয়, কারণ প্রথম লুপ সব নম্বর দেখে শেষ না করা পর্যন্ত গড়ই জানা যায় না। খোঁজার জন্য index লুপ, কারণ রোল নম্বর আসে index থেকে (`i + 1`)। আর sort করা হয়েছে একটি **কপি**: সরাসরি `marks` sort করলে অবস্থান আর রোল নম্বরের সম্পর্ক নষ্ট হয়ে যেত। ফেলের সংখ্যা লুপে আলাদা `if` দিয়েও গোনা যায়, তবে `marks.length - passed` ছোট, আর কখনো `passed`-এর সাথে গরমিল হয় না।

---

## Exercise 4: Predict the Output

```java
import java.util.Arrays;

public class Exercise4 {
    public static void main(String[] args) {
        int[] a = {10, 20, 30};
        int[] b = a;
        int[] c = Arrays.copyOf(a, a.length);
        b[0] = 99;
        c[1] = 55;
        System.out.println(a[0] + " " + a[1]);
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(c));
        System.out.println(a == b);
        System.out.println(a == c);

        int[] d = new int[4];
        d[1] = 7;
        System.out.println(d[0] + d[1] + d.length);
        String[] e = new String[2];
        System.out.println(e[1]);
        int[] f = Arrays.copyOf(a, 5);
        System.out.println(Arrays.toString(f));
        System.out.println("Length: " + a.length + f.length);
    }
}
```

**Output:**

```
99 20
[99, 20, 30]
[10, 55, 30]
true
false
11
null
[99, 20, 30, 0, 0]
Length: 35
```

**Line by line:**

| Output | Why |
|---|---|
| `99 20` | `b` is **another name** for `a`'s array, so `b[0] = 99` changed `a[0]`. `c` is a separate copy, so `c[1] = 55` did **not** change `a[1]`. |
| `[99, 20, 30]` | `b` and `a` are the same array. |
| `[10, 55, 30]` | `c` was copied **before** `b[0] = 99`, so it still has `10`. Only its own `[1]` changed. |
| `true` | `a == b` asks "same array?" Yes. |
| `false` | `c` is a different array, even though it was created from `a`. |
| `11` | `d` is `[0, 7, 0, 0]`. All three are numbers, so it's addition: `0 + 7 + 4 = 11`. |
| `null` | A new `String[]` is full of `null` (default value). |
| `[99, 20, 30, 0, 0]` | `copyOf` with a **longer** length pads the extra slots with `0`. It copies `a` as it is **now** (with `99`). |
| `Length: 35` | **The 01-Variables trap!** Java works left to right: `"Length: " + 3` is the text `"Length: 3"`, then `+ 5` joins `"5"`. Use brackets for a sum: `"Length: " + (a.length + f.length)` prints `Length: 8`. |

**Key idea:** `int[] b = a;` copies a **reference**, not the array. That single fact explains the first five lines. The `11` vs `35` pair is a good reminder: `+` adds when both sides are numbers, but as soon as a `String` is on the left, every following `+` joins text.

> **বাংলায়:** `int[] b = a;` লিখলে অ্যারে কপি হয় না, শুধু **reference** কপি হয়; প্রথম পাঁচটি লাইন এই একটি কথা দিয়েই ব্যাখ্যা করা যায়। `b` আর `a` একই অ্যারে, তাই `b[0] = 99` দিলে `a[0]`-ও 99 হয়ে যায়, আর `a == b` হয় `true`। `c` আলাদা কপি, আর সেটা `b[0] = 99`-এর **আগেই** বানানো, তাই তাতে এখনো `10` আছে। `new int[4]`-এ সব ঘর `0`, তাই `0 + 7 + 4 = 11` (সবগুলো সংখ্যা, তাই যোগ)। নতুন `String[]`-এ থাকে `null`। লম্বা দৈর্ঘ্য দিয়ে `copyOf` করলে বাড়তি ঘরে `0` বসে। শেষ লাইনটা 01-Variables-এর সেই ফাঁদ: বাম পাশে `String` থাকলে এরপরের প্রতিটি `+` লেখা জোড়ে, যোগ করে না, তাই `"Length: " + 3 + 5` হয় `Length: 35`। যোগফল চাইলে ব্র্যাকেট দাও: `(a.length + f.length)`।

---

## Exercise 5: Result Sheet with a 2D Array

```java
import java.util.Scanner;

public class Exercise5 {

    public static void main(String[] args) {
        String[] students = {"Rahim", "Karim", "Nusrat", "Tania"};
        String[] subjects = {"Math", "Physics", "Chemistry", "Java"};
        int[][] marks = {
            {78, 85, 62, 90},     // Rahim
            {92, 88, 79, 95},     // Karim
            {65, 70, 58, 72},     // Nusrat
            {88, 91, 84, 79}      // Tania
        };

        // Part 1: each student's total, average and grade
        System.out.println("===== Result Sheet =====");
        int topperIndex = 0;
        int topperTotal = -1;

        for (int row = 0; row < marks.length; row++) {
            int total = 0;
            for (int col = 0; col < marks[row].length; col++) {
                total = total + marks[row][col];
            }
            double average = (double) total / marks[row].length;

            String grade;
            if (average >= 80) {
                grade = "A+";
            } else if (average >= 70) {
                grade = "A";
            } else if (average >= 60) {
                grade = "B";
            } else if (average >= 50) {
                grade = "C";
            } else {
                grade = "F";
            }

            System.out.println(students[row] + " : total " + total
                    + ", average " + average + ", grade " + grade);

            if (total > topperTotal) {        // remember the best total so far
                topperTotal = total;
                topperIndex = row;
            }
        }

        // Part 2: highest mark in each subject (go DOWN each column)
        System.out.println();
        System.out.println("===== Subject Toppers =====");
        for (int col = 0; col < subjects.length; col++) {
            int bestRow = 0;
            for (int row = 1; row < marks.length; row++) {
                if (marks[row][col] > marks[bestRow][col]) {
                    bestRow = row;
                }
            }
            System.out.println(subjects[col] + " : " + marks[bestRow][col]
                    + " (" + students[bestRow] + ")");
        }

        // Part 3: class topper
        System.out.println();
        System.out.println("Class topper: " + students[topperIndex] + " with " + topperTotal);

        // Part 4: search for a student by name
        Scanner input = new Scanner(System.in);
        System.out.println();
        System.out.print("Enter a student's name: ");
        String name = input.next();

        int found = -1;
        for (int i = 0; i < students.length; i++) {
            if (students[i].equals(name)) {   // compare text with .equals()
                found = i;
                break;
            }
        }

        if (found == -1) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Marks of " + students[found] + ":");
            for (int col = 0; col < subjects.length; col++) {
                System.out.println("  " + subjects[col] + " : " + marks[found][col]);
            }
        }

        input.close();
    }
}
```

**Output** (run 1; the user typed `Tania`):

```
===== Result Sheet =====
Rahim : total 315, average 78.75, grade A
Karim : total 354, average 88.5, grade A+
Nusrat : total 265, average 66.25, grade B
Tania : total 342, average 85.5, grade A+

===== Subject Toppers =====
Math : 92 (Karim)
Physics : 91 (Tania)
Chemistry : 84 (Tania)
Java : 95 (Karim)

Class topper: Karim with 354

Enter a student's name: Tania
Marks of Tania:
  Math : 88
  Physics : 91
  Chemistry : 84
  Java : 79
```

**Output** (run 2; the user typed `Sabbir`, the result sheet part is the same as above):

```
Enter a student's name: Sabbir
Student not found.
```

**Key idea:** the **order of the nested loops** decides the direction you walk through the table.

- Outer loop over **rows**, inner over **columns** → one student at a time (Part 1: a student's total).
- Outer loop over **columns**, inner over **rows** → one subject at a time (Part 2: going down a column).

`total` is reset inside the outer loop, so every student starts from `0`. The topper search starts with `topperTotal = -1`, so the first student's total (always `0` or more) is guaranteed to replace it. The name search is the same linear search as before, but with `.equals()`, because `==` doesn't compare the text of two Strings reliably.

**Another way:** you could store each student's total in an `int[] totals = new int[students.length];` during Part 1, then find the topper in a separate loop. That's useful if you need the totals again later (for example, to sort students by total).

> **বাংলায়:** নেস্টেড লুপের **ক্রম** ঠিক করে দেয় তুমি টেবিলের কোন দিকে হাঁটবে। বাইরের লুপ **সারির** ওপর আর ভেতরেরটা **কলামের** ওপর হলে একবারে একজন ছাত্র (Part 1: একজনের মোট নম্বর)। বাইরের লুপ **কলামের** ওপর আর ভেতরেরটা **সারির** ওপর হলে একবারে একটি বিষয় (Part 2: কলাম ধরে নিচে নামা)। `total` বাইরের লুপের ভেতরে `0` করা হয়, তাই প্রত্যেক ছাত্রের হিসাব নতুন করে শুরু হয়। টপার খোঁজার সময় `topperTotal = -1` দিয়ে শুরু, তাই প্রথম ছাত্রের মোট নম্বর (সবসময় `0` বা বেশি) নিশ্চিতভাবে তার জায়গা নেয়। নাম খোঁজা আগের মতোই linear search, শুধু `.equals()` দিয়ে, কারণ দুটি String-এর লেখা তুলনায় `==` নির্ভরযোগ্য নয়। বিকল্প: Part 1-এ প্রত্যেকের মোট নম্বর একটি `int[] totals` অ্যারেতে রেখে পরে আলাদা লুপে টপার খোঁজা যায়; পরে আবার মোট নম্বর লাগলে (যেমন মোট নম্বর অনুযায়ী সাজাতে) এটা কাজে লাগে।
