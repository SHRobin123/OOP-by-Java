# 04 · Conditions: Solutions

🔒 **Spoiler warning: try each exercise yourself first!**

Open a solution only after you have written your own version and run it, or after you've been stuck for a while. Struggling with a problem first is where most of the learning happens. Your answer doesn't need to match mine exactly: different variable names, messages or a slightly different structure are fine, as long as the logic gives the right result for every test input.

In the outputs below, the values after each prompt (like `Enter a whole number: 17`) are what **you** type.

> **বাংলায়:** **সাবধান, নিচে সমাধান আছে!** প্রতিটি অনুশীলনী আগে নিজে লিখে রান করো; অনেকক্ষণ আটকে থাকলে তবেই সমাধান দেখো। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। তোমার উত্তর হুবহু আমার মতো হতে হবে না: নাম, বার্তা বা গঠন একটু আলাদা হলে সমস্যা নেই, প্রতিটি টেস্ট ইনপুটে ফলাফল ঠিক এলেই হলো। নিচের আউটপুটে প্রম্পটের পরের মানগুলো (যেমন `Enter a whole number: 17`) হলো যা **তুমি** টাইপ করবে।

---

## Exercise 1: Number Checker ⭐

```java
import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a whole number: ");
        int number = input.nextInt();

        // else-if ladder: exactly one of the three messages is printed
        if (number > 0) {
            System.out.println(number + " is positive.");
        } else if (number < 0) {
            System.out.println(number + " is negative.");
        } else {
            System.out.println("The number is zero.");
        }

        // nested if: the even/odd question is only asked for non-zero numbers
        if (number != 0) {
            if (number % 2 == 0) {
                System.out.println(number + " is even.");
            } else {
                System.out.println(number + " is odd.");
            }
        }

        input.close();
    }
}
```

**Output** (three runs)

```
Enter a whole number: 17
17 is positive.
17 is odd.
```

```
Enter a whole number: -8
-8 is negative.
-8 is even.
```

```
Enter a whole number: 0
The number is zero.
```

**Key idea.** The ladder needs no condition for zero: if a number is neither `> 0` nor `< 0`, the final `else` catches it. The even/odd test is **nested** inside `number != 0` because the exercise only wants it for non-zero numbers. Writing `number % 2 == 0` (rather than `number % 2 == 1` for odd) makes negative numbers work too: `-7 % 2` is `-1`, which is not `0`, so `-7` is correctly reported as odd.

> **বাংলায়:** শূন্যের জন্য ladder-এ কোনো শর্ত লাগে না: সংখ্যা যদি `> 0`-ও না হয়, `< 0`-ও না হয়, তাহলে শেষের `else` সেটাকে ধরে ফেলে। জোড়-বিজোড়ের পরীক্ষাটা `number != 0`-এর ভেতরে **nested**, কারণ অনুশীলনীতে শুধু শূন্য-নয় এমন সংখ্যার জন্যই এটা চাওয়া হয়েছে। বিজোড়ের জন্য `number % 2 == 1` না লিখে `number % 2 == 0` দিয়ে জোড় যাচাই করায় ঋণাত্মক সংখ্যাও ঠিকমতো কাজ করে: `-7 % 2` হলো `-1`, যা `0` নয়, তাই `-7` বিজোড় হিসেবেই আসে।

---

## Exercise 2: Find and Fix the Bugs ⭐

```java
import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Username: ");
        String username = input.nextLine();
        System.out.print("Marks: ");
        int marks = input.nextInt();

        if (username.equals("admin")) {         // Bug 1: == compares references; use .equals()
            System.out.println("Welcome, admin!");
        } else {
            System.out.println("Welcome, student!");
        }

        if (marks == 100) {                     // Bug 2: = stores a value; == compares
            System.out.println("Perfect score!");
        }

        if (marks >= 40) {                      // Bug 3: removed the ; after the condition
            System.out.println("You passed.");
        }

        String grade;
        if (marks >= 80) {                      // Bug 4: the highest grade must be checked FIRST
            grade = "A+";
        } else if (marks >= 60) {
            grade = "B";
        } else if (marks >= 40) {
            grade = "D";
        } else {                                // Bug 5: final else, so grade always gets a value
            grade = "F";
        }
        System.out.println("Grade: " + grade);

        int choice = 2;
        switch (choice) {
            case 1:
                System.out.println("You chose: View result");
                break;                          // Bug 6: every case needs a break
            case 2:
                System.out.println("You chose: Print transcript");
                break;
            case 3:
                System.out.println("You chose: Logout");
                break;
        }

        input.close();
    }
}
```

