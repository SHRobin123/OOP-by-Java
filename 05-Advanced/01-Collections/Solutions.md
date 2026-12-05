# 01 · Collections: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own **first**, even if you get stuck. Struggling with a problem is where most of the learning happens. Use this file to check your work or to get unstuck on one step, not as a starting point.

> **বাংলায়:** ⚠️ **সতর্কতা:** এখানে সম্পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী আগে **নিজে** চেষ্টা করো, আটকে গেলেও। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। এই ফাইলটা নিজের কাজ মিলিয়ে দেখতে বা কোনো এক ধাপে আটকে গেলে সাহায্য নিতে ব্যবহার করো, শুরু করার জায়গা হিসেবে নয়।

Your solution doesn't have to match these line for line. If your output is the same and your code is clear, it's correct.

> **বাংলায়:** তোমার সমাধান হুবহু এমন হতে হবে না। আউটপুট একই হলে আর কোড পরিষ্কার হলে সেটাও সঠিক।

---

## Exercise 1: My To-Do List ⭐

**`Exercise1.java`**

```java
import java.util.ArrayList;

public class Exercise1 {

    public static void main(String[] args) {

        // 1. Create the list
        ArrayList<String> tasks = new ArrayList<>();

        // 2. Add five tasks
        tasks.add("Submit OOP assignment");
        tasks.add("Pay hostel fee");
        tasks.add("Buy notebook");
        tasks.add("Call Ammu");
        tasks.add("Practice Java");

        // 3. Print them numbered from 1 (index loop, because we need i)
        System.out.println("=== My To-Do List ===");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }

        // 4. "Buy notebook" is done: remove it by value
        tasks.remove("Buy notebook");

        // 5. Find "Call Ammu" and replace it
        int index = tasks.indexOf("Call Ammu");      // 2 (it moved left after the removal)
        tasks.set(index, "Call Ammu and Abbu");

        // 6. Check two tasks
        System.out.println();
        System.out.println("Still need to pay hostel fee? " + tasks.contains("Pay hostel fee"));
        System.out.println("Still need to buy notebook?   " + tasks.contains("Buy notebook"));

        // 7. Final list
        System.out.println();
        System.out.println("=== Updated List ===");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
        System.out.println("Tasks left: " + tasks.size());
    }
}
```

**Output**

```
=== My To-Do List ===
1. Submit OOP assignment
2. Pay hostel fee
3. Buy notebook
4. Call Ammu
5. Practice Java

Still need to pay hostel fee? true
Still need to buy notebook?   false

=== Updated List ===
1. Submit OOP assignment
2. Pay hostel fee
3. Call Ammu and Abbu
4. Practice Java
Tasks left: 4
```

**Key idea.** Indexes start at 0 but people count from 1, so we print `i + 1`. After `"Buy notebook"` (index 2) is removed, every later item shifts one place left: `"Call Ammu"` moves from index 3 to index 2. That's exactly why we ask `indexOf` instead of hard-coding a number.

> **বাংলায়:** Index শুরু হয় 0 থেকে, কিন্তু মানুষ গোনে 1 থেকে, তাই প্রিন্ট করার সময় `i + 1` লিখেছি। `"Buy notebook"` (index 2) মোছার পর পরের সব আইটেম এক ঘর বামে সরে যায়, ফলে `"Call Ammu"` index 3 থেকে index 2-তে চলে আসে। এজন্যই সংখ্যা হাতে না লিখে `indexOf` দিয়ে জিজ্ঞেস করেছি।

---

## Exercise 2: Find and Fix the Bugs ⭐

**`Exercise2.java`** (fixed)

```java
import java.util.ArrayList;
import java.util.HashSet;                         // FIX 2: HashSet was not imported

public class Exercise2 {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();   // FIX 1: int -> Integer (collections hold objects)
        marks.add(75);
        marks.add(82);
        marks.add(90);

        HashSet<String> courses = new HashSet<>();
        courses.add("CSE110");
        courses.add("CSE111");
        courses.add("CSE110");                    // not a bug: the set simply ignores the duplicate

        System.out.println("Number of marks: " + marks.size());              // FIX 3: length -> size()
        System.out.println("Last mark: " + marks.get(marks.size() - 1));     // FIX 4: last index is size() - 1
        System.out.println("Courses: " + courses.size());                    // FIX 5: size is a method: size()
    }
}
```

**Output**

```
Number of marks: 3
Last mark: 90
Courses: 2
```

**The five fixes, and what Java really said:**

