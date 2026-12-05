# 03 · Strings: Solutions

⚠️ **Spoiler warning.** Attempt each exercise on your own **before** reading its solution. Struggling with a problem first is where most of the learning happens. If you're stuck, re-read the README section that matches the exercise, try again, and only then come here. There is often more than one correct answer: if yours works and follows the rules, it's fine.

> **বাংলায়:** ⚠️ **সাবধান, এখানে সমাধান আছে।** প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো, তারপর সমাধান দেখো। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। আটকে গেলে README-এর সংশ্লিষ্ট অংশ আবার পড়ো, আবার চেষ্টা করো, তারপরই কেবল এখানে এসো। একটি সমস্যার প্রায়ই একাধিক সঠিক সমাধান থাকে: তোমারটা যদি ঠিকমতো চলে আর নিয়ম মানে, তাহলে সেটাও সঠিক।

---

## Exercise 1: Student Account Generator ⭐

### Solution: `Exercise1.java`

```java
public class Exercise1 {

    public static void main(String[] args) {
        String firstName = "  sabbir ";
        String lastName = "HOSSAIN";
        String studentId = "261010159";

        // 1. Clean the input: remove spaces, then fix the capital letters
        String first = capitalize(firstName.strip());   // "Sabbir"
        String last = capitalize(lastName.strip());     // "Hossain"
        String fullName = first + " " + last;

        // 2. Cut pieces out of the ID with substring()
        String batch = studentId.substring(0, 2);                          // "26"
        String lastThree = studentId.substring(studentId.length() - 3);    // "159"

        // 3. Build the email and the username
        String email = first.toLowerCase() + "." + last.toLowerCase() + "." + lastThree
                + "@student.dsu.edu.bd";
        String username = ("" + first.charAt(0) + last.charAt(0)).toLowerCase() + lastThree;

        System.out.println("===== Student Account =====");
        System.out.println("Full name : " + fullName);
        System.out.println("Batch     : " + batch);
        System.out.println("Email     : " + email);
        System.out.println("Username  : " + username);
        System.out.println("Email length: " + email.length());
    }

    // "sABBIR" -> "Sabbir": first letter upper case, the rest lower case
    public static String capitalize(String word) {
        return word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
    }
}
```

### Output

```
===== Student Account =====
Full name : Sabbir Hossain
Batch     : 26
Email     : sabbir.hossain.159@student.dsu.edu.bd
Username  : sh159
Email length: 37
```

### Key idea

Every value is **derived** from the three input strings, so the program works for any student. `strip()` removes the extra spaces, and the `capitalize` helper combines `substring(0, 1).toUpperCase()` (the first letter) with `substring(1).toLowerCase()` (the rest). `substring(0, 2)` takes the first two digits of the ID, and `substring(length() - 3)` the last three, without needing to know how long the ID is. For the username, `"" + first.charAt(0) + last.charAt(0)` starts with an empty String so that `+` **joins** the two `char`s instead of adding their character codes.

**Alternative:** `Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase()` also works for `capitalize`.

> **বাংলায়:** প্রতিটি মান তিনটি ইনপুট string থেকে **হিসাব করে** বের করা হয়েছে, তাই প্রোগ্রামটি যেকোনো ছাত্র-ছাত্রীর জন্য কাজ করবে। `strip()` বাড়তি স্পেস মোছে, আর `capitalize` method `substring(0, 1).toUpperCase()` (প্রথম অক্ষর) আর `substring(1).toLowerCase()` (বাকিটা) জোড়া লাগায়। `substring(0, 2)` আইডির প্রথম দুই অঙ্ক নেয়, আর `substring(length() - 3)` শেষ তিন অঙ্ক, আইডি কত লম্বা তা না জেনেই। ইউজারনেমে `"" + first.charAt(0) + last.charAt(0)` লেখার শুরুতে খালি String রাখা হয়েছে, যাতে `+` দুটি `char`-এর character code যোগ না করে, বরং **জোড়া লাগায়**।
>
> **বিকল্প উপায়:** `capitalize`-এর জন্য `Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase()` লিখলেও চলবে।

