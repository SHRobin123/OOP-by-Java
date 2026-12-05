# 03 · Strings

**Roadmap:** 04-Intermediate → 02-Interfaces → **03-Strings** → 04-Exception-Handling → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: the sign-up form and first post of a social app |
| `UserValidator.java` | The utility class used by `Main.java`: checks usernames and emails |
| `Practice.java` | Five more examples: bank statement, student names, receipt, comments, StringBuilder |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need the String class?

Almost every real program works with **text**: names, student IDs, emails, passwords, product names, posts, comments, receipts. And it has to do the same jobs with that text again and again:

- **clean** it: `"  Rafi  "` → `"Rafi"`
- **check** it: does this email contain an `@`? Is this username long enough?
- **compare** it: is this username already taken? Is the password correct?
- **search** it: where are the hashtags in this post?
- **cut** it: show only the last 4 digits of an account number
- **build** and **format** it: a receipt with neat columns

Writing all of that yourself, character by character, would be long and full of bugs. Java's **`String`** class gives you ready-made, well-tested methods for every one of these jobs, plus **`StringBuilder`** for building long text efficiently and **`String.format`** / **`printf`** for neat output.

> **বাংলায়:** প্রায় সব বাস্তব প্রোগ্রামই **লেখা (text)** নিয়ে কাজ করে: নাম, স্টুডেন্ট আইডি, ইমেইল, পাসওয়ার্ড, পণ্যের নাম, পোস্ট, কমেন্ট, রসিদ। আর এই লেখা নিয়ে বারবার একই ধরনের কাজ করতে হয়: **পরিষ্কার করা** (বাড়তি স্পেস বাদ দেওয়া), **যাচাই করা** (ইমেইলে `@` আছে কি না), **তুলনা করা** (ইউজারনেম আগেই নেওয়া কি না, পাসওয়ার্ড ঠিক কি না), **খোঁজা** (পোস্টে হ্যাশট্যাগ কোথায়), **কেটে নেওয়া** (অ্যাকাউন্ট নম্বরের শেষ ৪ অঙ্ক) আর সুন্দর করে **সাজিয়ে লেখা** (রসিদ)। এসব নিজে অক্ষর ধরে ধরে লিখতে গেলে কোড লম্বা হবে আর ভুলে ভরা থাকবে। জাভার **`String`** class প্রতিটি কাজের জন্য তৈরি ও পরীক্ষিত method দেয়; সাথে আছে লম্বা লেখা দক্ষভাবে বানানোর জন্য **`StringBuilder`**, আর সুন্দর আউটপুটের জন্য **`String.format`** / **`printf`**।

---

## 2. A real-world example: signing up on a social app

Think about what happens when you create an account on a social app and write your first post. Behind the screen, the app does a lot of string work:

| What the app does | Example | String tool |
|---|---|---|
| Removes the extra spaces you typed | `"  Rafi_Dev99  "` → `"Rafi_Dev99"` | `trim()` / `strip()` |
| Stores your email in lower case | `"Rafi.Ahmed@Gmail.COM"` → `"rafi.ahmed@gmail.com"` | `toLowerCase()` |
| Checks the username's length | between 3 and 15 characters | `length()` |
| Checks the email has exactly one `@` | `"mitu@@yahoo.com"` is rejected | `indexOf()`, `lastIndexOf()` |
| Checks whether the username is taken | compares it with existing names | `equals()` |
| Finds the hashtags in your post | `"#Java"`, `"#OOP"` | `split()`, `startsWith()` |
| Shows a neat profile card | aligned columns | `StringBuilder`, `String.format()` |

That's exactly what `Main.java` does.

> **বাংলায়:** কোনো সোশ্যাল অ্যাপে অ্যাকাউন্ট খুলে প্রথম পোস্ট লেখার সময় পর্দার আড়ালে অ্যাপটি অনেক string-এর কাজ করে: তোমার টাইপ করা বাড়তি স্পেস মুছে ফেলে, ইমেইল ছোট হাতের অক্ষরে রাখে, ইউজারনেমের দৈর্ঘ্য যাচাই করে, ইমেইলে ঠিক একটি `@` আছে কি না দেখে, ইউজারনেম আগেই কেউ নিয়েছে কি না তুলনা করে, পোস্ট থেকে হ্যাশট্যাগ খুঁজে বের করে, আর সুন্দর একটি প্রোফাইল কার্ড দেখায়। `Main.java` ঠিক এই কাজগুলোই করে।

---

## 3. What is a String?

A `String` is an **object** of the class `String` that holds a **sequence of characters**. The class lives in the package `java.lang`, so you never need to import it.

```java
String name = "RAFI";
```

```
 index:   0    1    2    3
        ┌────┬────┬────┬────┐
        │ R  │ A  │ F  │ I  │      name.length() is 4
        └────┴────┴────┴────┘      the last index is 3 (length - 1)
```

Three facts to remember:

| Fact | What it means |
|---|---|
| `String` is a **class** | Every string is an object with methods: `name.length()`, `name.toUpperCase()` |
| `String` is a **`final` class** | Nobody can extend it (you saw this in 01-Static-and-Final) |
| Strings are **immutable** | Once a String object is created, its characters can **never** change |

Like arrays, the characters are numbered from **0**, so the last one is at `length() - 1`.

> **বাংলায়:** `String` হলো `String` class-এর একটি **object**, যার ভেতরে থাকে পরপর কিছু **অক্ষর (character)**। এই class `java.lang` package-এ থাকে, তাই কখনো import করতে হয় না। তিনটি জিনিস মনে রাখো: (১) `String` একটি **class**, তাই প্রতিটি string একটি object, যার method আছে (`name.length()`); (২) এটা একটি **`final` class**, কেউ একে extend করতে পারে না (01-Static-and-Final-এ দেখেছ); (৩) String **immutable**, অর্থাৎ একবার তৈরি হলে এর অক্ষর **কখনো** বদলানো যায় না। array-এর মতোই অক্ষরের নম্বর (index) শুরু হয় **0** থেকে, তাই শেষ অক্ষরের index হলো `length() - 1`।

---

## 4. How Strings work

### 4.1 Creating strings

```java
String course = "OOP";                  // a string literal: the normal way
String copy = new String("OOP");        // works, but creates an extra object (rarely needed)
String empty = "";                      // an empty string: length 0
```

Always prefer the literal form `"…"`. You'll see in 4.3 why `new String(…)` behaves differently.

> **বাংলায়:** string তৈরির স্বাভাবিক উপায় হলো literal: `String course = "OOP";`। `new String("OOP")` লিখলেও চলে, কিন্তু এতে অকারণে একটি বাড়তি object তৈরি হয়। সবসময় literal ব্যবহার করো; ৪.৩-এ দেখবে `new String(…)` কেন আলাদা আচরণ করে। `""` হলো খালি string, যার দৈর্ঘ্য 0।

### 4.2 Immutability: methods return a NEW string

No String method ever changes the original string. Methods like `toUpperCase()`, `trim()` and `replace()` build a **new** String and **return** it. If you don't save the result, it's lost:

```java
String name = "rafi";
name.toUpperCase();                 // a new "RAFI" is made... and thrown away
System.out.println(name);           // rafi

name = name.toUpperCase();          // save the new string in the variable
System.out.println(name);           // RAFI
```

```
before:   name ──► "rafi"
after:    name ──► "RAFI"      "rafi" still exists unchanged (until Java cleans it up)
```