**Output** (two runs)

```
Username: admin
Marks: 85
Welcome, admin!
You passed.
Grade: A+
You chose: Print transcript
```

```
Username: rahim
Marks: 25
Welcome, student!
Grade: F
You chose: Print transcript
```

**Key idea.** The compiler only found two bugs, and not even at the same time:

1. First it reported `incompatible types: int cannot be converted to boolean` for `if (marks = 100)` (bug 2).
2. After that was fixed, it reported `variable grade might not have been initialized` (bug 5), because without a final `else`, a student with 25 marks would never get a grade.

The other four bugs only show up when you **run** the program. With just the two compile fixes, typing `admin` and `85` prints `Welcome, student!` (bug 1: `==` on a String from the keyboard), `Grade: D` (bug 4: the ladder stops at `marks >= 40`), and both `Print transcript` and `Logout` (bug 6: fall-through). Typing `25` still prints `You passed.` (bug 3: the `;` ends the `if`, so the block always runs). This is why testing with several inputs matters: a program that compiles is not necessarily correct.

**Alternative for bug 6:** replace the whole classic switch with an enhanced one (`case 1 -> …`), which has no fall-through at all.

> **বাংলায়:** কম্পাইলার মাত্র দুটি বাগ ধরেছে, তাও একসাথে নয়: প্রথমে `if (marks = 100)`-এর জন্য `incompatible types` (বাগ ২), সেটা ঠিক করার পরে `variable grade might not have been initialized` (বাগ ৫), কারণ শেষের `else` না থাকলে ২৫ নম্বর পাওয়া স্টুডেন্ট কোনো গ্রেডই পেত না। বাকি চারটি বাগ শুধু প্রোগ্রাম **চালালেই** ধরা পড়ে: `admin` আর `85` দিলে `Welcome, student!` আসে (String-এ `==`), `Grade: D` আসে (ladder `marks >= 40`-এই থেমে যায়), আর `Print transcript`-এর সাথে `Logout`-ও আসে (fall-through)। `25` দিলেও `You passed.` আসে, কারণ `;` দিয়ে `if` শেষ হয়ে যাওয়ায় ব্লকটা সবসময় চলে। এজন্যই কয়েকটি ইনপুট দিয়ে পরীক্ষা করা জরুরি: কম্পাইল হওয়া মানেই প্রোগ্রাম ঠিক, তা নয়। বাগ ৬-এর বিকল্প সমাধান: পুরো classic switch-কে enhanced switch (`case 1 -> …`) দিয়ে বদলে দাও, যাতে fall-through-ই নেই।

---

## Exercise 3: Delivery Fee and Discount ⭐⭐

```java
import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("City: ");
        String city = input.nextLine();             // nextLine: city names can have spaces
        System.out.print("Order amount: ");
        double amount = input.nextDouble();
        System.out.print("Member (yes/no): ");
        String memberAnswer = input.next();         // next: reads one word

        // Strings are compared with equalsIgnoreCase, so "dhaka" and "DHAKA" also work
        boolean insideDhaka = city.equalsIgnoreCase("Dhaka");
        boolean isMember = memberAnswer.equalsIgnoreCase("yes");

        // Nested if: the free-delivery limit depends on the city
        double deliveryFee;
        if (insideDhaka) {
            if (amount >= 2000) {
                deliveryFee = 0;
            } else {
                deliveryFee = 60;
            }
        } else {
            if (amount >= 3000) {
                deliveryFee = 0;
            } else {
                deliveryFee = 120;
            }
        }

        // Combined condition: BOTH must be true for the discount
        double discount = 0;
        if (isMember && amount >= 1000) {
            discount = amount * 0.10;
        }

        double total = amount - discount + deliveryFee;

        System.out.println();
        System.out.println("----- Receipt -----");
        System.out.println("Order amount : " + amount);
        System.out.println("Discount     : " + discount);
        System.out.println("Delivery fee : " + deliveryFee);
        System.out.println("Total        : " + total);

        input.close();
    }
}
```