---

## Exercise 2: Find and Fix the Bugs ⭐

### The 5 mistakes

| # | Line | What happens | Fix |
|---|---|---|---|
| 1 | `String grade = 'A';` | Compile error: `incompatible types: char cannot be converted to String` | Double quotes: `"A"` |
| 2 | `name.length` | Compile error: `cannot find symbol` / `symbol: variable length` | `name.length()` |
| 3 | `email.trim().toLowerCase();` | Compiles, but the new string is thrown away: the program prints `Email:   RAFI@Gmail.com ` and `Gmail user: false` | Save it: `email = email.trim().toLowerCase();` |
| 4 | `typedPassword == savedPassword` | Compiles, but prints `Wrong password`: `new String(…)` is a different object | `typedPassword.equals(savedPassword)` |
| 5 | `email.charAt(email.length())` | Crashes: `java.lang.StringIndexOutOfBoundsException: Index 17 out of bounds for length 17` (with the untrimmed email) | The last index is `email.length() - 1` |

### Solution: `Exercise2.java`

```java
public class Exercise2 {
    public static void main(String[] args) {
        String name = "Rafi";
        String grade = "A";                                // FIX 1: a String needs double quotes ('A' is a char)
        String email = "  RAFI@Gmail.com ";
        String savedPassword = "Dhaka@2026";
        String typedPassword = new String("Dhaka@2026");   // pretend this came from a login form

        email = email.trim().toLowerCase();                // FIX 3: strings are immutable; save the NEW string

        System.out.println("Grade: " + grade);
        System.out.println("Name length: " + name.length());   // FIX 2: length() is a method, it needs ()
        System.out.println("Email: " + email);
        System.out.println("Gmail user: " + email.endsWith("@gmail.com"));

        if (typedPassword.equals(savedPassword)) {         // FIX 4: compare the TEXT with equals(), not ==
            System.out.println("Login successful");
        } else {
            System.out.println("Wrong password");
        }

        char last = email.charAt(email.length() - 1);      // FIX 5: the last index is length() - 1
        System.out.println("Last character: " + last);
    }
}
```

### Output

```
Grade: A
Name length: 4
Email: rafi@gmail.com
Gmail user: true
Login successful
Last character: m
```

### Key idea