`name = name.toUpperCase();` doesn't change the old object: it makes the **variable** point to a new one.

**Why did Java's designers do this?** Because many variables can safely share one String object. If Rahim's code could change the text `"Java"`, every other variable pointing to it would suddenly change too. Immutable strings are also safe to pass around: a username or file name that has already been checked can't be secretly changed afterwards.

> **বাংলায়:** String-এর কোনো method মূল string-কে কখনো বদলায় না। `toUpperCase()`, `trim()`, `replace()`-এর মতো method একটি **নতুন** String বানিয়ে **ফেরত দেয়**। ফলাফলটা কোনো variable-এ না রাখলে সেটা হারিয়ে যায়। `name = name.toUpperCase();` লিখলে পুরোনো object বদলায় না; বরং **variable**-টি নতুন object-কে নির্দেশ করতে শুরু করে।
>
> **জাভা এমন করল কেন?** কারণ তাহলে অনেকগুলো variable নিরাপদে একই String object ভাগ করে নিতে পারে। কেউ যদি `"Java"` লেখাটা বদলে দিতে পারত, তাহলে সেটার দিকে নির্দেশ করা বাকি সব variable-ও হঠাৎ বদলে যেত। immutable হওয়ায় string এক জায়গা থেকে আরেক জায়গায় পাঠানোও নিরাপদ: একবার যাচাই করা ইউজারনেম বা ফাইলের নাম পরে কেউ গোপনে বদলে দিতে পারে না।

### 4.3 The string pool

Java keeps a special area of memory called the **string pool**. Every string **literal** goes there, and identical literals **share one object**:

```java
String a = "Java";
String b = "Java";               // same literal: Java reuses the pooled object
String c = new String("Java");   // new: always a brand-new object outside the pool
```

```
              string pool
            ┌────────────┐
  a ──────► │   "Java"   │ ◄────── b          a == b       → true   (same object)
            └────────────┘
            ┌────────────┐
  c ──────► │   "Java"   │                    a == c       → false  (different objects)
            └────────────┘                    a.equals(c)  → true   (same text)
```

Sharing is only safe **because** strings are immutable: nobody can change the pooled `"Java"` behind `a`'s back.

Strings that are **built while the program runs** (with `+` and a variable, with `new`, by methods such as `toLowerCase()` that change the text, or typed by a user) are usually new objects, not pooled ones. You can't easily tell which is which, so `==` is not reliable for strings. Which brings us to…

> **বাংলায়:** জাভা মেমরিতে **string pool** নামে একটি বিশেষ জায়গা রাখে। প্রতিটি string **literal** সেখানে যায়, আর হুবহু একই literal **একটাই object** ভাগ করে নেয়। তাই `a` আর `b` একই object-কে নির্দেশ করে। কিন্তু `new String("Java")` সবসময় pool-এর বাইরে একদম নতুন object বানায়। এই ভাগাভাগি নিরাপদ শুধু এজন্য যে string immutable: কেউ `a`-এর অজান্তে pool-এর `"Java"` বদলে দিতে পারে না।
>
> প্রোগ্রাম চলার সময় **যে string তৈরি হয়** (variable-এর সাথে `+`, `new`, লেখা বদলে দেয় এমন method যেমন `toLowerCase()`, বা ইউজারের টাইপ করা লেখা), সেগুলো সাধারণত pool-এর নয়, নতুন object। কোনটা কোথা থেকে এল তা সহজে বোঝা যায় না, তাই string-এর ক্ষেত্রে `==` নির্ভরযোগ্য নয়।

### 4.4 Comparing: `==` vs `equals()` vs `equalsIgnoreCase()`

```java
String saved = "rafi_dev99";
String typed = "  Rafi_Dev99  ".trim().toLowerCase();   // built at runtime

typed == saved                   // false: two different objects
typed.equals(saved)              // true:  same characters
"RAFI_DEV99".equalsIgnoreCase(typed)   // true: same letters, case ignored
```

- `==` asks: *"are these the **same object** in memory?"*
- `equals()` asks: *"do they contain the **same text**?"* That's almost always what you want.
- `equalsIgnoreCase()` asks the same, but treats `A` and `a` as equal. Good for emails and usernames; **never** for passwords.

> **বাংলায়:** `==` জিজ্ঞেস করে, "এরা কি মেমরিতে **একই object**?" আর `equals()` জিজ্ঞেস করে, "এদের ভেতরে কি **একই লেখা** আছে?" string তুলনায় প্রায় সবসময় তোমার দরকার `equals()`। `equalsIgnoreCase()` একই কাজ করে, তবে বড় হাতের `A` আর ছোট হাতের `a`-কে সমান ধরে। ইমেইল বা ইউজারনেমের জন্য এটা ভালো, কিন্তু পাসওয়ার্ডের জন্য **কখনো** নয়।

### 4.5 Length and single characters: `length()`, `charAt()`

```java
String name = "Rafi";
name.length()         // 4
name.charAt(0)        // 'R'  (a char, in single quotes)
name.charAt(1)        // 'a'
name.charAt(name.length() - 1)   // 'i': the LAST character
name.charAt(4)        // ✗ crash: StringIndexOutOfBoundsException
```

Careful: for a String it's `length()` **with** brackets (a method). For an array it's `length` **without** brackets (a field).

> **বাংলায়:** `length()` বলে string-এ কয়টি অক্ষর আছে, আর `charAt(i)` দেয় `i` নম্বর জায়গার অক্ষরটি (একটি `char`)। প্রথম অক্ষর `charAt(0)`, শেষ অক্ষর `charAt(length() - 1)`। এর বাইরের index দিলে প্রোগ্রাম crash করে। সাবধান: String-এর জন্য `length()` লিখতে হয় **ব্র্যাকেটসহ** (এটা method), কিন্তু array-এর জন্য `length` **ব্র্যাকেট ছাড়া** (এটা field)।

### 4.6 Searching: `indexOf`, `lastIndexOf`, `contains`, `startsWith`, `endsWith`

```java
"banana".indexOf('a')         // 1   first 'a'
"banana".lastIndexOf('a')     // 5   last 'a'
"banana".indexOf('a', 2)      // 3   first 'a' starting from index 2
"banana".indexOf("nan")       // 2   works with whole words too
"banana".indexOf('x')         // -1  means "not found"

"Hello Java".contains("Java") // true
"Hello Java".contains("java") // false: searching is case-sensitive
"#Java".startsWith("#")       // true
"photo.jpg".endsWith(".jpg")  // true
```

`indexOf` returns **-1** when it finds nothing. Always check for `-1` before using the result as an index.

> **বাংলায়:** `indexOf` প্রথমবার কোথায় পাওয়া গেল তার index দেয়, `lastIndexOf` দেয় শেষবারেরটা। কিছু না পেলে দুটোই ফেরত দেয় **-1**; তাই ফলাফলকে index হিসেবে ব্যবহারের আগে অবশ্যই `-1` কি না যাচাই করো। `contains`, `startsWith`, `endsWith` শুধু `true`/`false` বলে। মনে রাখো, খোঁজা case-sensitive: `"Java"` আর `"java"` আলাদা।

### 4.7 Cutting out a part: `substring`

```java
"Bangladesh".substring(6)       // "desh"    from index 6 to the end
"Bangladesh".substring(0, 6)    // "Bangla"  from index 0 up to (NOT including) 6
"Bangladesh".substring(3, 6)    // "gla"     indexes 3, 4, 5
```

