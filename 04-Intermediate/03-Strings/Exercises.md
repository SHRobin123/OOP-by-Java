# 03 · Strings: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). An extra class written in the same file must **not** be `public`, and it goes **below** the `Exercise` class that has `main`.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Strings exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি class লাগলে এমন নাম দাও, যে নামে এই ফোল্ডারে আগে থেকে কোনো ফাইল নেই (অথবা class-টি তার নিজের ফাইলে রাখো)। একই ফাইলে বাড়তি class লিখলে সেটা `public` হবে না, আর `main`-ওয়ালা `Exercise` class-এর **নিচে** বসবে। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Student Account Generator ⭐ (Easy)

The university's registration form saved a new student's data exactly as it was typed:

```java
String firstName = "  sabbir ";
String lastName = "HOSSAIN";
String studentId = "261010159";
```

Using **only** String methods (no typing the answers by hand!), print:

```
===== Student Account =====
Full name : Sabbir Hossain
Batch     : 26
Email     : sabbir.hossain.159@student.dsu.edu.bd
Username  : sh159
Email length: 37
```

- **Full name:** spaces removed, first letter of each name capital, the rest small.
- **Batch:** the first 2 digits of the ID.
- **Email:** first name and last name in small letters, then the **last 3 digits** of the ID, then `@student.dsu.edu.bd`.
- **Username:** the first letter of each name (small) + the last 3 digits of the ID.

**Hint:** write a small `static` method `capitalize(String word)` that turns `"sABBIR"` into `"Sabbir"`, and use `substring` for the ID.

> **বাংলায়:** বিশ্ববিদ্যালয়ের রেজিস্ট্রেশন ফর্ম একজন নতুন শিক্ষার্থীর তথ্য ঠিক যেভাবে টাইপ করা হয়েছিল সেভাবেই রেখেছে (বাড়তি স্পেস আর এলোমেলো বড়-ছোট হাতের অক্ষরসহ)। শুধু String method ব্যবহার করে (উত্তর হাতে টাইপ না করে) ওপরের মতো আউটপুট প্রিন্ট করো: পূর্ণ নাম (প্রতিটি নামের প্রথম অক্ষর বড় হাতের), ব্যাচ (আইডির প্রথম ২ অঙ্ক), ইমেইল (ছোট হাতের নাম + আইডির **শেষ ৩ অঙ্ক** + `@student.dsu.edu.bd`) আর ইউজারনেম (দুই নামের প্রথম অক্ষর + আইডির শেষ ৩ অঙ্ক)। **হিন্ট:** `"sABBIR"`-কে `"Sabbir"` বানানোর জন্য একটি ছোট `static` method `capitalize(String word)` লেখো, আর আইডির জন্য `substring` ব্যবহার করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This login check has **5 mistakes**. Two of them stop it from compiling. The other three compile fine but make the program print wrong results or crash. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
public class Exercise2 {
    public static void main(String[] args) {
        String name = "Rafi";
        String grade = 'A';
        String email = "  RAFI@Gmail.com ";
        String savedPassword = "Dhaka@2026";
        String typedPassword = new String("Dhaka@2026");   // pretend this came from a login form

        email.trim().toLowerCase();

        System.out.println("Grade: " + grade);
        System.out.println("Name length: " + name.length);
        System.out.println("Email: " + email);
        System.out.println("Gmail user: " + email.endsWith("@gmail.com"));

        if (typedPassword == savedPassword) {
            System.out.println("Login successful");
        } else {
            System.out.println("Wrong password");
        }

        char last = email.charAt(email.length());
        System.out.println("Last character: " + last);
    }
}
```

When everything is fixed, it should print:

```
Grade: A
Name length: 4
Email: rafi@gmail.com
Gmail user: true
Login successful
Last character: m
```

**Tip:** fix the two compile errors first, run the program, and compare its output with the one above, line by line.

> **বাংলায়:** এই লগইন যাচাইয়ের প্রোগ্রামে **৫টি ভুল** আছে। দুটির কারণে এটা কম্পাইলই হবে না। বাকি তিনটি ঠিকঠাক কম্পাইল হয়, কিন্তু প্রোগ্রাম ভুল ফল দেখায় বা crash করে। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। **টিপ:** আগে দুটি compile error ঠিক করো, তারপর রান করে ওপরের আউটপুটের সাথে লাইন ধরে ধরে মিলিয়ে দেখো।

---

## Exercise 3: Password Strength Checker ⭐⭐ (Medium)

Write a `static` method `checkPassword(String password)` for a banking app. It returns:

- `"INVALID (spaces are not allowed)"` if the password contains a space
- otherwise it checks **5 rules**: at least 8 characters, an uppercase letter, a lowercase letter, a digit, and a special character (anything that is not a letter or a digit)
  - all 5 rules passed: `"STRONG"`
  - 3 or 4 passed: `"MEDIUM (missing: …)"`
  - 0 to 2 passed: `"WEAK (missing: …)"`

The "missing" list names the failed rules, separated by `", "`. Test it with these passwords and print the results with `printf` so the arrows line up:

```
===== Password Checker =====
abc          -> WEAK (missing: 8+ characters, uppercase, digit, special character)
password123  -> MEDIUM (missing: uppercase, special character)
Dhaka2026    -> MEDIUM (missing: special character)
Dhaka@2026   -> STRONG
my pass 1A!  -> INVALID (spaces are not allowed)
```

**Hints:** loop over the password with `charAt(i)`. `Character.isUpperCase(ch)`, `Character.isLowerCase(ch)` and `Character.isDigit(ch)` answer the questions for one `char`. Collect the missing rules in a `StringBuilder`. `%-12s` pads the password to 12 characters.

> **বাংলায়:** একটি ব্যাংকিং অ্যাপের জন্য `static` method `checkPassword(String password)` লেখো। পাসওয়ার্ডে স্পেস থাকলে এটা `"INVALID (spaces are not allowed)"` ফেরত দেবে। নইলে ৫টি নিয়ম যাচাই করবে: কমপক্ষে ৮ অক্ষর, একটি বড় হাতের অক্ষর, একটি ছোট হাতের অক্ষর, একটি অঙ্ক, আর একটি বিশেষ চিহ্ন (যা অক্ষরও নয়, অঙ্কও নয়)। ৫টিই পূরণ হলে `"STRONG"`, ৩–৪টি হলে `"MEDIUM (missing: …)"`, আর ০–২টি হলে `"WEAK (missing: …)"`; "missing" তালিকায় যে নিয়মগুলো পূরণ হয়নি সেগুলোর নাম থাকবে। ওপরের পাসওয়ার্ডগুলো দিয়ে পরীক্ষা করো আর `printf` দিয়ে প্রিন্ট করো, যাতে তীরচিহ্নগুলো এক লাইনে মেলে। **হিন্ট:** `charAt(i)` দিয়ে loop চালাও; `Character.isUpperCase`, `isLowerCase`, `isDigit` একটি `char` সম্পর্কে উত্তর দেয়; না-মেলা নিয়মগুলো `StringBuilder`-এ জমাও।

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
public class Exercise4 {
    public static void main(String[] args) {
        String a = "Java";
        String b = "Java";
        String c = new String("Java");
        String d = c;
        String part = "Ja";
        String e = part + "va";

        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(c == d);
        System.out.println(a == e);
        System.out.println(a.equals(e));

        String course = "oop";
        course.toUpperCase();
        System.out.println(course);
        course = course.toUpperCase() + " in Java";
        System.out.println(course);

        System.out.println("Java".compareTo("Jab"));
        System.out.println("CSE".length() + "EEE".length());
        System.out.println("" + 3 + 4);
        System.out.println("hello".indexOf("l") + "hello".lastIndexOf("l"));
        System.out.println("Bangladesh".substring(4, 7));
    }
}
```

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: there are traps about the string pool, immutability, and when `+` means "add" and when it means "join". 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান: string pool, immutability, আর `+` কখন "যোগ" আর কখন "জোড়া লাগানো" বোঝায়, এসব নিয়ে ফাঁদ আছে!

