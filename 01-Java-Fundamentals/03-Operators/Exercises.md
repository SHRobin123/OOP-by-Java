# 03 · Operators: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder.
- Try on your own first. If you're stuck, re-read the README before asking. Full solutions are in `Solutions.md`, but open it only after you've really tried.
- When you've finished, tell me **"I finished the Operators exercises"** and I'll review your code.

**Special rule for this topic:** don't use `if` or `switch` yet. Everything here can be solved with the operators from the README, including the ternary operator.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও, যে নামে এই ফোল্ডারে আগে থেকে কোনো ফাইল নেই। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। পুরো সমাধান `Solutions.md`-তে আছে, কিন্তু সত্যিই চেষ্টা করার পরেই সেটা খুলবে। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব। **এই টপিকের বিশেষ নিয়ম:** এখনই `if` বা `switch` ব্যবহার করবে না; সবকিছু README-র অপারেটর (ternary সহ) দিয়েই সমাধান করা যায়।

---

## Exercise 1: Video Length Converter ⭐ (Easy)

A video-sharing app stores every video's length in **seconds**, but shows it to users in hours, minutes and seconds.

1. Store `3725` in an `int` called `totalSeconds`.
2. Use `/` and `%` to work out the hours, the minutes and the seconds.
3. Use the **ternary operator** to decide whether `totalSeconds` is `"even"` or `"odd"`.
4. Print:

```
Video length : 3725 seconds
Converted    : 1 h 2 min 5 s
Even or odd? : odd
```

5. Change `totalSeconds` to `86399` and run again. You should see `23 h 59 min 59 s`.

**Hint:** an hour has `3600` seconds. After you take out the full hours, what's left over can be turned into minutes.

> **বাংলায়:** একটি ভিডিও অ্যাপ প্রতিটি ভিডিওর দৈর্ঘ্য **সেকেন্ডে** রাখে, কিন্তু ইউজারকে দেখায় ঘণ্টা, মিনিট আর সেকেন্ডে। `totalSeconds`-এ `3725` রাখো, তারপর `/` আর `%` দিয়ে ঘণ্টা, মিনিট, সেকেন্ড বের করো। ternary অপারেটর দিয়ে ঠিক করো সংখ্যাটা জোড় (`"even"`) নাকি বিজোড় (`"odd"`)। ওপরের মতো প্রিন্ট করো। তারপর `86399` দিয়ে আবার চালাও; `23 h 59 min 59 s` আসা উচিত। ইঙ্গিত: এক ঘণ্টায় `3600` সেকেন্ড; পুরো ঘণ্টাগুলো বাদ দেওয়ার পর যা বাকি থাকে, সেটাকে মিনিটে রূপান্তর করো।

---

## Exercise 2: Predict the Output ⭐ (Easy)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
public class Exercise2 {
    public static void main(String[] args) {
        int a = 5;
        int b = a++;
        int c = ++a;
        System.out.println(a + " " + b + " " + c);
        int x = 10;
        x += 5;
        x -= 3;
        x *= 2;
        x /= 5;
        x %= 3;
        System.out.println(x);
        System.out.println("Sum: " + 4 + 6);
        System.out.println(4 + 6 + " is the sum");
        System.out.println(10 + 20 / 5 * 2);
        System.out.println(17 % 5 + 17 / 5);
        int zero = 0;
        boolean safe = 5 > 3 || 10 / zero == 1;
        System.out.println(safe);
        System.out.println(!(7 > 3) && 2 < 4);
    }
}
```

1. Put your prediction as a comment at the top of `Exercise2.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: one line divides by zero. Does the program crash? 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise2.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান: একটি লাইনে শূন্য দিয়ে ভাগ আছে। প্রোগ্রাম কি crash করবে?

---

## Exercise 3: Scholarship Eligibility ⭐⭐ (Medium)

Your university's student portal needs a scholarship checker. Use a `Scanner` to read three values: the student's **CGPA** (`double`), **attendance** percentage (`int`) and **monthly family income** in taka (`int`).

The rules:

- **Merit scholarship:** CGPA is at least 3.75 **and** attendance is at least 80.
- **Need-based scholarship:** CGPA is at least 3.00 **and** family income is at most 25000 **and** attendance is at least 75.
- A student is **eligible** if they qualify for merit **or** need-based (or both).
- **Tuition waiver:** 50% for merit, 25% for need-based only, otherwise 0%.

Store each rule in its own `boolean` variable, use the ternary operator for the waiver and the final message, and print:

```
Enter CGPA: 3.80
Enter attendance (%): 85
Enter monthly family income: 60000

Merit scholarship? : true
Need-based?        : false
Eligible?          : true
Tuition waiver     : 50%
Result             : Congratulations! You are eligible.
```

Test it with these three students: `3.80 / 85 / 60000`, `3.20 / 78 / 18000` and `3.90 / 70 / 15000`. (The third one is interesting: a great CGPA, but…)

**Hint:** the waiver needs a ternary *inside* a ternary: `merit ? 50 : (… ? 25 : 0)`.