```
 B  a  n  g  l  a  d  e  s  h
 0  1  2  3  4  5  6  7  8  9
          └─────┘                substring(3, 6) = "gla"  (6 is NOT included)
```

The rule: **begin is included, end is excluded**. A handy result: `substring(b, e)` has exactly `e - b` characters.

> **বাংলায়:** `substring(b)` দেয় `b` index থেকে শেষ পর্যন্ত অংশ। `substring(b, e)` দেয় `b` থেকে শুরু করে `e`-এর **আগ** পর্যন্ত অংশ: শুরুর index থাকে, শেষের index থাকে না। তাই `substring(3, 6)` মানে index 3, 4, 5, অর্থাৎ `"gla"`। একটা সহজ হিসাব: `substring(b, e)`-এ ঠিক `e - b`টি অক্ষর থাকে।

### 4.8 Changing case and cleaning: `toUpperCase`, `toLowerCase`, `trim`, `strip`, `replace`, `repeat`

```java
"oop".toUpperCase()                   // "OOP"
"CSE".toLowerCase()                   // "cse"
"  hi  ".trim()                       // "hi"   removes spaces at both ends
"  hi  ".strip()                      // "hi"   same idea, also handles special Unicode spaces
"2025".replace('5', '6')              // "2026"
"I love Java".replace("Java", "OOP")  // "I love OOP"  (replaces EVERY match)
"ab".repeat(3)                        // "ababab"
```

Remember 4.2: each of these returns a **new** string. Save it!

> **বাংলায়:** `toUpperCase()` আর `toLowerCase()` সব অক্ষর বড় বা ছোট হাতের করে। `trim()` আর `strip()` দুই পাশের স্পেস মুছে দেয় (`strip()` কিছু বিশেষ Unicode স্পেসও মোছে, যেগুলো `trim()` চেনে না)। `replace()` যতবার মিল পায় ততবারই বদলে দেয়, আর `repeat(n)` লেখাটাকে n বার পরপর বসায়। মনে রাখো (৪.২): এগুলো সবই **নতুন** string ফেরত দেয়, তাই ফলাফল variable-এ রাখতে ভুলো না।

### 4.9 Empty or blank? `isEmpty()` vs `isBlank()`

```java
"".isEmpty()       // true   no characters at all
"   ".isEmpty()    // false  it has 3 characters (spaces)
"   ".isBlank()    // true   only whitespace
"".isBlank()       // true
```

For checking a form field (name, comment), `isBlank()` is usually the right choice: a comment made of only spaces is still "nothing".

> **বাংলায়:** `isEmpty()` তখনই `true`, যখন string-এ একটিও অক্ষর নেই। `isBlank()` `true` হয় যদি string খালি হয় **অথবা** শুধু স্পেস দিয়ে ভরা থাকে। ফর্মের ঘর (নাম, কমেন্ট) যাচাইয়ের জন্য সাধারণত `isBlank()`-ই ঠিক, কারণ শুধু স্পেস দিয়ে লেখা কমেন্টও আসলে "কিছুই না"।

### 4.10 Splitting and joining: `split`, `String.join`

```java
String[] parts = "a,b,c".split(",");             // ["a", "b", "c"], parts.length is 3
String[] words = "I love Java".split(" ");        // ["I", "love", "Java"]

String date = String.join("-", "01", "12", "2026");   // "01-12-2026"
String[] tags = {"#java", "#oop"};
String line = String.join(" ", tags);                  // "#java #oop"
```

`split` cuts one string into an **array** of pieces. `String.join` is the opposite: it glues pieces together with a separator. `join` is a **static** method (you call it on the class name `String`), just like the utility methods in 01-Static-and-Final.

> **বাংলায়:** `split` একটি string-কে নির্দিষ্ট চিহ্নে কেটে টুকরোগুলোর একটি **array** বানায়। `String.join` ঠিক উল্টো কাজ করে: টুকরোগুলোকে একটি separator দিয়ে জোড়া লাগায়। `join` একটি **static** method, তাই একে ডাকা হয় class-এর নাম `String` দিয়ে, ঠিক 01-Static-and-Final-এর utility method-গুলোর মতো।

### 4.11 Alphabetical order: `compareTo`

`a.compareTo(b)` returns a **number**:

| Result | Meaning |
|---|---|
| negative | `a` comes **before** `b` |
| `0` | same text |
| positive | `a` comes **after** `b` |

Real results from this computer:

```java
"Arif".compareTo("Robin")    // -17   'A' (65) - 'R' (82)
"Robin".compareTo("Arif")    //  17
"Mitu".compareTo("Mitu")     //   0
"Rafi".compareTo("Rafiq")    //  -1   all letters match, "Rafi" is 1 shorter
"Zara".compareTo("apple")    //  -7   capital 'Z' (90) comes before small 'a' (97)!
"Zara".compareToIgnoreCase("apple")   // 25   ignoring case, Z comes after a
```

Java compares character by character and returns the difference of the first pair that differs (or the difference in length if one is the start of the other). **Only trust the sign** (negative, zero, positive), not the exact number. Watch out: all capital letters come before all small letters.

> **বাংলায়:** `a.compareTo(b)` একটি **সংখ্যা** ফেরত দেয়: ঋণাত্মক হলে `a` আগে আসে, `0` হলে দুটো একই, ধনাত্মক হলে `a` পরে আসে। জাভা অক্ষর ধরে ধরে তুলনা করে, আর প্রথম যে জোড়া আলাদা, তাদের character code-এর পার্থক্য ফেরত দেয় (একটা যদি অন্যটার শুরুর অংশ হয়, তাহলে দৈর্ঘ্যের পার্থক্য)। সঠিক সংখ্যাটার ওপর নির্ভর কোরো না, শুধু **চিহ্নটা** (ঋণাত্মক, শূন্য, ধনাত্মক) দেখো। সাবধান: সব বড় হাতের অক্ষর সব ছোট হাতের অক্ষরের আগে আসে, তাই `"Zara"` আসে `"apple"`-এর আগে! case বাদ দিয়ে তুলনা করতে `compareToIgnoreCase` ব্যবহার করো।

### 4.12 StringBuilder: building text in a loop

Because strings are immutable, `+=` in a loop is wasteful:

```java
String list = "";
for (int i = 0; i < followers.length; i++) {
    list += followers[i] + " ";    // builds a brand-new String EVERY time,
}                                  // copying all the old text into it
```

Every `+=` creates a new String and copies everything built so far. In `Practice.java` (Example 5), building `"Arif Mitu Sadia Tanvir Nadia "` this way copies **83** characters to produce a 29-character result. For 10,000 names of about 6 characters, `+=` would copy roughly 300 million characters.

A **`StringBuilder`** is a *changeable* sequence of characters. `append()` adds to the **same** object, copying only the new part:

```java
StringBuilder list = new StringBuilder();
for (int i = 0; i < followers.length; i++) {
    list.append(followers[i]).append(" ");   // the SAME object grows
}
String result = list.toString();             // turn it into a normal String at the end
```

For the 10,000 names, that's only about 60,000 characters added (plus a few extra copies when its internal storage grows). The more you add, the bigger the difference.