**Output** (four runs)

```
City: Dhaka
Order amount: 2500
Member (yes/no): no

----- Receipt -----
Order amount : 2500.0
Discount     : 0.0
Delivery fee : 0.0
Total        : 2500.0
```

```
City: sylhet
Order amount: 1500
Member (yes/no): yes

----- Receipt -----
Order amount : 1500.0
Discount     : 150.0
Delivery fee : 120.0
Total        : 1470.0
```

```
City: DHAKA
Order amount: 800
Member (yes/no): yes

----- Receipt -----
Order amount : 800.0
Discount     : 0.0
Delivery fee : 60.0
Total        : 860.0
```

```
City: Cox's Bazar
Order amount: 3200
Member (yes/no): YES

----- Receipt -----
Order amount : 3200.0
Discount     : 320.0
Delivery fee : 0.0
Total        : 2880.0
```

**Key idea.** Turning each rule into a well-named `boolean` first (`insideDhaka`, `isMember`) keeps the conditions short. The delivery fee uses a **nested if**, because the free-delivery limit (2000 or 3000) depends on the outer question (inside Dhaka?). The discount uses **`&&`**, because both parts must be true and there's no separate message for each failure. `equalsIgnoreCase` makes `dhaka`, `Dhaka` and `DHAKA` all match.

**Alternatives:** the fee could also be an else-if ladder with combined conditions:

```java
if (insideDhaka && amount >= 2000 || !insideDhaka && amount >= 3000) {
    deliveryFee = 0;
} else if (insideDhaka) {
    deliveryFee = 60;
} else {
    deliveryFee = 120;
}
```

It works (`&&` is evaluated before `||`), but most people find the nested version easier to read.

> **বাংলায়:** প্রতিটি নিয়মকে আগে একটি ভালো নামের `boolean`-এ রাখায় (`insideDhaka`, `isMember`) শর্তগুলো ছোট আর পরিষ্কার থাকে। ডেলিভারি ফি-তে **nested if** ব্যবহার হয়েছে, কারণ ফ্রি ডেলিভারির সীমা (২০০০ নাকি ৩০০০) বাইরের প্রশ্নের (ঢাকার ভেতরে কি না) ওপর নির্ভর করে। ছাড়ের জন্য **`&&`**, কারণ দুটি শর্তই সত্য হতে হবে, আর আলাদা আলাদা বার্তার দরকার নেই। `equalsIgnoreCase`-এর কারণে `dhaka`, `Dhaka`, `DHAKA` সবই মেলে। বিকল্প হিসেবে `&&` আর `||` মিশিয়ে একটি ladder-এও লেখা যায়, তবে বেশিরভাগ মানুষের কাছে nested সংস্করণটাই পড়তে সহজ লাগে।

---

## Exercise 4: ATM Menu ⭐⭐

```java
import java.util.Scanner;

public class Exercise4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = 5000.0;

        System.out.println("===== ATM Menu =====");
        System.out.println("1. Check balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Your balance is " + balance + " taka.");
            case 2 -> {
                // A case with several statements goes inside braces
                System.out.print("Amount to deposit: ");
                double amount = input.nextDouble();
                if (amount > 0) {
                    balance += amount;
                    System.out.println("Deposited " + amount + " taka. New balance: " + balance + " taka.");
                } else {
                    System.out.println("Invalid amount.");
                }
            }
            case 3 -> {
                System.out.print("Amount to withdraw: ");
                double amount = input.nextDouble();
                if (amount <= 0) {
                    System.out.println("Invalid amount.");
                } else if (amount > balance) {
                    System.out.println("Insufficient balance. Your balance is " + balance + " taka.");
                } else {
                    balance -= amount;
                    System.out.println("Please take your cash: " + amount + " taka.");
                    System.out.println("Remaining balance: " + balance + " taka.");
                }
            }
            case 4 -> System.out.println("Thank you for banking with us.");
            default -> System.out.println("Invalid choice. Please choose 1 to 4.");
        }

        input.close();
    }
}
```

**Output** (five runs; the menu is printed every time, shown in full only for the first)

```
===== ATM Menu =====
1. Check balance
2. Deposit
3. Withdraw
4. Exit
Choose an option: 1
Your balance is 5000.0 taka.
```