| # | Bug | Message from the original code | Fix |
|---|---|---|---|
| 1 | `ArrayList<int>` | `unexpected type` / `required: reference` / `found: int` | `ArrayList<Integer>` |
| 2 | No import for `HashSet` | `cannot find symbol … symbol: class HashSet` | `import java.util.HashSet;` |
| 3 | `marks.length` | `cannot find symbol … symbol: variable length` | `marks.size()` |
| 4 | `marks.get(marks.size())` | Runtime: `IndexOutOfBoundsException: Index 3 out of bounds for length 3` | `marks.get(marks.size() - 1)` |
| 5 | `courses.size` | `cannot find symbol … symbol: variable size` | `courses.size()` |

Fixes 1 and 2 are reported in the first compile; 3 and 5 appear only after those are fixed; 4 compiles fine and crashes at runtime. The duplicate `"CSE110"` is not a bug: that's the point of a set, which is why it prints `Courses: 2`.

> **বাংলায়:** পাঁচটি সংশোধন: `int`-এর বদলে `Integer` (collection-এ object লাগে); `HashSet`-এর import যোগ করা; `length`-এর বদলে `size()`; শেষ index `size() - 1`; আর `size`-এর পরে `()`। প্রথম কম্পাইলে শুধু ১ আর ২ নম্বর error দেখায়, সেগুলো ঠিক করলে ৩ আর ৫ আসে, আর ৪ নম্বর কম্পাইল ঠিকঠাক হয়ে রান করার সময় ক্র্যাশ করে। `"CSE110"` দুইবার যোগ করা ভুল নয়, set নিজেই duplicate বাদ দেয়, তাই `Courses: 2` প্রিন্ট হয়।

---

## Exercise 3: Shop Stock Manager ⭐⭐

**`Exercise3.java`**

```java
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Exercise3 {

    public static void main(String[] args) {

        // 1. Starting stock: product name -> units in stock
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Pen", 50);
        stock.put("Notebook", 30);
        stock.put("Calculator", 8);
        stock.put("Backpack", 5);

        // 2. A customer buys 3 calculators: read, subtract, put back
        int calculators = stock.get("Calculator");
        stock.put("Calculator", calculators - 3);
        System.out.println("Sold 3 Calculators.");

        // 3. A delivery brings 20 more notebooks
        stock.put("Notebook", stock.get("Notebook") + 20);
        System.out.println("Received 20 Notebooks.");

        // 4. Look up a product we have and one we don't
        System.out.println("Pens in stock    : " + stock.getOrDefault("Pen", 0));
        System.out.println("Staplers in stock: " + stock.getOrDefault("Stapler", 0));

        // 5. Add Stapler only if it isn't in the map yet
        if (!stock.containsKey("Stapler")) {
            stock.put("Stapler", 12);
            System.out.println("New product added: Stapler");
        }

        // 6. Alphabetical report: copy into a TreeMap (sorted keys)
        TreeMap<String, Integer> sorted = new TreeMap<>(stock);
        int totalUnits = 0;
        System.out.println();
        System.out.println("=== Stock Report ===");
        for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
            totalUnits = totalUnits + entry.getValue();
        }
        System.out.println("Total units: " + totalUnits);

        // 7. Low-stock warning (fewer than 10 units)
        System.out.println();
        System.out.println("=== Low Stock (under 10) ===");
        for (String product : sorted.keySet()) {
            if (sorted.get(product) < 10) {
                System.out.println(product + " (only " + sorted.get(product) + " left)");
            }
        }
    }
}
```

**Output**

```
Sold 3 Calculators.
Received 20 Notebooks.
Pens in stock    : 50
Staplers in stock: 0
New product added: Stapler

=== Stock Report ===
Backpack : 5
Calculator : 5
Notebook : 50
Pen : 50
Stapler : 12
Total units: 122

=== Low Stock (under 10) ===
Backpack (only 5 left)
Calculator (only 5 left)
```

**Key idea.** A map has no "update" method: you **read** the old value, compute the new one, and `put` it back under the same key, which replaces the old value. `new TreeMap<>(stock)` copies every pair into a map that keeps its keys sorted, so the report comes out alphabetically and always in the same order.

**Another way:** in topic 04 you'll meet `stock.merge("Notebook", 20, Integer::sum)`, which does "read, add, put back" in one call.

> **বাংলায়:** Map-এ আলাদা কোনো "update" মেথড নেই: পুরোনো মান **পড়ো**, নতুন মান হিসাব করো, তারপর একই key দিয়ে আবার `put` করো, তাতে পুরোনো মান বদলে যায়। `new TreeMap<>(stock)` সব জোড়া এমন একটা map-এ কপি করে যেটা key সাজিয়ে রাখে, তাই রিপোর্ট সবসময় বর্ণানুক্রমে একই ক্রমে আসে। টপিক ০৪-এ `stock.merge("Notebook", 20, Integer::sum)` দেখবে, যেটা "পড়া, যোগ করা, রাখা" এক লাইনেই করে।