| StringBuilder method | Example (starting from `"Hello"`) | Result |
|---|---|---|
| `append(x)` | `append(" World")` | `Hello World` |
| `insert(i, x)` | `insert(5, ",")` | `Hello, World` |
| `setCharAt(i, c)` | `setCharAt(0, 'J')` | `Jello, World` |
| `deleteCharAt(i)` | `deleteCharAt(length() - 1)` | `Jello, Worl` |
| `reverse()` | `reverse()` | `lroW ,olleJ` |
| `setLength(n)` | `setLength(0)` | empty again |
| `toString()` | `toString()` | a normal `String` |

> **বাংলায়:** String immutable বলে loop-এর ভেতরে `+=` ব্যবহার করা অপচয়: প্রতিবার `+=` একটি নতুন String বানায় এবং এ পর্যন্ত তৈরি পুরো লেখাটা আবার কপি করে। `Practice.java`-র Example 5-এ এভাবে ২৯ অক্ষরের একটি লেখা বানাতে মোট **৮৩টি** অক্ষর কপি হয়েছে। ১০,০০০টি নাম হলে কপি হতো প্রায় ৩০ কোটি অক্ষর!
>
> **`StringBuilder`** হলো *বদলানো যায়* এমন অক্ষরের সারি। `append()` **একই** object-এ নতুন অংশ যোগ করে, শুধু নতুন অংশটুকু কপি করে। ১০,০০০ নামের ক্ষেত্রে মাত্র প্রায় ৬০,০০০ অক্ষর যোগ হয় (ভেতরের জায়গা বাড়ানোর সময় সামান্য কিছু বাড়তি কপি ছাড়া)। যত বেশি যোগ করবে, পার্থক্য তত বড় হবে। কাজ শেষে `toString()` দিয়ে একে সাধারণ `String`-এ রূপান্তর করো। `insert`, `setCharAt`, `deleteCharAt`, `reverse`-এর মতো method-ও একই object-কেই বদলায়।

### 4.13 Formatting: `String.format` and `printf`

`String.format` builds a formatted String. `System.out.printf` formats **and** prints in one step. Each `%…` is a placeholder, filled by the values after the text, in order:

```java
String.format("%s is %d years old, CGPA %.2f", "Mitu", 21, 3.756)
// "Mitu is 21 years old, CGPA 3.76"

System.out.printf("Total: %.2f Tk%n", 2484.0);
// Total: 2484.00 Tk
```

| Placeholder | Meaning | Example | Output |
|---|---|---|---|
| `%s` | any text | `"Rafi"` | `Rafi` |
| `%d` | whole number | `42` | `42` |
| `%.2f` | decimal, 2 digits after the point (rounded) | `3.756` | `3.76` |
| `%10s` | text, right-aligned in 10 spaces | `"right"` | `     right` |
| `%-10s` | text, left-aligned in 10 spaces | `"left"` | `left      ` |
| `%5d` | number, right-aligned in 5 spaces | `42` | `   42` |
| `%05d` | number, padded with zeros to 5 digits | `42` | `00042` |
| `%10.2f` | decimal, 2 digits, in 10 spaces | `1250.0` | `   1250.00` |
| `%%` | a real `%` sign | | `%` |
| `%n` | new line | | |

`printf` does **not** add a new line by itself: end it with `%n`.

> **বাংলায়:** `String.format` একটি সাজানো String তৈরি করে, আর `System.out.printf` সাজিয়ে সাথে সাথে প্রিন্টও করে। লেখার ভেতরের প্রতিটি `%…` হলো একটি ফাঁকা ঘর, যা পরের মানগুলো দিয়ে ক্রমানুসারে ভরে: `%s` লেখা, `%d` পূর্ণসংখ্যা, `%.2f` দশমিকের পরে ২ ঘর (round করে)। সংখ্যা দিয়ে প্রস্থ ঠিক করা যায় (`%10s` ডানে সাজায়, `%-10s` বামে), যা রসিদ বা টেবিলের কলাম মেলাতে দারুণ কাজে লাগে। মনে রাখো, `printf` নিজে থেকে নতুন লাইনে যায় না, তাই শেষে `%n` দাও।

### 4.14 All the String methods in one table

| Method | Example | Result |
|---|---|---|
| `length()` | `"Rafi".length()` | `4` |
| `charAt(i)` | `"Rafi".charAt(1)` | `'a'` |
| `indexOf(x)` / `lastIndexOf(x)` | `"banana".indexOf('a')` / `"banana".lastIndexOf('a')` | `1` / `5` |
| `contains(s)` | `"Hello Java".contains("Java")` | `true` |
| `startsWith(s)` / `endsWith(s)` | `"#Java".startsWith("#")` | `true` |
| `substring(b)` / `substring(b, e)` | `"Bangladesh".substring(0, 6)` | `"Bangla"` |
| `toUpperCase()` / `toLowerCase()` | `"oop".toUpperCase()` | `"OOP"` |
| `trim()` / `strip()` | `"  hi  ".strip()` | `"hi"` |
| `replace(a, b)` | `"2025".replace('5', '6')` | `"2026"` |
| `repeat(n)` | `"ab".repeat(3)` | `"ababab"` |
| `isEmpty()` / `isBlank()` | `"   ".isBlank()` | `true` |
| `split(s)` | `"a,b,c".split(",")` | `["a", "b", "c"]` |
| `String.join(sep, …)` | `String.join("-", "01", "12", "2026")` | `"01-12-2026"` |
| `equals(s)` / `equalsIgnoreCase(s)` | `"Rafi".equalsIgnoreCase("RAFI")` | `true` |
| `compareTo(s)` | `"Arif".compareTo("Robin")` | `-17` |
| `String.format(…)` | `String.format("%05d", 42)` | `"00042"` |

> **বাংলায়:** এই টেবিলটা হলো এই টপিকের সব গুরুত্বপূর্ণ method-এর এক জায়গায় সারসংক্ষেপ। পরীক্ষার আগে বা কোড লেখার সময় কোন method কী ফেরত দেয় ভুলে গেলে এখানে চোখ বুলিয়ে নাও।

---

## 5. The code: `Main.java` and `UserValidator.java`, line by line

Open `UserValidator.java` and `Main.java` next to this file. Here is what each important line does.

---

```java
public final class UserValidator {
    ...
    private UserValidator() {
    }
```

A **utility class**, built with the recipe from 01-Static-and-Final: `final` (no one extends it), a `private` constructor (no one creates objects of it), and only `static` methods. `Main` uses it as `UserValidator.checkUsername(...)`.

> **বাংলায়:** এটা একটি **utility class**, 01-Static-and-Final-এর নিয়ম মেনে বানানো: `final` (কেউ extend করতে পারবে না), `private` constructor (কেউ object বানাতে পারবে না), আর সব method `static`। `Main` একে ব্যবহার করে `UserValidator.checkUsername(...)` লিখে।

---

```java
if (username.isBlank()) {
    return "cannot be empty";
}
if (username.length() < MIN_USERNAME_LENGTH) {
```

The checks start with the cheapest ones: is there any text at all? Is it long enough? `length()` returns the number of characters. `MIN_USERNAME_LENGTH` is a `static final` constant (3).

> **বাংলায়:** যাচাই শুরু হয় সহজগুলো দিয়ে: আদৌ কিছু লেখা আছে কি? যথেষ্ট লম্বা কি? `length()` অক্ষরের সংখ্যা দেয়, আর `MIN_USERNAME_LENGTH` একটি `static final` constant (3)।

---

```java
char first = username.charAt(0);
if (!Character.isLetter(first)) {
    return "must start with a letter";
}
```