```
Choose an option: 2
Amount to deposit: 1500
Deposited 1500.0 taka. New balance: 6500.0 taka.
```

```
Choose an option: 3
Amount to withdraw: 2000
Please take your cash: 2000.0 taka.
Remaining balance: 3000.0 taka.
```

```
Choose an option: 3
Amount to withdraw: 8000
Insufficient balance. Your balance is 5000.0 taka.
```

```
Choose an option: 9
Invalid choice. Please choose 1 to 4.
```

**Key idea.** The enhanced `switch` picks the menu option, and an `if-else` ladder **inside** a case checks the amount. Notice that both case 2 and case 3 declare a variable called `amount`. That's allowed, because each one lives inside its own `{ }` block (remember the scope rule from 01-Variables). The order of the withdrawal checks matters: invalid amounts are rejected first, then amounts bigger than the balance, and only the remaining case actually changes `balance`.

**Bonus (loop version):** put everything from the menu down to the end of the `switch` inside `while (true) { … }`, and change case 4 to `case 4 -> { System.out.println("Thank you for banking with us."); input.close(); return; }`. Also **delete** the last `input.close();` after the loop: the loop can only end through that `return`, so the compiler would report the line after it as `unreachable statement`. Now the ATM keeps running (and the balance keeps its new value) until the user chooses 4. You'll learn cleaner ways to write this in 05-Loops.

> **বাংলায়:** Enhanced `switch` মেনুর অপশন বেছে নেয়, আর একটি case-এর **ভেতরে** `if-else` ladder টাকার পরিমাণ যাচাই করে। খেয়াল করো, case 2 আর case 3 দুটোতেই `amount` নামে ভেরিয়েবল আছে; এটা চলে, কারণ প্রতিটি তার নিজের `{ }` ব্লকের ভেতরে থাকে (01-Variables-এর scope-এর নিয়ম মনে করো)। টাকা তোলার শর্তগুলোর ক্রম গুরুত্বপূর্ণ: আগে ভুল পরিমাণ বাতিল, তারপর ব্যালেন্সের চেয়ে বেশি পরিমাণ বাতিল, আর শুধু বাকি ক্ষেত্রেই আসলে `balance` বদলায়। **বোনাস:** মেনু থেকে `switch`-এর শেষ পর্যন্ত সবকিছু `while (true) { … }`-এর ভেতরে রাখো, আর case 4-এ বিদায়বার্তার পরে `input.close();` ও `return;` দাও। লুপের পরের শেষ `input.close();` লাইনটা **মুছে ফেলো**: লুপ শুধু ওই `return` দিয়েই শেষ হয়, তাই এর পরের লাইনকে কম্পাইলার `unreachable statement` বলবে। তাহলে ৪ না চাপা পর্যন্ত ATM চলতে থাকবে, আর ব্যালেন্সও নতুন মান ধরে রাখবে। এর আরও পরিষ্কার উপায় 05-Loops-এ শিখবে।

---

## Exercise 5: Date Validator ⭐⭐⭐

```java
import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = input.nextInt();
        System.out.print("Enter month: ");
        int month = input.nextInt();
        System.out.print("Enter year: ");
        int year = input.nextInt();

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;

        // Classic switch with intentional fall-through:
        // months with the same number of days share one block of code.
        int daysInMonth;
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                daysInMonth = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                daysInMonth = 30;
                break;
            case 2:
                daysInMonth = isLeap ? 29 : 28;
                break;
            default:
                daysInMonth = 0;            // 0 means "not a real month"
        }

        // Enhanced switch expression: turns the month number into a name
        String monthName = switch (month) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> "Unknown";
        };

        System.out.println();
        if (year < 1) {
            System.out.println("Invalid date: the year must be 1 or later.");
        } else if (daysInMonth == 0) {
            System.out.println("Invalid date: there is no month " + month + ".");
        } else if (day < 1) {
            System.out.println("Invalid date: the day must be at least 1.");
        } else if (day > daysInMonth) {
            System.out.println("Invalid date: " + monthName + " " + year + " has only " + daysInMonth + " days.");
        } else {
            System.out.println(day + " " + monthName + " " + year + " is a valid date.");

            // Bonus: day of the year. Fall-through ON PURPOSE: starting at this month,
            // keep falling down and add the days of every EARLIER month.
            int dayOfYear = day;
            switch (month) {
                case 12:
                    dayOfYear += 30;        // November
                case 11:
                    dayOfYear += 31;        // October
                case 10:
                    dayOfYear += 30;        // September
                case 9:
                    dayOfYear += 31;        // August
                case 8:
                    dayOfYear += 31;        // July
                case 7:
                    dayOfYear += 30;        // June
                case 6:
                    dayOfYear += 31;        // May
                case 5:
                    dayOfYear += 30;        // April
                case 4:
                    dayOfYear += 31;        // March
                case 3:
                    dayOfYear += isLeap ? 29 : 28;  // February
                case 2:
                    dayOfYear += 31;        // January
            }
            System.out.println("It is day " + dayOfYear + " of the year.");
        }

        input.close();
    }
}
```