> **বাংলায়:** তোমার ইউনিভার্সিটির স্টুডেন্ট পোর্টালের জন্য একটি স্কলারশিপ চেকার বানাও। `Scanner` দিয়ে তিনটি মান পড়ো: CGPA (`double`), উপস্থিতির শতকরা হার (`int`), আর পরিবারের মাসিক আয় (`int`)। **মেধাবৃত্তি:** CGPA অন্তত 3.75 **এবং** উপস্থিতি অন্তত 80। **প্রয়োজনভিত্তিক বৃত্তি:** CGPA অন্তত 3.00 **এবং** আয় সর্বোচ্চ 25000 **এবং** উপস্থিতি অন্তত 75। যেকোনো একটিতে যোগ্য হলেই স্টুডেন্ট **eligible**। টিউশন ছাড়: মেধাবৃত্তিতে 50%, শুধু প্রয়োজনভিত্তিকে 25%, নইলে 0%। প্রতিটি নিয়ম আলাদা `boolean` ভেরিয়েবলে রাখো, ছাড় আর শেষ বার্তার জন্য ternary ব্যবহার করো। তিনজন স্টুডেন্ট দিয়ে পরীক্ষা করো; তৃতীয়জনকে খেয়াল করো: CGPA দারুণ, কিন্তু… ইঙ্গিত: ছাড়ের জন্য ternary-র ভেতরে আরেকটি ternary লাগবে।

---

## Exercise 4: ATM Note Breakdown ⭐⭐ (Medium)

An ATM has notes of **1000, 500, 100, 50, 20 and 10** taka. When a customer withdraws money, it should give the **fewest notes possible** (always use the biggest note first).

1. Store the amount `2780` in an `int` variable.
2. Create a `boolean canDispense` that is `true` only if the amount is a multiple of 10.
3. Work out how many notes of each kind the ATM gives. Use `/` to count the notes and **`%=`** to update what's still left to pay.
4. Add up the total number of notes.
5. Print:

```
Amount        : 2780 taka
Can dispense? : true
1000 x 2
 500 x 1
 100 x 2
  50 x 1
  20 x 1
  10 x 1
Total notes   : 8
```

**Bonus:** read the amount with a `Scanner` instead, and try `1990` (you should get 9 notes).

> **বাংলায়:** একটি ATM-এ 1000, 500, 100, 50, 20 আর 10 টাকার নোট আছে। গ্রাহক টাকা তুললে ATM যত **কম সম্ভব** নোট দেবে, অর্থাৎ সবসময় আগে সবচেয়ে বড় নোট। `2780` টাকার জন্য হিসাব করো কোন নোট কয়টা লাগবে: `/` দিয়ে নোট গোনো, আর **`%=`** দিয়ে বাকি টাকা আপডেট করো। টাকার পরিমাণ 10-এর গুণিতক কি না, সেটা `boolean canDispense`-এ রাখো। শেষে মোট নোটের সংখ্যা প্রিন্ট করো। **বোনাস:** `Scanner` দিয়ে পরিমাণ পড়ো, আর `1990` দিয়ে চেষ্টা করো (৯টি নোট আসা উচিত)।

---

## Exercise 5: PIN Code Analyzer ⭐⭐⭐ (Challenging)

A banking app wants to warn users who choose an easy-to-guess PIN. Use a `Scanner` to read a 4-digit PIN as an `int`, then:

1. Check that it really has 4 digits (between 1000 and 9999) and store the answer in a `boolean`.
2. Extract the four digits **using only `/` and `%`** (no Strings!).
3. Calculate the **sum of the digits**, and use a ternary to say whether the sum is even or odd.
4. Build the **reversed** number (for `4729`, that's `9274`) using arithmetic.
5. Decide whether the PIN is a **palindrome** (it reads the same backwards, like `1221`).
6. The PIN is **weak** if all four digits are the same (`7777`), **or** it is a palindrome, **or** it is an ascending sequence (`1234`, `5678`).
7. Print a report like this:

```
Enter a 4-digit PIN: 4729

Valid 4-digit PIN? : true
Digits             : 4 7 2 9
Sum of digits      : 22 (even)
Reversed           : 9274
Palindrome?        : false
Strength           : OK
```

For a weak PIN, the last line should say `WEAK, choose another PIN`. Test with `4729`, `1221`, `1234` and `0123`.

**Think about it:** what happens with `0123`, and why? Write your answer as a comment. (Remember what you learned about phone numbers in 02-Data-Types.)

> **বাংলায়:** একটি ব্যাংকিং অ্যাপ সহজে অনুমানযোগ্য PIN বেছে নেওয়া ইউজারদের সতর্ক করতে চায়। `Scanner` দিয়ে একটি ৪ অঙ্কের PIN `int` হিসেবে পড়ো। তারপর: সত্যিই ৪ অঙ্কের কি না (1000 থেকে 9999-এর মধ্যে) যাচাই করো; **শুধু `/` আর `%`** দিয়ে চারটি অঙ্ক আলাদা করো (String ছাড়া!); অঙ্কগুলোর যোগফল বের করো আর ternary দিয়ে বলো সেটা জোড় নাকি বিজোড়; হিসাব করে উল্টো সংখ্যা বানাও (`4729` থেকে `9274`); PIN টি palindrome কি না (উল্টো দিক থেকে পড়লেও একই, যেমন `1221`) ঠিক করো। চারটি অঙ্কই এক হলে, **অথবা** palindrome হলে, **অথবা** ক্রমিক হলে (`1234`) PIN টি **দুর্বল**। `4729`, `1221`, `1234` আর `0123` দিয়ে পরীক্ষা করো। `0123` দিলে কী হয় আর কেন, কমেন্টে লেখো (02-Data-Types-এ ফোন নম্বর নিয়ে কী শিখেছিলে মনে করো)।