`charAt(0)` gives the **first** character as a `char`. `Character.isLetter(...)` is a static method of Java's `Character` class that answers "is this a letter?". That's why `"9lives"` is rejected.

> **বাংলায়:** `charAt(0)` **প্রথম** অক্ষরটি `char` হিসেবে দেয়। `Character.isLetter(...)` হলো জাভার `Character` class-এর একটি static method, যা বলে অক্ষরটি কোনো বর্ণ (letter) কি না। এজন্যই `"9lives"` বাতিল হয়।

---

```java
return checkUsername(username).equals("OK");
```

`checkUsername` returns a String, and we compare its **text** with `equals()`. Using `==` here would be a bug waiting to happen.

> **বাংলায়:** `checkUsername` একটি String ফেরত দেয়, আর আমরা তার **লেখা** তুলনা করছি `equals()` দিয়ে। এখানে `==` ব্যবহার করা মানে একটি bug-এর জন্য দরজা খুলে রাখা।

---

```java
int at = email.indexOf('@');              // -1 if there is no '@'
if (at <= 0) {
    return false;
}
if (at != email.lastIndexOf('@')) {
    return false;                         // more than one '@'
}
int dot = email.indexOf('.', at);         // first '.' AFTER the '@'
```

`indexOf('@')` returns `-1` if there's no `@`, and `0` if the email *starts* with `@`; both are invalid, hence `at <= 0`. If the first and last `@` are at different positions, there's more than one. `indexOf('.', at)` starts searching **from** the `@`, so it finds the dot in the domain part.

> **বাংলায়:** `@` না থাকলে `indexOf('@')` ফেরত দেয় `-1`, আর ইমেইল `@` দিয়ে শুরু হলে `0`; দুটোই অবৈধ, তাই `at <= 0`। প্রথম আর শেষ `@`-এর অবস্থান আলাদা হলে বুঝতে হবে `@` একাধিক। `indexOf('.', at)` খোঁজা শুরু করে `@`-এর জায়গা **থেকে**, ফলে domain অংশের ডটটা খুঁজে পায়।

---

```java
return email.substring(email.indexOf('@') + 1);
```

Everything **after** the `@`: for `"rafi.ahmed@gmail.com"` the `@` is at index 10, so this is `substring(11)` = `"gmail.com"`.

> **বাংলায়:** `@`-এর **পরের** সবকিছু। `"rafi.ahmed@gmail.com"`-এ `@` আছে index 10-এ, তাই এটা হয় `substring(11)`, অর্থাৎ `"gmail.com"`।

---

```java
rawUsername.trim();
System.out.println("After rawUsername.trim(): [" + rawUsername + "]");   // unchanged!
```

In `Main`: **the most important lesson of this topic.** `trim()` returns a new, trimmed String, but nobody saves it. `rawUsername` still points to the old text with the spaces. The square brackets in the output make the spaces visible.

> **বাংলায়:** **এই টপিকের সবচেয়ে গুরুত্বপূর্ণ শিক্ষা।** `trim()` একটি নতুন, স্পেসহীন String ফেরত দেয়, কিন্তু কেউ সেটা রাখেনি। `rawUsername` এখনো স্পেসসহ পুরোনো লেখাটাকেই নির্দেশ করছে। আউটপুটে স্কয়ার ব্র্যাকেট `[ ]` দেওয়া হয়েছে যাতে স্পেসগুলো চোখে পড়ে।

---

```java
String username = rawUsername.trim().toLowerCase();
String email = rawEmail.strip().toLowerCase();
```

**Method chaining:** `trim()` returns a new String, and `toLowerCase()` is called on *that* String, returning another new one, which we finally save. Read it left to right.

> **বাংলায়:** একে বলে **method chaining**: `trim()` একটি নতুন String দেয়, তার ওপর `toLowerCase()` ডাকা হয়, যা আরেকটি নতুন String দেয়, আর শেষেরটা আমরা variable-এ রাখি। বাম থেকে ডানে পড়ো।

---

```java
String takenUsername = "rafi_dev99";
System.out.println("username == takenUsername      : " + (username == takenUsername));
System.out.println("username.equals(takenUsername) : " + username.equals(takenUsername));
```

`takenUsername` is a literal from the pool. `username` was **built at runtime** by `trim()` and `toLowerCase()`, so it's a different object with the same text: `==` says `false`, `equals()` says `true`. A real app using `==` here would let two people register the same username!

> **বাংলায়:** `takenUsername` pool-এর একটি literal। আর `username` তৈরি হয়েছে **প্রোগ্রাম চলার সময়** `trim()` আর `toLowerCase()` দিয়ে, তাই এটা একই লেখার একটি আলাদা object: `==` বলে `false`, `equals()` বলে `true`। কোনো আসল অ্যাপ এখানে `==` ব্যবহার করলে দুজন মানুষ একই ইউজারনেমে রেজিস্টার করে ফেলতে পারত!

---

```java
String suggestion = username.replace("99", "2026");
...
username = suggestion;
```

`replace` returns a **new** String `"rafi_dev2026"`. Then the variable `username` is made to point to it. The old `"rafi_dev99"` object itself never changed.

> **বাংলায়:** `replace` একটি **নতুন** String `"rafi_dev2026"` ফেরত দেয়। তারপর `username` variable-টিকে সেটার দিকে নির্দেশ করানো হয়। পুরোনো `"rafi_dev99"` object নিজে কখনো বদলায়নি।

---

```java
String[] words = post.split(" ");
```

Cuts the post at every space, giving an array of 12 words. Hashtags are now separate elements we can check one by one.

> **বাংলায়:** পোস্টটিকে প্রতিটি স্পেসে কেটে ১২টি শব্দের একটি array বানায়। এখন হ্যাশট্যাগগুলো আলাদা আলাদা element, যেগুলো একে একে যাচাই করা যায়।

---

```java
if (word.startsWith("#")) {
    if (word.endsWith("!")) {
        word = word.substring(0, word.length() - 1);   // drop the last character
    }
```

`startsWith("#")` finds the hashtags. `"#OOP!"` has a `!` stuck to it, so `substring(0, length() - 1)` keeps everything except the last character: `"#OOP"`.

> **বাংলায়:** `startsWith("#")` দিয়ে হ্যাশট্যাগ চেনা হয়। `"#OOP!"`-এর সাথে একটি `!` লেগে আছে, তাই `substring(0, length() - 1)` শেষ অক্ষরটি বাদ দিয়ে বাকিটা রাখে: `"#OOP"`।

---

```java
hashtags.append(word.toLowerCase());
```

`hashtags` is a `StringBuilder`, so `append` adds to the **same** object instead of building a new String each time, the right tool for collecting text inside a loop.

> **বাংলায়:** `hashtags` একটি `StringBuilder`, তাই `append` প্রতিবার নতুন String না বানিয়ে **একই** object-এ যোগ করে। loop-এর ভেতরে লেখা জমানোর জন্য এটাই সঠিক হাতিয়ার।

---

```java
card.append(String.format("| %-9s: %-22s|", "Username", username)).append("\n");
```

`String.format` fills `%-9s` with `"Username"` padded to 9 characters and `%-22s` with the username padded to 22, so every row of the card has exactly the same width. `append` returns the same builder, so a second `.append("\n")` can follow directly.

> **বাংলায়:** `String.format` `%-9s`-এর জায়গায় `"Username"`-কে ৯ ঘরে আর `%-22s`-এর জায়গায় ইউজারনেমকে ২২ ঘরে বামদিক ঘেঁষে বসায়, ফলে কার্ডের প্রতিটি সারির প্রস্থ হুবহু এক হয়। `append` একই builder ফেরত দেয় বলে সাথে সাথে আরেকটি `.append("\n")` লেখা যায়।