The two compile errors are about **types**: `'A'` is a `char`, `"A"` is a `String`, and `length()` is a method that needs brackets. The three runtime bugs are the classic String traps: strings are **immutable** (a method's result must be saved), `==` compares **objects** while `equals()` compares **text**, and indexes run from `0` to `length() - 1`. Notice how bug 3 also caused a wrong `Gmail user: false`: one unsaved result can break several later lines.

> **বাংলায়:** দুটি compile error **টাইপ** নিয়ে: `'A'` হলো `char`, `"A"` হলো `String`, আর `length()` একটি method, তাই ব্র্যাকেট লাগে। বাকি তিনটি হলো String-এর পরিচিত ফাঁদ: string **immutable** (method-এর ফলাফল রাখতে হয়), `==` **object** তুলনা করে কিন্তু `equals()` **লেখা** তুলনা করে, আর index চলে `0` থেকে `length() - 1` পর্যন্ত। খেয়াল করো, ৩ নম্বর ভুলের কারণে `Gmail user: false`-ও ভুল এসেছিল: একটি ফলাফল না রাখলে পরের কয়েকটি লাইনও ভুল হয়ে যায়।

---

## Exercise 3: Password Strength Checker ⭐⭐

### Solution: `Exercise3.java`

```java
public class Exercise3 {

    public static void main(String[] args) {
        String[] passwords = {"abc", "password123", "Dhaka2026", "Dhaka@2026", "my pass 1A!"};

        System.out.println("===== Password Checker =====");
        for (int i = 0; i < passwords.length; i++) {
            System.out.printf("%-12s -> %s%n", passwords[i], checkPassword(passwords[i]));
        }
    }

    public static String checkPassword(String password) {
        if (password.contains(" ")) {
            return "INVALID (spaces are not allowed)";
        }

        boolean longEnough = password.length() >= 8;
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        // Look at every character, one by one
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSpecial = true;          // not a letter and not a digit
            }
        }

        // Collect the missing rules in a StringBuilder
        StringBuilder missing = new StringBuilder();
        int score = 0;
        if (longEnough) { score++; } else { missing.append("8+ characters, "); }
        if (hasUpper)   { score++; } else { missing.append("uppercase, "); }
        if (hasLower)   { score++; } else { missing.append("lowercase, "); }
        if (hasDigit)   { score++; } else { missing.append("digit, "); }
        if (hasSpecial) { score++; } else { missing.append("special character, "); }

        if (score == 5) {
            return "STRONG";                // nothing is missing
        }
        String level;
        if (score >= 3) {
            level = "MEDIUM";
        } else {
            level = "WEAK";
        }

        // Remove the last ", " (2 characters) before showing the list
        missing.setLength(missing.length() - 2);
        return level + " (missing: " + missing + ")";
    }
}
```

### Output

```
===== Password Checker =====
abc          -> WEAK (missing: 8+ characters, uppercase, digit, special character)
password123  -> MEDIUM (missing: uppercase, special character)
Dhaka2026    -> MEDIUM (missing: special character)
Dhaka@2026   -> STRONG
my pass 1A!  -> INVALID (spaces are not allowed)
```

### Key idea

The method looks at **one character at a time** with `charAt(i)` and sets a `boolean` flag for each kind of character it finds. The `if / else if / else` chain sorts every character into exactly one group; anything that is not upper case, lower case or a digit is "special". The space check comes **first**, so a password with spaces is rejected immediately. Each failed rule appends text to a `StringBuilder`, and `setLength(length() - 2)` cuts off the final `", "` before the list is shown.

**Alternative:** instead of removing the last `", "`, you can add the separator **before** each item except the first (as `Main.java` does with the hashtags).

> **বাংলায়:** method-টি `charAt(i)` দিয়ে **একবারে একটি অক্ষর** দেখে, আর যে ধরনের অক্ষর পায় তার জন্য একটি `boolean` flag `true` করে। `if / else if / else` প্রতিটি অক্ষরকে ঠিক একটি দলে ফেলে; যা বড় হাতের, ছোট হাতের বা অঙ্ক নয়, সেটাই "special"। স্পেস যাচাই হয় **সবার আগে**, তাই স্পেসওয়ালা পাসওয়ার্ড সাথে সাথে বাতিল হয়। প্রতিটি না-মেলা নিয়ম `StringBuilder`-এ যোগ হয়, আর তালিকা দেখানোর আগে `setLength(length() - 2)` শেষের বাড়তি `", "` কেটে দেয়।
>
> **বিকল্প উপায়:** শেষের `", "` মোছার বদলে প্রথমটি বাদে প্রতিটি আইটেমের **আগে** separator বসাতে পারো (যেমন `Main.java` হ্যাশট্যাগের বেলায় করেছে)।

---

## Exercise 4: Predict the Output ⭐⭐

### Actual output

```
true
false
true
false
true
oop
OOP in Java
20
6
34
5
lad
```

### Explanation, line by line

| Code | Output | Why |
|---|---|---|
| `a == b` | `true` | Both are the **same literal**, so they share one object from the string pool |
| `a == c` | `false` | `new String(…)` always creates a separate object |
| `c == d` | `true` | `d = c` copies the reference: both variables point to the same object |
| `a == e` | `false` | `part + "va"` uses a variable, so it's built **at runtime**: a new object |
| `a.equals(e)` | `true` | Same text, and that's what `equals()` compares |
| `course` after `course.toUpperCase();` | `oop` | Immutable: the result was not saved |
| `course = course.toUpperCase() + " in Java"` | `OOP in Java` | This time the new string is saved |
| `"Java".compareTo("Jab")` | `20` | First difference at index 2: `'v'` (118) − `'b'` (98) = 20 |
| `"CSE".length() + "EEE".length()` | `6` | Two `int`s: 3 + 3 is **added** |
| `"" + 3 + 4` | `34` | Starts with a String, so each `+` **joins**: `"3"`, then `"34"` |
| `"hello".indexOf("l") + "hello".lastIndexOf("l")` | `5` | 2 + 3, two `int`s added |
| `"Bangladesh".substring(4, 7)` | `lad` | Indexes 4, 5, 6 (7 is excluded) |

### Key idea

`==` tells you whether two variables point to the **same object**, which depends on *how* the strings were created (pool literal, `new`, built at runtime). That's exactly why you should compare text with `equals()`. And `+` works left to right: once a String is involved it joins, but between two numbers it adds.

> **বাংলায়:** `==` বলে দুটি variable **একই object**-কে নির্দেশ করছে কি না, আর সেটা নির্ভর করে string কীভাবে তৈরি হয়েছে তার ওপর (pool-এর literal, `new`, নাকি প্রোগ্রাম চলার সময় তৈরি)। ঠিক এই কারণেই লেখা তুলনা করবে `equals()` দিয়ে। আর `+` কাজ করে বাম থেকে ডানে: একবার String চলে এলে সে জোড়া লাগায়, কিন্তু দুটি সংখ্যার মাঝে যোগ করে। এজন্য `"CSE".length() + "EEE".length()` হয় `6`, কিন্তু `"" + 3 + 4` হয় `34`।

---

## Exercise 5: Social Media Comment Moderator ⭐⭐⭐

### Solution: `Exercise5.java`

```java
public class Exercise5 {

    public static final int PREVIEW_LENGTH = 35;

    public static void main(String[] args) {
        String[] comments = {
            "Great explanation of static and final, @rafi! Thanks a lot",
            "This is STUPID. Who wrote this?",
            "    ",
            "@mitu @arif don't be an idiot, read the docs",
            "Short and sweet"
        };
        String[] badWords = {"stupid", "idiot"};

        int shown = 0;
        int censoredCount = 0;
        int removed = 0;

        System.out.println("===== Comment Moderator =====");
        for (int i = 0; i < comments.length; i++) {
            String comment = comments[i].strip();

            if (comment.isEmpty()) {               // it was blank before strip()
                System.out.println("#" + (i + 1) + " | removed (blank comment)");
                removed++;
                continue;
            }

            String safe = censor(comment, badWords);
            if (!safe.equals(comment)) {           // something was replaced
                censoredCount++;
            }
            shown++;

            System.out.printf("#%d | mentions: %d | %s%n", i + 1, countMentions(safe), preview(safe, PREVIEW_LENGTH));
        }

        System.out.println(String.format("Total: %d | Shown: %d | Censored: %d | Removed: %d",
                comments.length, shown, censoredCount, removed));
    }

    // Replaces every bad word (in any upper/lower case) with stars of the same length.
    public static String censor(String comment, String[] badWords) {
        StringBuilder result = new StringBuilder(comment);   // a copy we are allowed to change
        String lower = comment.toLowerCase();                // search in lower case only

        for (int b = 0; b < badWords.length; b++) {
            String bad = badWords[b];
            int index = lower.indexOf(bad);
            while (index != -1) {
                for (int k = 0; k < bad.length(); k++) {
                    result.setCharAt(index + k, '*');
                }
                index = lower.indexOf(bad, index + bad.length());   // look for the next one
            }
        }
        return result.toString();
    }

    // Counts words like "@rafi" (an '@' followed by at least one character).
    public static int countMentions(String comment) {
        String[] words = comment.split(" ");
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].startsWith("@") && words[i].length() > 1) {
                count++;
            }
        }
        return count;
    }

    // Cuts long text and adds "..." so every line stays short.
    public static String preview(String text, int maxLength) {
        if (text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength) + "...";
    }
}
```

### Output

```
===== Comment Moderator =====
#1 | mentions: 1 | Great explanation of static and fin...
#2 | mentions: 0 | This is ******. Who wrote this?
#3 | removed (blank comment)
#4 | mentions: 2 | @mitu @arif don't be an *****, read...
#5 | mentions: 0 | Short and sweet
Total: 5 | Shown: 4 | Censored: 2 | Removed: 1
```

### Key idea

The tricky part is `censor`. Searching must ignore case, but the output must keep the original capital letters of everything that isn't a bad word. The solution uses **two** strings side by side: `lower` (a lower-case copy, used only for **searching**) and `result` (a `StringBuilder` copy of the original, used only for **changing**). For ordinary English letters, `toLowerCase()` keeps every character at the same index, so a match found at index `i` in `lower` is also at index `i` in `result`. `setCharAt` then replaces the letters one by one, and `indexOf(bad, index + bad.length())` continues the search **after** the current match, so the `while` loop finds every occurrence and stops when `indexOf` returns `-1`.

The rest is careful use of the methods from this topic: `strip()` + `isEmpty()` to drop blank comments, `equals()` to detect whether censoring changed anything, `substring` + `"..."` for previews, `split` + `startsWith` for mentions, and `printf` / `String.format` for the report.

**Alternative:** `comment.replaceAll("(?i)stupid", "******")` can censor case-insensitively in one line, but it uses *regular expressions*, a mini-language you haven't learned yet. The loop shows what really happens.

> **বাংলায়:** কঠিন অংশ হলো `censor`। খোঁজার সময় বড়-ছোট হাতের পার্থক্য উপেক্ষা করতে হবে, কিন্তু আউটপুটে খারাপ শব্দ ছাড়া বাকি সবকিছুর আসল বড় হাতের অক্ষর রেখে দিতে হবে। তাই সমাধানে পাশাপাশি **দুটি** লেখা ব্যবহার হয়েছে: `lower` (ছোট হাতের কপি, শুধু **খোঁজার** জন্য) আর `result` (মূল লেখার `StringBuilder` কপি, শুধু **বদলানোর** জন্য)। সাধারণ ইংরেজি অক্ষরের ক্ষেত্রে `toLowerCase()` প্রতিটি অক্ষরকে একই index-এ রাখে, তাই `lower`-এ index `i`-তে পাওয়া মিল `result`-এও index `i`-তেই আছে। এরপর `setCharAt` অক্ষরগুলো একে একে বদলায়, আর `indexOf(bad, index + bad.length())` বর্তমান মিলের **পর** থেকে আবার খোঁজে; ফলে `while` loop প্রতিটি মিল খুঁজে পায় এবং `indexOf` `-1` দিলে থামে।
>
> বাকিটা এই টপিকের method-গুলোর যত্নশীল ব্যবহার: blank কমেন্ট বাদ দিতে `strip()` + `isEmpty()`, censor কিছু বদলেছে কি না বুঝতে `equals()`, preview-এর জন্য `substring` + `"..."`, mention গুনতে `split` + `startsWith`, আর রিপোর্টের জন্য `printf` / `String.format`।
>
> **বিকল্প উপায়:** `comment.replaceAll("(?i)stupid", "******")` এক লাইনেই case উপেক্ষা করে censor করতে পারে, কিন্তু এটা *regular expression* নামের একটি ছোট ভাষা ব্যবহার করে, যা তুমি এখনো শেখোনি। loop-ওয়ালা সমাধানটা দেখায় ভেতরে আসলে কী ঘটে।