---

## Exercise 4: Predict the Output ⭐⭐

**Real output**

```
[5, 10, 30]
3
2
true
90
2
null
70
```

**Line by line:**

| Code | List / set / map after it | Why |
|---|---|---|
| four `add` calls | `[10, 20, 30, 40]` | |
| `nums.remove(1)` | `[10, 30, 40]` | `1` is an `int`, so it removes **index** 1 (the 20) |
| `nums.remove(Integer.valueOf(40))` | `[10, 30]` | An `Integer` object removes the **value** 40 |
| `nums.add(0, 5)` | `[5, 10, 30]` | Inserts at index 0; the others shift right |
| `tags` after three adds | `java`, `Java` | Sets are case-sensitive: `"java"` and `"Java"` are different; the second `"java"` is ignored → size `2` |
| `tags.add("JAVA")` | prints `true` | `"JAVA"` is new, so `add` returns `true` |
| `score.put("Rahim", 90)` | `Rahim=90, Karim=70` | Same key: 50 is replaced by 90 → `get` gives `90`, size `2` |
| `score.get("Jabbar")` | prints `null` | No such key; `get` returns `null` (printing `null` is fine, using it as an `int` would crash) |
| `getOrDefault("Jabbar", 0) + score.get("Karim")` | prints `70` | `0 + 70`: both are numbers, so `+` adds |

> **বাংলায়:** `remove(1)`-এ `1` একটা `int`, তাই এটা **index** 1-এর আইটেম (20) মোছে; আর `remove(Integer.valueOf(40))` object দেয় বলে **মান** 40 মোছে। `add(0, 5)` শুরুতে 5 ঢোকায়, তাই শেষে `[5, 10, 30]`। Set case-sensitive, তাই `"java"` আর `"Java"` আলাদা, দ্বিতীয় `"java"` বাদ পড়ে, সাইজ `2`; `"JAVA"` নতুন, তাই `add` দেয় `true`। Map-এ একই key `"Rahim"` দ্বিতীয়বার `put` করায় 50 বদলে 90 হয়েছে, সাইজ `2`। নেই এমন key-এর `get` দেয় `null`। শেষ লাইনে `0 + 70 = 70`।

---

## Exercise 5: Student Result Manager ⭐⭐⭐

**`StudentRecord.java`**

```java
// A student in the Student Result Manager (Exercise 5)
public class StudentRecord {

    private String id;
    private String name;
    private String department;
    private double cgpa;

    public StudentRecord(String id, String name, String department, double cgpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.cgpa = cgpa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getCgpa() {
        return cgpa;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + department + " | " + cgpa;
    }
}
```