---

```java
double averageWordLength = (double) post.replace(" ", "").length() / words.length;
System.out.printf("Average word length: %.2f characters%n", averageWordLength);
```

`replace(" ", "")` removes all spaces, so `length()` counts only the other characters (56). Dividing by 12 words gives 4.666…, and `%.2f` rounds it to `4.67`. The `(double)` cast avoids integer division.

> **বাংলায়:** `replace(" ", "")` সব স্পেস মুছে দেয়, ফলে `length()` শুধু বাকি অক্ষরগুলো গোনে (56)। ১২টি শব্দ দিয়ে ভাগ করলে হয় 4.666…, আর `%.2f` সেটাকে round করে `4.67` দেখায়। `(double)` cast দেওয়া হয়েছে যাতে integer division না হয়।

---

## 6. Expected output

### `java Main.java`

```
=== Raw input ===
Username: [  Rafi_Dev99  ] (length 14)
Email   : [ Rafi.Ahmed@Gmail.COM ] (length 22)

=== Immutability ===
After rawUsername.trim(): [  Rafi_Dev99  ]
username = [rafi_dev99] (length 10)
email    = [rafi.ahmed@gmail.com] (length 20)

=== Validation ===
Username check : OK
Email valid?   : true
Email domain   : gmail.com
First letter   : r
Gmail account? : true
Testing other usernames:
  "ab" -> too short (min 3 characters)
  "9lives" -> must start with a letter
  "rafi dev" -> cannot contain spaces
  "sabbir_hossain" -> OK
Testing other emails:
  "mitu@yahoo.com" -> true
  "mitu.yahoo.com" -> false
  "mitu@@yahoo.com" -> false
  "mitu@yahoo" -> false

=== Comparing strings ===
username == takenUsername      : false
username.equals(takenUsername) : true
equalsIgnoreCase("RAFI_DEV99") : true
Sorry, "rafi_dev99" is already taken.
Suggestion: rafi_dev2026 -> OK

=== First post ===
Post        : Finished my first #Java project at the #CSE lab today! Loving #OOP!
Words       : 12
Hashtags    : #java, #cse, #oop (3 found)
Talks about Java? true
'#' first at index 18, last at index 62

=== Profile card ===
+----------------------------------+
| Username : rafi_dev2026          |
| Email    : rafi.ahmed@gmail.com  |
| Hashtags : 3 in first post       |
+----------------------------------+
Welcome, rafi_dev2026! Your first post has 12 words.
Average word length: 4.67 characters
```

**Why is the length 14, then 10?** `"  Rafi_Dev99  "` has 2 spaces on each side: 10 letters + 4 spaces = 14. After `trim()` only the 10 remain.

**Why is `username == takenUsername` false when both print `rafi_dev99`?** They are two different objects: one from the pool, one built at runtime. `equals()` compares the text, so it says `true`.

**Why index 18 for the first `#`?** Counting starts at 0: `"Finished my first "` has 18 characters (indexes 0–17), so the `#` is at index 18.

> **বাংলায়:** **দৈর্ঘ্য প্রথমে 14, পরে 10 কেন?** `"  Rafi_Dev99  "`-এর দুই পাশে ২টি করে স্পেস: ১০টি অক্ষর + ৪টি স্পেস = ১৪। `trim()`-এর পরে শুধু ১০টি থাকে।
>
> **দুটোই `rafi_dev99` প্রিন্ট করলেও `username == takenUsername` কেন `false`?** কারণ এরা দুটি আলাদা object: একটি pool থেকে, আরেকটি প্রোগ্রাম চলার সময় তৈরি। `equals()` লেখা তুলনা করে, তাই সে বলে `true`।
>
> **প্রথম `#` কেন index 18-এ?** গোনা শুরু হয় 0 থেকে: `"Finished my first "`-এ ১৮টি অক্ষর (index 0 থেকে 17), তাই `#` আছে index 18-এ।

### `java Practice.java`

```
=== Example 1: Bank Statement ===
Holder      : RAHIM UDDIN
Account     : *********8712
Branch code : 205
Balance     : 15250.50 Tk

=== Example 2: Student Names ===
Raw input : [  sABBIR hossain ROBIN ]
Full name : Sabbir Hossain Robin
Initials  : SHR
"Arif".compareTo("Robin") = -17
"Robin".compareTo("Arif") = 17
"Mitu".compareTo("Mitu")   = 0
"Rafi".compareTo("Rafiq")  = -1
Sorted    : Arif, Mitu, Rafi, Robin

=== Example 3: Shop Receipt ===
Invoice: INV-00042
Item              Qty     Amount
--------------------------------
Wireless Mouse      2     900.00
USB-C Cable         3     598.50
Laptop Stand        1    1250.00
--------------------------------
TOTAL                    2748.50

=== Example 4: Comment Checker ===
Comment 1: "Great post, @rafi!" | mentions: 1 | shouting: false
Comment 2: (blank) skipped, isEmpty() = false
Comment 3: (empty) skipped
Comment 4: "THIS IS AMAZING" | mentions: 0 | shouting: true
Comment 5: "This is a ****** idea" | mentions: 0 | shouting: false
Comment 6: "@mitu @arif check this out" | mentions: 2 | shouting: false

=== Example 5: StringBuilder ===
Result          : [Arif Mitu Sadia Tanvir Nadia ]
Same text?      : true
With +=         : 5 new String objects, 83 characters copied
With append()   : 1 StringBuilder, 29 characters added
Promo code      : EID-2026-BD
Reversed        : DB-6202-DIE
"level" is a palindrome? true
```

In Example 1, `%.2f` printed `15250.5` as `15250.50` (a plain `println` would show `15250.5`). In Example 3, every number lines up on the right because of the widths in `%4d` and `%10.2f`. In Example 4, comment 2 contains three spaces: it is **not** empty (`isEmpty()` is `false`) but it **is** blank. In Example 5, `+=` copied 5 + 10 + 16 + 23 + 29 = 83 characters, because every step copied the whole text again.

> **বাংলায়:** Example 1-এ `%.2f` `15250.5`-কে দেখিয়েছে `15250.50` হিসেবে (সাধারণ `println` দেখাত `15250.5`)। Example 3-এ `%4d` আর `%10.2f`-এর প্রস্থের কারণে সব সংখ্যা ডান দিকে সুন্দর করে মিলে গেছে। Example 4-এ ২ নম্বর কমেন্টে তিনটি স্পেস আছে: এটা খালি **নয়** (`isEmpty()` হলো `false`), কিন্তু blank **ঠিকই**। Example 5-এ `+=` মোট 5 + 10 + 16 + 23 + 29 = 83টি অক্ষর কপি করেছে, কারণ প্রতিটি ধাপে পুরো লেখাটা আবার কপি হয়েছে।

---

## 7. Common mistakes and how to fix them