**Output** (six runs, with the bonus)

```
Enter day: 21
Enter month: 2
Enter year: 2025

21 February 2025 is a valid date.
It is day 52 of the year.
```

```
Enter day: 29
Enter month: 2
Enter year: 2024

29 February 2024 is a valid date.
It is day 60 of the year.
```

```
Enter day: 29
Enter month: 2
Enter year: 2023

Invalid date: February 2023 has only 28 days.
```

```
Enter day: 31
Enter month: 4
Enter year: 2025

Invalid date: April 2025 has only 30 days.
```

```
Enter day: 16
Enter month: 12
Enter year: 2025

16 December 2025 is a valid date.
It is day 350 of the year.
```

```
Enter day: 10
Enter month: 13
Enter year: 2025

Invalid date: there is no month 13.
```

**Key idea.** This program uses every tool from the topic, each where it fits best:

- **Classic switch with grouped cases** for the days in a month: seven months share `31`, four share `30`. (An enhanced switch could do the same with `case 1, 3, 5, 7, 8, 10, 12 -> 31;`.)
- **Enhanced switch expression** for the month name: one value in, one value out, with a `default` to cover everything.
- **Else-if ladder** for the result: the checks run in a sensible order, and the **first** problem found is the one reported. The month must be checked before the day, because "has only N days" makes no sense for month 13.
- **Fall-through on purpose** in the bonus. For December (`case 12`), execution falls through all eleven cases, adding November, October, … January. For March, it starts at `case 3` and adds only February and January. January has no case, so `dayOfYear` simply stays equal to `day`.

If you compile the bonus with `javac -Xlint:all`, Java warns `possible fall-through into case` for each of those cases. Here that's exactly what we want, which is why the comment says "Fall-through ON PURPOSE": always leave a comment like that, so the next reader doesn't "fix" it by adding `break`s.

> **বাংলায়:** এই প্রোগ্রামে টপিকের প্রতিটি হাতিয়ার তার সবচেয়ে উপযুক্ত জায়গায় ব্যবহার হয়েছে। মাসের দিনের জন্য **গ্রুপ করা case-সহ classic switch**: সাতটি মাসের ৩১ দিন, চারটির ৩০। মাসের নামের জন্য **enhanced switch expression**: একটি মান ঢোকে, একটি মান বের হয়। ফলাফলের জন্য **else-if ladder**: শর্তগুলো যুক্তিসংগত ক্রমে চলে, আর **প্রথম** যে সমস্যা পাওয়া যায় সেটাই জানানো হয়; দিনের আগে মাস যাচাই করতে হবে, কারণ ১৩ নম্বর মাসের জন্য "মাত্র N দিন আছে" বলার কোনো মানে নেই। বোনাসে **ইচ্ছাকৃত fall-through**: ডিসেম্বরের জন্য (`case 12`) কোড এগারোটি case পেরিয়ে নামতে নামতে নভেম্বর থেকে জানুয়ারি পর্যন্ত সব মাসের দিন যোগ করে; মার্চের জন্য শুরু হয় `case 3` থেকে, তাই শুধু ফেব্রুয়ারি আর জানুয়ারি যোগ হয়। `javac -Xlint:all` দিয়ে কম্পাইল করলে জাভা এখানে fall-through-এর warning দেয়; কিন্তু আমরা এটাই চাই, তাই কমেন্টে "Fall-through ON PURPOSE" লেখা আছে। এমন কমেন্ট সবসময় রাখবে, যাতে পরে কেউ `break` বসিয়ে "ঠিক" করে না ফেলে।