**`Exercise5.java`**

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class Exercise5 {

    public static void main(String[] args) {

        // 1. All students, in the order they were admitted
        ArrayList<StudentRecord> students = new ArrayList<>();
        students.add(new StudentRecord("S101", "Sabbir Hossain Robin", "CSE", 3.85));
        students.add(new StudentRecord("S102", "Tanvir Hasan", "EEE", 1.80));
        students.add(new StudentRecord("S103", "Farhana Akter", "CSE", 3.40));
        students.add(new StudentRecord("S104", "Rakib Hossain", "BBA", 2.95));
        students.add(new StudentRecord("S105", "Sadia Islam", "EEE", 3.65));
        students.add(new StudentRecord("S106", "Mehedi Hasan", "CSE", 1.95));

        System.out.println("=== All Students ===");
        for (StudentRecord s : students) {
            System.out.println(s);
        }

        // 2. A map from ID to student, for fast lookup by ID
        HashMap<String, StudentRecord> byId = new HashMap<>();
        for (StudentRecord s : students) {
            byId.put(s.getId(), s);
        }

        // 3. Look up one ID that exists and one that doesn't
        System.out.println();
        System.out.println("=== Search by ID ===");
        String[] searchIds = {"S103", "S999"};
        for (String id : searchIds) {
            if (byId.containsKey(id)) {
                System.out.println(id + " -> " + byId.get(id).getName());
            } else {
                System.out.println(id + " -> No student with ID " + id);
            }
        }

        // 4. How many students in each department (TreeMap: sorted A to Z)
        TreeMap<String, Integer> perDepartment = new TreeMap<>();
        for (StudentRecord s : students) {
            String dept = s.getDepartment();
            perDepartment.put(dept, perDepartment.getOrDefault(dept, 0) + 1);
        }
        System.out.println();
        System.out.println("=== Students per Department ===");
        for (Map.Entry<String, Integer> entry : perDepartment.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // 5. The overall topper
        StudentRecord topper = students.get(0);
        for (StudentRecord s : students) {
            if (s.getCgpa() > topper.getCgpa()) {
                topper = s;
            }
        }
        System.out.println();
        System.out.println("Topper: " + topper.getName() + " (" + topper.getCgpa() + ")");

        // 6. Remove students with CGPA below 2.0 from BOTH the list and the map.
        //    We remove while looping, so we use an Iterator.
        System.out.println();
        System.out.println("=== Probation (CGPA < 2.0) ===");
        Iterator<StudentRecord> it = students.iterator();
        while (it.hasNext()) {
            StudentRecord s = it.next();
            if (s.getCgpa() < 2.0) {
                it.remove();                 // remove from the list
                byId.remove(s.getId());      // keep the map in sync
                System.out.println("Removed: " + s.getName());
            }
        }

        // 7. Unique departments still represented
        HashSet<String> departments = new HashSet<>();
        for (StudentRecord s : students) {
            departments.add(s.getDepartment());
        }

        // 8. Final summary
        System.out.println();
        System.out.println("=== Final List ===");
        for (StudentRecord s : students) {
            System.out.println(s);
        }
        System.out.println("Students in list : " + students.size());
        System.out.println("Students in map  : " + byId.size());
        System.out.println("Departments      : " + departments.size());
        System.out.println("Is S102 still in the map? " + byId.containsKey("S102"));
    }
}
```

**Output**

```
=== All Students ===
S101 | Sabbir Hossain Robin | CSE | 3.85
S102 | Tanvir Hasan | EEE | 1.8
S103 | Farhana Akter | CSE | 3.4
S104 | Rakib Hossain | BBA | 2.95
S105 | Sadia Islam | EEE | 3.65
S106 | Mehedi Hasan | CSE | 1.95

=== Search by ID ===
S103 -> Farhana Akter
S999 -> No student with ID S999

=== Students per Department ===
BBA : 1
CSE : 3
EEE : 2

Topper: Sabbir Hossain Robin (3.85)

=== Probation (CGPA < 2.0) ===
Removed: Tanvir Hasan
Removed: Mehedi Hasan

=== Final List ===
S101 | Sabbir Hossain Robin | CSE | 3.85
S103 | Farhana Akter | CSE | 3.4
S104 | Rakib Hossain | BBA | 2.95
S105 | Sadia Islam | EEE | 3.65
Students in list : 4
Students in map  : 4
Departments      : 3
Is S102 still in the map? false
```

**Key ideas.**

- **Each collection does the job it's best at.** The list keeps admission order, the map answers "who has ID S103?" instantly without a loop, and the set counts unique departments for free.
- **The list and the map hold the *same* objects.** `byId.put(s.getId(), s)` doesn't copy the student; both collections point to one object. But removing it from the list does **not** remove it from the map, so we must call `byId.remove(...)` too. Forgetting this is a classic bug: the sizes would be 4 and 6.
- **The counting pattern** `map.put(key, map.getOrDefault(key, 0) + 1)` is the same one used for word count in `Practice.java`. A `TreeMap` makes the department order alphabetical and predictable.

**Another way:** instead of the `HashSet` in step 7, you could reuse the counting idea and check `perDepartment.size()`, but you'd have to rebuild the counts after removing students. The set is simpler.

> **বাংলায়:** **প্রতিটি collection নিজের সেরা কাজটা করছে:** list ভর্তির ক্রম মনে রাখে, map লুপ ছাড়াই সাথে সাথে বলে দেয় "S103 কে?", আর set আলাদা ডিপার্টমেন্ট গুনে দেয়। খেয়াল করো, list আর map **একই object** ধরে রাখে; `byId.put(s.getId(), s)` স্টুডেন্টের কপি বানায় না। কিন্তু list থেকে মুছলে map থেকে আপনাআপনি মোছে না, তাই `byId.remove(...)` আলাদা করে ডাকতে হয়েছে। এটা ভুলে গেলে সাইজ হতো 4 আর 6, যা একটা ক্লাসিক bug। ডিপার্টমেন্ট গোনার জন্য `map.put(key, map.getOrDefault(key, 0) + 1)` প্যাটার্নটা `Practice.java`-এর word count-এর মতোই, আর `TreeMap` ক্রমটা বর্ণানুক্রমে ও নির্দিষ্ট রাখে।