These are the **real** messages printed by the Java compiler and by the JVM (Java Virtual Machine) at runtime.

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | Single quotes for a String: `String grade = 'A';` | `incompatible types: char cannot be converted to String` | Text uses double quotes: `"A"` |
| 2 | Double quotes for a char: `char initial = "R";` | `incompatible types: String cannot be converted to char` | Use `'R'`, or take it from a String: `"R".charAt(0)` |
| 3 | Forgetting the brackets: `name.length` | `cannot find symbol` / `symbol: variable length` | For a String it's `name.length()` (for an array it's `arr.length`) |
| 4 | Using a StringBuilder as a String: `String s = sb;` | `incompatible types: StringBuilder cannot be converted to String` | Convert it: `String s = sb.toString();` |
| 5 | Not saving the result: `name.toUpperCase();` | **No error!** It still prints `rafi` | Strings are immutable: `name = name.toUpperCase();` |
| 6 | Comparing text with `==`: `if (typed == saved)` | **No error!** But `false` for strings built at runtime | Use `typed.equals(saved)` |
| 7 | Index too big: `"Rafi".charAt(4)` | `java.lang.StringIndexOutOfBoundsException: Index 4 out of bounds for length 4` | The last index is `length() - 1` |
| 8 | End index too big: `"Rafi".substring(2, 10)` | `java.lang.StringIndexOutOfBoundsException: Range [2, 10) out of bounds for length 4` | `end` may be at most `length()` |
| 9 | Using `indexOf` without checking for `-1`: `email.substring(0, email.indexOf('@'))` on `"rafi.gmail.com"` | `java.lang.StringIndexOutOfBoundsException: Range [0, -1) out of bounds for length 14` | Check first: `if (email.indexOf('@') != -1)` |
| 10 | Calling a method on `null`: `String bio = null;` then `bio.length()` | `java.lang.NullPointerException: Cannot invoke "String.length()" because "<local1>" is null` | Give it a value (`""` for "no text yet"), or check `if (bio != null)` first |
| 11 | Splitting on a dot: `"www.google.com".split(".")` | **No error!** But the array's length is `0` | `split` treats `.` as "any character". Use `split("\\.")` (length `3`) |
| 12 | Wrong placeholder: `printf("Price: %d%n", 15.5)` | `java.util.IllegalFormatConversionException: d != java.lang.Double` | `%d` is for whole numbers; use `%.2f` for decimals |

Mistakes 7–10 and 12 **crash** the program. What you actually see in the terminal looks like this (mistake 7, run with `java Main.java`):

```
Exception in thread "main" java.lang.StringIndexOutOfBoundsException: Index 4 out of bounds for length 4
	at java.base/jdk.internal.util.Preconditions$1.apply(Preconditions.java:55)
	... 9 more lines from inside Java's own code ...
	at Main.main(Main.java:4)
```

Read the **first line** (what went wrong) and the line with **your own file name** (`Main.java:4`, where it went wrong). In mistake 10, `<local1>` is how Java names your local variable number 1 (here `bio`; `args` is number 0) when it doesn't have the real names available.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: String-এ সিঙ্গেল কোটেশন বা char-এ ডাবল কোটেশন দেওয়া; `length()`-এর ব্র্যাকেট ভুলে যাওয়া; `StringBuilder`-কে সরাসরি String-এ রাখা; method-এর ফলাফল variable-এ না রাখা; `==` দিয়ে লেখা তুলনা করা; সীমার বাইরের index দেওয়া; `indexOf`-এর `-1` যাচাই না করা; `null` string-এর ওপর method ডাকা; ডট দিয়ে `split` করা; আর `printf`-এ ভুল placeholder দেওয়া।
>
> এর মধ্যে ৫, ৬ আর ১১ নম্বর সবচেয়ে বিপজ্জনক, কারণ এগুলোতে কোনো error আসে না: প্রোগ্রাম চলে, শুধু ভুল ফল দেয়। আর ৭–১০ ও ১২ নম্বর প্রোগ্রাম চলার সময় **crash** করায়। তখন টার্মিনালে লম্বা একটা লেখা আসে; ভয় পেয়ো না। **প্রথম লাইন** পড়ো (কী ভুল হয়েছে) আর **তোমার নিজের ফাইলের নামসহ** লাইনটা খোঁজো (`Main.java:4`, কোথায় ভুল হয়েছে)। ১০ নম্বরে `<local1>` মানে তোমার ১ নম্বর local variable (এখানে `bio`; `args` হলো ০ নম্বর); আসল নাম হাতে না থাকলে জাভা এভাবেই নাম দেখায়।

---

## 8. Comparing similar ideas

### `==` vs `equals()` vs `equalsIgnoreCase()`

| | `==` | `equals()` | `equalsIgnoreCase()` |
|---|---|---|---|
| Asks | Same **object**? | Same **text**? | Same text, ignoring case? |
| `"Java"` vs `new String("Java")` | `false` | `true` | `true` |
| `"Rafi"` vs `"RAFI"` | `false` | `false` | `true` |
| Use for strings? | Almost never | Yes: passwords, IDs, exact matches | Emails, usernames, commands |

> **বাংলায়:** `==` দেখে দুটো কি একই **object**; `equals()` দেখে দুটোর **লেখা** এক কি না; আর `equalsIgnoreCase()` বড়-ছোট হাতের পার্থক্য বাদ দিয়ে লেখা তুলনা করে। string তুলনায় `==` প্রায় কখনোই নয়; পাসওয়ার্ড বা আইডির মতো হুবহু মিলের জন্য `equals()`, আর ইমেইল বা ইউজারনেমের জন্য `equalsIgnoreCase()`।

### `String` vs `StringBuilder`

| | `String` | `StringBuilder` |
|---|---|---|
| Can it change? | No (immutable) | Yes (mutable) |
| Adding text | `+` or `+=` builds a **new** object | `append()` changes the **same** object |
| Compare text with | `equals()` | first convert: `sb.toString().equals(…)` |
| Best for | Most text: names, messages, keys | Building text step by step, especially in loops |

> **বাংলায়:** `String` বদলানো যায় না; `+` বা `+=` প্রতিবার নতুন object বানায়। `StringBuilder` বদলানো যায়; `append()` একই object-এ যোগ করে। সাধারণ লেখার জন্য `String`-ই যথেষ্ট, কিন্তু loop-এর ভেতরে ধাপে ধাপে লেখা বানাতে `StringBuilder` ব্যবহার করো। `StringBuilder`-এর লেখা তুলনা করতে আগে `toString()` দিয়ে String বানিয়ে নাও।

### `isEmpty()` vs `isBlank()`, and `trim()` vs `strip()`

| Value | `isEmpty()` | `isBlank()` |
|---|---|---|
| `""` | `true` | `true` |
| `"   "` | `false` | `true` |
| `"Hi"` | `false` | `false` |

| | `trim()` | `strip()` |
|---|---|---|
| Removes | Normal spaces, tabs, new lines at both ends | The same, **plus** special Unicode spaces (some phones and websites insert these) |
| Available since | Always | Java 11 |
| Also has | | `stripLeading()`, `stripTrailing()` (one side only) |

> **বাংলায়:** `isEmpty()` শুধু একদম খালি string-এ `true`; `isBlank()` শুধু স্পেস থাকলেও `true`। `trim()` আর `strip()` দুটোই দুই পাশের স্পেস মোছে, তবে `strip()` কিছু বিশেষ Unicode স্পেসও মোছে, যা কিছু ফোন বা ওয়েবসাইট থেকে কপি করলে চলে আসে। নতুন কোডে `strip()` ব্যবহার করাই ভালো।

### `length()` vs `length` vs `charAt()` vs `substring()`