---

## Exercise 5: Social Media Comment Moderator ⭐⭐⭐ (Challenging)

You are building the comment filter of **CampusConnect**. Start with these comments and bad words:

```java
String[] comments = {
    "Great explanation of static and final, @rafi! Thanks a lot",
    "This is STUPID. Who wrote this?",
    "    ",
    "@mitu @arif don't be an idiot, read the docs",
    "Short and sweet"
};
String[] badWords = {"stupid", "idiot"};
```

Write these `static` methods:

1. `censor(String comment, String[] badWords)`: replaces every bad word with stars of the **same length**, **whatever its capitalisation** (`STUPID`, `Stupid` and `stupid` are all caught). Everything else stays exactly as it was. *Hint:* search in `comment.toLowerCase()`, but change a `StringBuilder` copy of the original with `setCharAt`. `indexOf(word, fromIndex)` finds the next match.
2. `countMentions(String comment)`: counts words that start with `@` and have at least one more character.
3. `preview(String text, int maxLength)`: returns the text unchanged if it's short enough, otherwise its first `maxLength` characters followed by `"..."`.

In `main`, strip each comment. A blank comment is removed. For every other comment, print its number, its mention count and a 35-character preview of the **censored** text, using `printf`. Finally print a summary with `String.format`:

```
===== Comment Moderator =====
#1 | mentions: 1 | Great explanation of static and fin...
#2 | mentions: 0 | This is ******. Who wrote this?
#3 | removed (blank comment)
#4 | mentions: 2 | @mitu @arif don't be an *****, read...
#5 | mentions: 0 | Short and sweet
Total: 5 | Shown: 4 | Censored: 2 | Removed: 1
```

(A comment counts as "censored" if `censor` changed it. How can you tell? Compare the result with the original using `equals`.)

> **বাংলায়:** তুমি **CampusConnect**-এর কমেন্ট ফিল্টার বানাচ্ছ। তিনটি `static` method লেখো: (১) `censor`: প্রতিটি খারাপ শব্দকে **একই দৈর্ঘ্যের** তারকাচিহ্ন দিয়ে ঢেকে দেবে, শব্দটা বড় বা ছোট যে হাতেই লেখা থাকুক (`STUPID`, `Stupid`, `stupid` সবই ধরা পড়বে), আর বাকি লেখা হুবহু আগের মতো থাকবে। *হিন্ট:* খোঁজো `comment.toLowerCase()`-এর ভেতরে, কিন্তু বদলাও মূল লেখার একটি `StringBuilder` কপিতে, `setCharAt` দিয়ে; `indexOf(word, fromIndex)` পরের মিলটা খুঁজে দেয়। (২) `countMentions`: `@` দিয়ে শুরু হওয়া শব্দ গুনবে। (৩) `preview`: লেখা ছোট হলে যেমন আছে তেমন, বড় হলে প্রথম `maxLength`টি অক্ষর আর তারপর `"..."`। `main`-এ প্রতিটি কমেন্ট strip করো; blank কমেন্ট বাদ যাবে, বাকিগুলোর নম্বর, mention সংখ্যা আর censor করা লেখার ৩৫ অক্ষরের preview `printf` দিয়ে প্রিন্ট করো। শেষে `String.format` দিয়ে একটি সারসংক্ষেপ দেখাও। কোনো কমেন্ট censor হয়েছে কি না বুঝতে ফলাফলকে মূল লেখার সাথে `equals` দিয়ে তুলনা করো।