| Expression | Works on | Returns |
|---|---|---|
| `name.length()` | a String | number of characters (`int`) |
| `arr.length` | an array | number of elements (`int`), **no brackets** |
| `name.charAt(0)` | a String | one character (`char`), e.g. `'R'` |
| `name.substring(0, 1)` | a String | a String, e.g. `"R"` |

> **বাংলায়:** String-এর দৈর্ঘ্য `length()` (ব্র্যাকেটসহ), array-এর দৈর্ঘ্য `length` (ব্র্যাকেট ছাড়া)। `charAt(0)` দেয় একটি `char` (`'R'`), আর `substring(0, 1)` দেয় একটি String (`"R"`)। দেখতে একই রকম হলেও টাইপ আলাদা, তাই একটার জায়গায় আরেকটা বসালে compile error হয়।

### `println` vs `printf` vs `String.format`

| | Prints? | New line at the end? | Returns |
|---|---|---|---|
| `System.out.println(x)` | Yes | Yes | nothing |
| `System.out.printf(fmt, …)` | Yes | Only if you write `%n` | nothing |
| `String.format(fmt, …)` | No | Only if you write `%n` | the formatted `String` |

> **বাংলায়:** `println` প্রিন্ট করে নতুন লাইনে চলে যায়। `printf` সাজিয়ে প্রিন্ট করে, কিন্তু `%n` না লিখলে নতুন লাইনে যায় না। `String.format` কিছুই প্রিন্ট করে না; সাজানো String-টা ফেরত দেয়, যা তুমি variable-এ রাখতে বা `StringBuilder`-এ জুড়তে পারো।

---

## 9. How to run

**In the terminal.** The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/04-Intermediate/03-Strings"

java Main.java        # also compiles UserValidator.java automatically
java Practice.java    # needs no other file
```

Since Java 22, `java Main.java` looks in the same folder for any other class the program uses (`UserValidator` → `UserValidator.java`) and compiles it too. That only works because each class lives in its **own file** with the **same name** as the class.

The classic two-step way also works: `javac *.java` compiles every file in the folder, then `java Main` runs it. It leaves `.class` files behind; you can delete them afterwards with `rm *.class`.

**In VS Code:** open `Main.java` (or `Practice.java`) and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। Java 22 থেকে `java Main.java` চালালে জাভা একই ফোল্ডারে প্রোগ্রামের ব্যবহার করা অন্য class-এর ফাইলও (যেমন `UserValidator.java`) খুঁজে নিয়ে নিজেই কম্পাইল করে। এটা কাজ করে কারণ প্রতিটি class তার **নিজের নামের আলাদা ফাইলে** আছে।
>
> পুরোনো দুই ধাপের নিয়মও চলে: `javac *.java` দিয়ে সব ফাইল কম্পাইল করো, তারপর `java Main`। এতে ফোল্ডারে `.class` ফাইল তৈরি হয়; পরে চাইলে `rm *.class` দিয়ে মুছে ফেলতে পারো। VS Code-এ `main` method-এর ওপরে **Run** লেখাটিতে ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **04-Exception-Handling:** `StringIndexOutOfBoundsException` and `NullPointerException` from section 7 are **exceptions**. You'll learn to catch them instead of letting the program crash, and to handle `Integer.parseInt("12a")`, which throws a `NumberFormatException` when a String isn't a valid number.
- **05-Advanced / Collections:** an `ArrayList<String>` grows by itself, so collecting hashtags won't need a fixed-size array or a StringBuilder. A `HashMap<String, Integer>` can count how often each word appears in a post. Sorting a list of names uses `compareTo`, because `String` implements the `Comparable` **interface** (you met interfaces in 02-Interfaces).
- **05-Advanced / File I/O and JDBC:** files are read line by line as Strings, and database queries are written as Strings.

> **বাংলায়:** পরের টপিক **Exception Handling**-এ দেখবে, সেকশন ৭-এর `StringIndexOutOfBoundsException` আর `NullPointerException` আসলে **exception**; প্রোগ্রাম crash করতে না দিয়ে কীভাবে এগুলো ধরতে (catch) হয়, তা শিখবে। `Integer.parseInt("12a")` কেন `NumberFormatException` দেয় আর তা কীভাবে সামলাতে হয়, সেটাও শিখবে। পরে **Collections**-এ `ArrayList<String>` দিয়ে নির্দিষ্ট আকারের array ছাড়াই হ্যাশট্যাগ জমাতে পারবে, আর `HashMap<String, Integer>` দিয়ে কোন শব্দ কতবার এসেছে গুনতে পারবে। নামের তালিকা sort করার সময় `compareTo` ব্যবহার হয়, কারণ `String` `Comparable` **interface** implement করে (interface তুমি 02-Interfaces-এ দেখেছ)। **File I/O** আর **JDBC**-তে ফাইলের প্রতিটি লাইন আর database query, দুটোই String।

---

## 11. Quick revision notes

- A `String` is an **object** holding characters, indexed from **0** to `length() - 1`. `String` is a **final** class.
- Strings are **immutable**: methods like `toUpperCase()`, `trim()`, `replace()` return a **new** String. Save it: `s = s.trim();`
- String **literals** live in the **string pool** and identical literals share one object. `new String("…")` always makes a new object.
- Compare text with **`equals()`** (or `equalsIgnoreCase()`), not `==`. `==` only checks if it's the same object.
- `substring(b, e)`: **begin included, end excluded**; it has `e - b` characters.
- `indexOf` returns **-1** when nothing is found: check before using it as an index.
- `isEmpty()` = no characters; `isBlank()` = no characters **or** only spaces.
- `split` turns one String into an array; `String.join` glues an array back together. `split(".")` needs `"\\."`.
- `compareTo`: negative = before, `0` = equal, positive = after. Trust only the sign. Capitals come before small letters.
- Use **`StringBuilder`** to build text in a loop: `append()` changes one object instead of creating a new String each time. Finish with `toString()`.
- `printf` / `String.format`: `%s` text, `%d` whole number, `%.2f` 2 decimals, `%-10s` left-aligned width, `%n` new line.
- **Exam tip:** "Why does `s1 == s2` print `false` when both contain `"Java"`?" is a classic question. Answer: `==` compares references (objects), `equals()` compares content; strings created with `new` or built at runtime are separate objects.
- **Exam tip:** "String vs StringBuilder" → String is immutable, StringBuilder is mutable and faster for repeated changes (loops).

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো একবার পড়ে নাও: String একটি object, index 0 থেকে শুরু; String immutable, তাই method নতুন String দেয়, ফলাফল রাখতে হয়; literal থাকে string pool-এ; লেখা তুলনায় `equals()`, `==` নয়; `substring`-এ শুরু থাকে, শেষ থাকে না; `indexOf` না পেলে -1; `isEmpty` আর `isBlank`-এর পার্থক্য; `split` আর `String.join`; `compareTo`-তে শুধু চিহ্ন দেখো; loop-এ লেখা বানাতে `StringBuilder`; আর `printf`-এর `%s`, `%d`, `%.2f`, `%n`। ভাইভায় খুব কমন দুটি প্রশ্ন: "`==` আর `equals()`-এর পার্থক্য কী?" (`==` object তুলনা করে, `equals()` লেখা) আর "String আর StringBuilder-এর পার্থক্য কী?" (String বদলানো যায় না, StringBuilder যায় এবং loop-এ দ্রুত)।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've tried, then tell me when you're done and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। নিজে চেষ্টা করার পরেই কেবল **`Solutions.md`** খুলে মিলিয়ে দেখো, আর শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
