# 04 · Lambdas and Streams: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own **first**, even if you get stuck. Struggling with a problem is where most of the learning happens. Use this file to check your work or to get unstuck on one step, not as a starting point.

> **বাংলায়:** ⚠️ **সতর্কতা:** এখানে সম্পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী আগে **নিজে** চেষ্টা করো, আটকে গেলেও। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। এই ফাইলটা নিজের কাজ মিলিয়ে দেখতে বা কোনো এক ধাপে আটকে গেলে সাহায্য নিতে ব্যবহার করো, শুরু করার জায়গা হিসেবে নয়।

**About these files:** each solution is **one file** (`Exercise1.java` … `Exercise5.java`). Extra types (`FeeRule` in Exercise 1, `Transaction` in Exercise 5) are written in the same file **without** `public`, and their names don't clash with any other file in this folder, so you can run each one with `java ExerciseN.java`. Exercises 2 to 5 also use `Post`, `Student`, `Product`, `DiscountRule` and `Account` from this folder, which Java finds automatically. In a real project, each class would go in its own file.

Your solution doesn't have to match these line for line. Streams especially can be written in many correct ways. If your output is the same and your code is clear, it's correct.

> **বাংলায়:** প্রতিটি সমাধান **একটি ফাইলেই** লেখা। বাড়তি টাইপগুলো (Exercise 1-এ `FeeRule`, Exercise 5-এ `Transaction`) একই ফাইলে `public` ছাড়া লেখা, আর এদের নাম এই ফোল্ডারের অন্য কোনো ফাইলের সাথে মেলে না, তাই `java ExerciseN.java` দিয়ে সরাসরি রান করা যাবে। Exercise 2 থেকে 5 এই ফোল্ডারের `Post`, `Student`, `Product`, `DiscountRule` আর `Account` ক্লাসও ব্যবহার করে, জাভা নিজেই সেগুলো খুঁজে নেয়। আসল প্রজেক্টে অবশ্য প্রতিটি ক্লাস আলাদা ফাইলে রাখা হয়। তোমার সমাধান হুবহু এমন হতে হবে না; বিশেষ করে stream অনেকভাবে সঠিকভাবে লেখা যায়। আউটপুট একই হলে আর কোড পরিষ্কার হলে সেটাও সঠিক।

---

## Exercise 1: Lambdas for a Mobile Banking App ⭐

**`Exercise1.java`**

```java
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

// Exercise 1: Lambdas for a mobile banking app
public class Exercise1 {

    public static void main(String[] args) {

        // 1. The anonymous class from the exercise, rewritten as a one-line lambda
        FeeRule cashOut = amount -> amount * 0.015;    // 1.5% of the amount
        FeeRule sameBank = amount -> 0;                // always free
        FeeRule otherBank = amount -> 25;              // flat 25 Tk

        // 2. One method, three behaviours
        System.out.println("=== Fees ===");
        showFee("Cash out", 5000, cashOut);
        showFee("Same bank", 5000, sameBank);
        showFee("Other bank", 5000, otherBank);

        // 3. The four built-in functional interfaces
        Predicate<Double> needsOtp = amount -> amount >= 10000;
        Function<Double, String> toTaka = amount -> String.format("%.2f Tk", amount);
        Consumer<String> sms = message -> System.out.println("  [SMS] " + message);
        Supplier<String> otp = () -> "OTP-4821";

        // 4. Use them together
        System.out.println();
        System.out.println("=== Transfers ===");
        double[] amounts = {2500, 25000};
        for (double amount : amounts) {
            System.out.println("Sending " + toTaka.apply(amount));
            if (needsOtp.test(amount)) {
                sms.accept("Your OTP is " + otp.get());
            } else {
                sms.accept("No OTP needed");
            }
        }
    }

    // Receives BEHAVIOUR (a FeeRule) as a parameter
    static void showFee(String label, double amount, FeeRule rule) {
        System.out.println(label + ": " + amount + " Tk -> fee " + rule.fee(amount) + " Tk");
    }
}

// Our own functional interface: exactly ONE abstract method
@FunctionalInterface
interface FeeRule {
    double fee(double amount);
}
```

**Output**

```
=== Fees ===
Cash out: 5000.0 Tk -> fee 75.0 Tk
Same bank: 5000.0 Tk -> fee 0.0 Tk
Other bank: 5000.0 Tk -> fee 25.0 Tk

=== Transfers ===
Sending 2500.00 Tk
  [SMS] No OTP needed
Sending 25000.00 Tk
  [SMS] Your OTP is OTP-4821
```

**Key ideas.**

- **Anonymous class → lambda.** `FeeRule` has one abstract method, so Java already knows the method's name (`fee`), its return type (`double`) and that you're overriding it. Only the parameter and the body are left: `amount -> amount * 0.015`.
- **`amount -> 0` and `amount -> 25` are fine** even though the method returns `double`: the `int` values are widened to `0.0` and `25.0` automatically. That's why the output shows `fee 0.0 Tk` and `fee 25.0 Tk`.
- **Behaviour as a parameter.** `showFee` doesn't know or care how the fee is calculated. The caller decides by passing a different lambda. This is the same idea as `printPrice(..., DiscountRule rule)` in `Practice.java`, and it's the heart of the Strategy pattern you'll meet in 06-Design-Patterns.
- **Each built-in interface has its own method name:** `test` for `Predicate`, `apply` for `Function`, `accept` for `Consumer`, `get` for `Supplier`. Mixing them up (`needsOtp.apply(...)`) is a common compile error.
- **Why `Predicate<Double>` and not `Predicate<double>`?** Generics only work with classes, so you use the wrapper class `Double` (from the Generics topic). Java converts between `double` and `Double` for you.

> **বাংলায়:** `FeeRule`-এ একটাই abstract method, তাই মেথডের নাম (`fee`), return type (`double`) আর override করার কথা জাভা আগে থেকেই জানে; থাকে শুধু প্যারামিটার আর body: `amount -> amount * 0.015`। Return type `double` হলেও `amount -> 0` লেখা চলে, কারণ `int` নিজে থেকেই `0.0`-তে রূপান্তরিত হয়; তাই আউটপুটে `0.0` আর `25.0` দেখায়। `showFee` জানে না ফি কীভাবে হিসাব হয়; কে কোন lambda পাঠাবে সেটাই ঠিক করে দেয়। এটাই `Practice.java`-র `printPrice` আর Design Patterns-এর Strategy প্যাটার্নের মূল ধারণা। প্রতিটি built-in interface-এর মেথডের নাম আলাদা: `Predicate`-এর `test`, `Function`-এর `apply`, `Consumer`-এর `accept`, `Supplier`-এর `get`। আর generics শুধু ক্লাসের সাথে কাজ করে, তাই `Predicate<double>` নয়, wrapper class দিয়ে `Predicate<Double>` লিখতে হয়।

---

## Exercise 2: Find and Fix the Bugs ⭐

**`Exercise2.java`** (fixed)

```java
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;   // FIX 3: Collectors must be imported

public class Exercise2 {
    public static void main(String[] args) {
        List<Post> posts = List.of(
                new Post("rahim_dev", "Streams make loops so short", 95, 30),
                new Post("robin.codes", "Finished my first Java project!", 240, 18),
                new Post("tanvir99", "Lambdas explained in 1 minute", 180, 50),
                new Post("rahim_dev", "Coffee + code", 35, 1));

        // 1. Total likes
        // FIX 4: a lambda can't change a local variable, so let the stream add up the likes
        int totalLikes = posts.stream().mapToInt(Post::getLikes).sum();
        System.out.println("Total likes   : " + totalLikes);

        // 2. Average shares
        // FIX 2: average() returns an OptionalDouble; orElse(0) takes the number out
        double averageShares = posts.stream().mapToInt(Post::getShares).average().orElse(0);
        System.out.println("Average shares: " + averageShares);

        // 3. Texts of popular posts (100+ likes)
        List<String> popular = posts.stream()
                .filter(p -> p.getLikes() >= 100)
                .map(Post::getText)            // FIX 1: no brackets in a method reference
                .collect(Collectors.toList());
        System.out.println("Popular       : " + popular);

        // 4. The most liked post
        // FIX 5: a stream never changes the list, and the old line had no terminal operation.
        //        Ask the stream for the answer instead: max(...) returns an Optional<Post>.
        Post mostLiked = posts.stream()
                .max(Comparator.comparingInt(Post::getLikes))
                .get();                        // safe here: the list is not empty
        System.out.println("Most liked    : " + mostLiked.getText());
    }
}
```

**Output**

```
Total likes   : 550
Average shares: 24.75
Popular       : [Finished my first Java project!, Lambdas explained in 1 minute]
Most liked    : Finished my first Java project!
```

**The five fixes, and what Java really said:**

| # | Bug | What happened | Fix |
|---|---|---|---|
| 1 | `.map(Post::getText())` | Round 1: `')' or ',' expected` | No brackets in a method reference: `Post::getText` |
| 2 | `double averageShares = ... .average();` | Round 2: `incompatible types: OptionalDouble cannot be converted to double` | `.average().orElse(0)` |
| 3 | `Collectors` not imported | Round 2: `cannot find symbol … symbol: variable Collectors` | `import java.util.stream.Collectors;` |
| 4 | `posts.forEach(p -> totalLikes = totalLikes + p.getLikes());` | Round 3: `local variables referenced from a lambda expression must be final or effectively final` | Let the stream do the adding: `posts.stream().mapToInt(Post::getLikes).sum()` |
| 5 | `posts.stream().sorted(...);` then `posts.get(0)` | No error. It printed `Most liked    : Streams make loops so short` (95 likes) | Ask the stream for the answer: `posts.stream().max(...).get()` |

**Why three rounds?** `javac` works in stages. It first reads the *shape* of the code (syntax), and stops there if it finds a syntax error like bug 1. Next it checks *types* (bugs 2 and 3). Only when the types are right does it check *how variables are used* (bug 4). So don't panic when new errors appear after you fix old ones: you're making progress.

**Bug 5 is the important lesson.** It has two problems at once. First, the stream has **no terminal operation**, so it never runs at all. Second, even with one, a stream **never changes its source**: `posts` (a `List.of` list, which can't change anyway) keeps its original order, and `posts.get(0)` is still Rahim's 95-like post. To get an answer out of a stream, you must *take* the result: `max(...)` returns an `Optional<Post>`, and `.get()` is safe here because the list isn't empty.

**Another way for fix 5:** `posts.stream().sorted(Comparator.comparingInt(Post::getLikes).reversed()).findFirst().get()`. It works, but `max` says what you mean and doesn't need to sort everything.

> **বাংলায়:** পাঁচটি সংশোধন: method reference-এ `()` বাদ দেওয়া; `average()`-এর পরে `.orElse(0)` দেওয়া (এটা `OptionalDouble` দেয়, সরাসরি `double` নয়); `Collectors` import করা; আর lambda-র ভেতরে local ভেরিয়েবল না বদলে stream-এর `sum()` দিয়ে যোগ করা। কম্পাইলার তিন ধাপে কাজ করে: আগে কোডের গঠন (syntax) দেখে, তারপর টাইপ, আর সবশেষে ভেরিয়েবল কীভাবে ব্যবহার হচ্ছে; তাই একটা ঠিক করলে নতুন error এলে ভয় পেয়ো না, তুমি এগোচ্ছ।
>
> ৫ নম্বর ভুলটাই আসল শিক্ষা, আর এতে দুটো সমস্যা একসাথে: প্রথমত stream-এ কোনো **terminal operation নেই**, তাই সেটা আদৌ চলে না; দ্বিতীয়ত, চললেও stream কখনো তার **source বদলায় না**, তাই `posts.get(0)` এখনো Rahim-এর ৯৫ লাইকের পোস্ট। Stream থেকে উত্তর পেতে হলে ফলাফলটা *নিতে* হয়: `max(...)` একটা `Optional<Post>` দেয়, আর list খালি নয় বলে এখানে `.get()` নিরাপদ।

---

## Exercise 3: Student Result Dashboard ⭐⭐

**`Exercise3.java`**

```java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// Exercise 3: Student result dashboard (uses Student.java from this folder)
public class Exercise3 {

    public static void main(String[] args) {

        List<Student> students = List.of(
                new Student("Sabbir Hossain Robin", "CSE", 3.92),
                new Student("Tanvir Hasan", "EEE", 3.45),
                new Student("Farhana Akter", "CSE", 3.78),
                new Student("Rakib Hossain", "BBA", 3.60),
                new Student("Sadia Islam", "CSE", 2.35),
                new Student("Mehedi Hasan", "EEE", 3.88),
                new Student("Arif Rahman", "BBA", 2.95),
                new Student("Jannatul Ferdous", "CSE", 3.45));

        // 1. Ranking: highest CGPA first; equal CGPA -> by name
        System.out.println("=== 1. Ranking ===");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getCgpa).reversed()
                        .thenComparing(Student::getName))
                .forEach(s -> System.out.println("  " + s));

        // 2. Dean's list
        long deansCount = students.stream()
                .filter(s -> s.getCgpa() >= 3.75)
                .count();
        String deansNames = students.stream()
                .filter(s -> s.getCgpa() >= 3.75)
                .map(Student::getName)
                .sorted()
                .collect(Collectors.joining(", "));
        System.out.println();
        System.out.println("=== 2. Dean's list (3.75+) ===");
        System.out.println(deansCount + " students: " + deansNames);

        // 3. CSE students, best first: the loop way and the stream way
        System.out.println();
        System.out.println("=== 3. CSE students, best first ===");
        System.out.println("Loop   : " + cseNamesWithLoop(students));
        System.out.println("Stream : " + cseNamesWithStream(students));

        // 4. Average CGPA per department
        System.out.println();
        System.out.println("=== 4. Department averages ===");
        List.of("CSE", "EEE", "BBA", "Pharmacy").forEach(dept ->
                System.out.println("  " + dept + ": " + String.format("%.2f", averageCgpa(students, dept))));

        // 5. Probation check
        System.out.println();
        System.out.println("=== 5. Probation check ===");
        System.out.println("Anyone below 2.50? " + students.stream().anyMatch(s -> s.getCgpa() < 2.5));
        System.out.println("Everyone 2.00+?    " + students.stream().allMatch(s -> s.getCgpa() >= 2.0));
        System.out.println("On probation       : " + students.stream()
                .filter(s -> s.getCgpa() < 2.5)
                .map(Student::getName)
                .collect(Collectors.toList()));

        // 6. Optional results
        System.out.println();
        System.out.println("=== 6. Optional ===");
        Optional<Student> eeeTopper = students.stream()
                .filter(s -> s.getDepartment().equals("EEE"))
                .max(Comparator.comparingDouble(Student::getCgpa));
        eeeTopper.ifPresent(s -> System.out.println("EEE topper           : " + s.getName()));

        String firstPharmacy = students.stream()
                .filter(s -> s.getDepartment().equals("Pharmacy"))
                .map(Student::getName)
                .findFirst()
                .orElse("No Pharmacy students");
        System.out.println("First Pharmacy student: " + firstPharmacy);
    }

    // The "how" way: copy, sort, loop, check, add
    static List<String> cseNamesWithLoop(List<Student> students) {
        List<Student> sorted = new ArrayList<>(students);   // List.of can't be sorted, so copy it
        sorted.sort(Comparator.comparingDouble(Student::getCgpa).reversed());
        List<String> names = new ArrayList<>();
        for (Student s : sorted) {
            if (s.getDepartment().equals("CSE")) {
                names.add(s.getName());
            }
        }
        return names;
    }

    // The "what" way: one pipeline
    static List<String> cseNamesWithStream(List<Student> students) {
        return students.stream()
                .filter(s -> s.getDepartment().equals("CSE"))
                .sorted(Comparator.comparingDouble(Student::getCgpa).reversed())
                .map(Student::getName)
                .collect(Collectors.toList());
    }

    // Average CGPA of one department; 0.0 when the department has no students
    static double averageCgpa(List<Student> students, String department) {
        return students.stream()
                .filter(s -> s.getDepartment().equals(department))
                .mapToDouble(Student::getCgpa)
                .average()
                .orElse(0.0);
    }
}
```

**Output**

```
=== 1. Ranking ===
  Sabbir Hossain Robin (CSE, 3.92)
  Mehedi Hasan (EEE, 3.88)
  Farhana Akter (CSE, 3.78)
  Rakib Hossain (BBA, 3.6)
  Jannatul Ferdous (CSE, 3.45)
  Tanvir Hasan (EEE, 3.45)
  Arif Rahman (BBA, 2.95)
  Sadia Islam (CSE, 2.35)

=== 2. Dean's list (3.75+) ===
3 students: Farhana Akter, Mehedi Hasan, Sabbir Hossain Robin

=== 3. CSE students, best first ===
Loop   : [Sabbir Hossain Robin, Farhana Akter, Jannatul Ferdous, Sadia Islam]
Stream : [Sabbir Hossain Robin, Farhana Akter, Jannatul Ferdous, Sadia Islam]

=== 4. Department averages ===
  CSE: 3.38
  EEE: 3.67
  BBA: 3.28
  Pharmacy: 0.00

=== 5. Probation check ===
Anyone below 2.50? true
Everyone 2.00+?    true
On probation       : [Sadia Islam]

=== 6. Optional ===
EEE topper           : Mehedi Hasan
First Pharmacy student: No Pharmacy students
```

**Key ideas.**

- **The answer to the ranking question:** Jannatul and Tanvir both have 3.45. `.reversed()` handles the CGPA order, and `.thenComparing(Student::getName)` breaks the tie alphabetically, so "Jannatul" comes before "Tanvir" even though Tanvir is earlier in the list.
- **Order matters in a comparator chain.** `.reversed()` is applied to the CGPA comparator *before* `.thenComparing(...)` is added, so only the CGPA order is reversed and names still go A to Z. If you wrote `.thenComparing(...)` first and `.reversed()` last, the names would be reversed too.
- **Loop vs stream.** Both versions of part 3 give the same list. The loop version needs a copy (`List.of` can't be sorted in place), an empty result list, an `if` and an `add`. The stream version reads like the question: *filter CSE, sort by CGPA, take the names, collect*.
- **`orElse(0.0)` saves the Pharmacy line.** The average of zero students doesn't exist, so `average()` returns an empty `OptionalDouble`, and `orElse(0.0)` gives a safe fallback instead of a crash.
- **A lambda can use a method parameter** (`department` in `averageCgpa`) because it never changes after the method starts: it's *effectively final*.
- **Two pipelines, not one, for part 2.** A stream can be used only once, so the count and the names each start a fresh `students.stream()`. (You could also collect the names into a list once and use `list.size()`.)

> **বাংলায়:** Jannatul আর Tanvir দুজনেরই CGPA 3.45; `.reversed()` CGPA-র ক্রম ঠিক করে, আর সমান হলে `.thenComparing(Student::getName)` নামের বর্ণানুক্রমে সাজায়, তাই মূল list-এ Tanvir আগে থাকলেও আউটপুটে Jannatul আগে। Comparator-এর শিকলে ক্রম গুরুত্বপূর্ণ: `.reversed()` শুধু CGPA-র comparator-এ প্রয়োগ হয়েছে, তাই নাম A থেকে Z-ই থাকে; শেষে `.reversed()` দিলে নামও উল্টে যেত। ৩ নম্বর অংশে লুপ আর stream একই ফলাফল দেয়, কিন্তু লুপে কপি, খালি list, `if` আর `add` লাগে, আর stream প্রশ্নটার মতোই পড়া যায়। Pharmacy-তে কেউ নেই, তাই `average()` খালি `OptionalDouble` দেয়, আর `orElse(0.0)` ক্র্যাশের বদলে নিরাপদ মান দেয়। `averageCgpa`-র প্যারামিটার `department` মেথডের ভেতরে কখনো বদলায় না, তাই সেটা *effectively final*, আর lambda সেটা ব্যবহার করতে পারে। একটা stream একবারই ব্যবহার করা যায়, তাই ২ নম্বর অংশে সংখ্যা আর নামের জন্য দুটো আলাদা `students.stream()`।

---

## Exercise 4: Online Shop Inventory Report ⭐⭐

**`Exercise4.java`**

```java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Exercise 4: Online shop inventory report
// Uses Product.java and DiscountRule.java from this folder.
public class Exercise4 {

    public static void main(String[] args) {

        // The same catalogue as Main.java
        List<Product> products = new ArrayList<>();
        products.add(new Product("Wireless Mouse", "Electronics", 850, 4.5, 40));
        products.add(new Product("Mechanical Keyboard", "Electronics", 4500, 4.7, 15));
        products.add(new Product("Headphones", "Electronics", 12500, 4.8, 5));
        products.add(new Product("Java Programming Book", "Books", 950, 4.6, 25));
        products.add(new Product("Data Structures Book", "Books", 780, 4.2, 0));
        products.add(new Product("Cotton Panjabi", "Fashion", 2200, 4.1, 12));
        products.add(new Product("Smart Watch", "Electronics", 6800, 3.9, 8));
        products.add(new Product("Backpack", "Fashion", 1600, 4.4, 0));

        // 1. Lambdas stored in variables, then reused
        Predicate<Product> inStock = p -> p.getStock() > 0;
        Predicate<Product> highlyRated = p -> p.getRating() >= 4.5;

        System.out.println("=== 1. Recommended (in stock AND rated 4.5+) ===");
        products.stream()
                .filter(inStock)
                .filter(highlyRated)
                .map(Product::getName)
                .forEach(name -> System.out.println("  " + name));

        // 2. Restock alert: fewer than 10 left, lowest stock first, ties by name
        System.out.println();
        System.out.println("=== 2. Restock alert (stock < 10) ===");
        products.stream()
                .filter(p -> p.getStock() < 10)
                .sorted(Comparator.comparingInt(Product::getStock)
                        .thenComparing(Product::getName))
                .forEach(p -> System.out.println("  " + p.getName() + ": " + p.getStock() + " left"));

        // 3. One report line per category
        System.out.println();
        System.out.println("=== 3. Category report ===");
        List.of("Electronics", "Books", "Fashion", "Toys").forEach(category -> {
            long count = products.stream()
                    .filter(p -> p.getCategory().equals(category))
                    .count();
            double value = products.stream()
                    .filter(p -> p.getCategory().equals(category))
                    .mapToDouble(p -> p.getPrice() * p.getStock())
                    .sum();
            String cheapest = products.stream()
                    .filter(p -> p.getCategory().equals(category))
                    .min(Comparator.comparingDouble(Product::getPrice))
                    .map(Product::getName)          // Optional<Product> -> Optional<String>
                    .orElse("-");
            System.out.println("  " + category + ": " + count + " products, stock value "
                    + value + ", cheapest: " + cheapest);
        });

        // 4. Sale price lists, using the DiscountRule interface from this folder
        DiscountRule eidSale = price -> price * 0.75;                // 25% off
        DiscountRule flat500 = price -> Math.max(0, price - 500);    // 500 off, never below 0

        List<Product> fashion = products.stream()
                .filter(p -> p.getCategory().equals("Fashion"))
                .collect(Collectors.toList());
        List<Product> underThousand = products.stream()
                .filter(p -> p.getPrice() < 1000)
                .collect(Collectors.toList());

        System.out.println();
        printPriceList("4a. Eid sale: 25% off fashion", fashion, eidSale);
        System.out.println();
        printPriceList("4b. 500 Tk off everything under 1000 Tk", underThousand, flat500);

        // 5. Clearance list: work on a COPY, so the catalogue stays complete
        List<Product> clearance = new ArrayList<>(products);
        clearance.removeIf(p -> p.getStock() == 0);      // nothing to sell
        clearance.removeIf(p -> p.getRating() < 4.0);    // poorly rated
        System.out.println();
        System.out.println("=== 5. After removeIf ===");
        System.out.println("Clearance list: " + clearance.size() + " products");
        System.out.println("Catalogue     : " + products.size() + " products (unchanged)");
    }

    // A method that receives BEHAVIOUR: the discount rule is a parameter
    static void printPriceList(String title, List<Product> list, DiscountRule rule) {
        System.out.println("=== " + title + " ===");
        list.stream()
                .map(p -> "  " + p.getName() + ": " + p.getPrice() + " -> " + rule.apply(p.getPrice()))
                .forEach(System.out::println);
    }
}
```

**Output**

```
=== 1. Recommended (in stock AND rated 4.5+) ===
  Wireless Mouse
  Mechanical Keyboard
  Headphones
  Java Programming Book

=== 2. Restock alert (stock < 10) ===
  Backpack: 0 left
  Data Structures Book: 0 left
  Headphones: 5 left
  Smart Watch: 8 left

=== 3. Category report ===
  Electronics: 4 products, stock value 218400.0, cheapest: Wireless Mouse
  Books: 2 products, stock value 23750.0, cheapest: Data Structures Book
  Fashion: 2 products, stock value 26400.0, cheapest: Backpack
  Toys: 0 products, stock value 0.0, cheapest: -

=== 4a. Eid sale: 25% off fashion ===
  Cotton Panjabi: 2200.0 -> 1650.0
  Backpack: 1600.0 -> 1200.0

=== 4b. 500 Tk off everything under 1000 Tk ===
  Wireless Mouse: 850.0 -> 350.0
  Java Programming Book: 950.0 -> 450.0
  Data Structures Book: 780.0 -> 280.0

=== 5. After removeIf ===
Clearance list: 5 products
Catalogue     : 8 products (unchanged)
```

**Key ideas.**

- **A lambda is a value.** `inStock` and `highlyRated` are ordinary variables of type `Predicate<Product>`. You can pass them to `filter`, reuse them in several pipelines (part 1 here, and you could use `inStock` again anywhere), and give them names that explain the rule.
- **A lambda can use other local variables** if they never change: the `forEach` in part 3 receives `category`, and the inner lambdas use it in their `filter`s. `products` is also used inside lambdas, which is fine because the variable itself is never reassigned. (Adding to the list doesn't count: the *variable* still points to the same list.)
- **`Optional.map`** turns the `Optional<Product>` from `min` into an `Optional<String>` without unwrapping it first. If the Optional is empty (Toys), `map` does nothing and `orElse("-")` supplies the default.
- **One method, many discounts.** `printPriceList` uses whatever `DiscountRule` it receives. Adding a "Black Friday 40%" rule later means writing one new lambda, not changing the method.
- **`removeIf` changes the list it's called on, a stream doesn't.** That's why part 5 works on `new ArrayList<>(products)`: the catalogue still has all 8 products afterwards.

> **বাংলায়:** Lambda একটা মান: `inStock` আর `highlyRated` হলো `Predicate<Product>` টাইপের সাধারণ ভেরিয়েবল, যেগুলো `filter`-এ পাঠানো যায়, বারবার ব্যবহার করা যায়, আর নাম দেখেই নিয়মটা বোঝা যায়। Lambda অন্য local ভেরিয়েবলও ব্যবহার করতে পারে, যদি সেগুলো কখনো না বদলায়: ৩ নম্বর অংশে `forEach`-এর `category` ভেতরের lambda-গুলো ব্যবহার করছে। List-এ add করলেও ভেরিয়েবল `products` একই list-কে নির্দেশ করে, তাই সেটাও effectively final। `Optional.map` খালি বাক্স না খুলেই `Optional<Product>`-কে `Optional<String>`-এ রূপান্তর করে; খালি হলে (Toys) কিছুই করে না, আর `orElse("-")` ডিফল্ট মান দেয়। `printPriceList` যে `DiscountRule` পায় সেটাই প্রয়োগ করে, তাই নতুন ছাড় যোগ করতে শুধু একটা নতুন lambda লাগে। আর `removeIf` যে list-এ ডাকা হয় সেটাকেই বদলায় (stream বদলায় না), তাই ৫ নম্বর অংশে কপির ওপর কাজ করা হয়েছে, আর আসল ক্যাটালগে এখনো ৮টি পণ্যই আছে।

---

## Exercise 5: Bank Transaction Analyzer ⭐⭐⭐

**`Exercise5.java`**

```java
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Exercise 5: Bank transaction analyzer
// Uses Account.java from this folder.
public class Exercise5 {

    public static void main(String[] args) {

        List<Account> accounts = List.of(
                new Account("AC-101", "Rahim", 50000),
                new Account("AC-102", "Karim", 8000),
                new Account("AC-103", "Sumi", 12000),
                new Account("AC-104", "Jabbar", 0));

        List<Transaction> all = List.of(
                new Transaction("AC-101", "DEPOSIT", 35000, "Salary"),
                new Transaction("AC-102", "WITHDRAW", 5000, "ATM"),
                new Transaction("AC-101", "WITHDRAW", 22000, "Laptop"),
                new Transaction("AC-103", "DEPOSIT", 15000, "Freelance"),
                new Transaction("AC-102", "DEPOSIT", 2500, "Mobile wallet"),
                new Transaction("AC-103", "WITHDRAW", 25000, "Tuition fee"),
                new Transaction("AC-101", "WITHDRAW", 1200, "Groceries"),
                new Transaction("AC-102", "WITHDRAW", 6000, "Shopping"),
                new Transaction("AC-103", "DEPOSIT", 4000, "Refund"),
                new Transaction("AC-101", "WITHDRAW", 50000, "Car down payment"));

        // 1. Account summary
        System.out.println("=== 1. Account summary ===");
        accounts.forEach(a -> {
            int count = where(all, t -> t.getAccountId().equals(a.getId())).size();
            System.out.println("  " + a.getId() + " " + a.getOwner() + ": " + a.getBalance()
                    + " -> " + finalBalance(a, all) + " (" + count + " transactions)");
        });

        // 2. Suspicious withdrawals: 20000 or more, largest first
        System.out.println();
        System.out.println("=== 2. Suspicious withdrawals (20000+) ===");
        where(all, t -> t.getType().equals("WITHDRAW") && t.getAmount() >= 20000).stream()
                .sorted(Comparator.comparingDouble(Transaction::getAmount).reversed())
                .forEach(t -> System.out.println("  " + t.getAccountId() + " " + t));

        // 3. Biggest deposits (Optional)
        System.out.println();
        System.out.println("=== 3. Biggest deposits ===");
        Optional<Transaction> biggest = where(all, t -> t.getType().equals("DEPOSIT")).stream()
                .max(Comparator.comparingDouble(Transaction::getAmount));
        biggest.ifPresent(t -> System.out.println("Overall      : " + t.getAccountId() + " " + t));

        String jabbars = where(all, t -> t.getAccountId().equals("AC-104") && t.getType().equals("DEPOSIT"))
                .stream()
                .max(Comparator.comparingDouble(Transaction::getAmount))
                .map(Transaction::toString)
                .orElse("none");
        System.out.println("Jabbar AC-104: " + jabbars);

        // 4. Overdrawn accounts
        System.out.println();
        System.out.println("=== 4. Overdrawn check ===");
        boolean anyOverdrawn = accounts.stream().anyMatch(a -> finalBalance(a, all) < 0);
        String overdrawn = accounts.stream()
                .filter(a -> finalBalance(a, all) < 0)
                .map(Account::getOwner)
                .collect(Collectors.joining(", "));
        System.out.println("Any overdrawn? " + anyOverdrawn);
        System.out.println("Overdrawn     : " + overdrawn);

        // 5. Ranking by final balance, highest first
        //    (Account a) gives the lambda's parameter a type; without it, reversed() can't infer it
        List<Account> ranked = accounts.stream()
                .sorted(Comparator.comparingDouble((Account a) -> finalBalance(a, all)).reversed())
                .collect(Collectors.toList());
        System.out.println();
        System.out.println("=== 5. Ranking ===");
        // A plain loop, because a lambda can't change a counter variable
        for (int i = 0; i < ranked.size(); i++) {
            Account a = ranked.get(i);
            System.out.println("  " + (i + 1) + ". " + a.getOwner() + ": " + finalBalance(a, all));
        }

        // 6. Mini statement for AC-102
        String statement = where(all, t -> t.getAccountId().equals("AC-102")).stream()
                .map(t -> "  " + t.getType() + " " + t.getAmount() + " " + t.getNote())
                .collect(Collectors.joining("\n"));
        System.out.println();
        System.out.println("=== 6. Mini statement: AC-102 ===");
        System.out.println(statement);
    }

    // Keeps only the transactions that pass the rule (a reusable filter)
    static List<Transaction> where(List<Transaction> list, Predicate<Transaction> rule) {
        return list.stream()
                .filter(rule)
                .collect(Collectors.toList());
    }

    // Adds up the amounts of a list of transactions
    static double sum(List<Transaction> list) {
        return list.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    // Starting balance + deposits - withdrawals, for one account
    static double finalBalance(Account account, List<Transaction> all) {
        double deposits = sum(where(all, t -> t.getAccountId().equals(account.getId())
                && t.getType().equals("DEPOSIT")));
        double withdrawals = sum(where(all, t -> t.getAccountId().equals(account.getId())
                && t.getType().equals("WITHDRAW")));
        return account.getBalance() + deposits - withdrawals;
    }
}

// One money movement in an account
class Transaction {

    private String accountId;
    private String type;      // "DEPOSIT" or "WITHDRAW"
    private double amount;
    private String note;

    public Transaction(String accountId, String type, double amount, String note) {
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.note = note;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getNote() {
        return note;
    }

    @Override
    public String toString() {
        return type + " " + amount + " (" + note + ")";
    }
}
```

**Output**

```
=== 1. Account summary ===
  AC-101 Rahim: 50000.0 -> 11800.0 (4 transactions)
  AC-102 Karim: 8000.0 -> -500.0 (3 transactions)
  AC-103 Sumi: 12000.0 -> 6000.0 (3 transactions)
  AC-104 Jabbar: 0.0 -> 0.0 (0 transactions)

=== 2. Suspicious withdrawals (20000+) ===
  AC-101 WITHDRAW 50000.0 (Car down payment)
  AC-103 WITHDRAW 25000.0 (Tuition fee)
  AC-101 WITHDRAW 22000.0 (Laptop)

=== 3. Biggest deposits ===
Overall      : AC-101 DEPOSIT 35000.0 (Salary)
Jabbar AC-104: none

=== 4. Overdrawn check ===
Any overdrawn? true
Overdrawn     : Karim

=== 5. Ranking ===
  1. Rahim: 11800.0
  2. Sumi: 6000.0
  3. Jabbar: 0.0
  4. Karim: -500.0

=== 6. Mini statement: AC-102 ===
  WITHDRAW 5000.0 ATM
  DEPOSIT 2500.0 Mobile wallet
  WITHDRAW 6000.0 Shopping
```

**Key ideas.**

- **`where(list, rule)` is your own higher-order method:** a method that takes behaviour (a `Predicate<Transaction>`) as a parameter. Every question in the program ("AC-101's deposits", "big withdrawals", "AC-102's transactions") becomes one call with a different lambda. This is exactly how `filter` itself is built.
- **Small methods that build on each other.** `finalBalance` is written using `where` and `sum`, and the summary, the overdrawn check and the ranking all reuse `finalBalance`. Each method does one job and can be tested alone.
- **Lambdas inside lambdas.** In the account summary, the outer lambda receives `a`, and the inner lambda `t -> t.getAccountId().equals(a.getId())` uses it. That's allowed because `a` never changes inside the outer lambda.
- **Why `(Account a)` in the ranking?** Java infers a lambda's parameter type from where the lambda is used. `Comparator.comparingDouble(a -> ...)` on its own is fine, but calling `.reversed()` on it means Java must type the lambda *before* it knows the comparator is for `Account`s, so it guesses `Object`. Writing `(Account a)` removes the guess. (`Comparator.comparingDouble(Transaction::getAmount).reversed()` in part 2 has no such problem: a method reference already names its class.)
- **Streams and loops work together.** The ranking is sorted with a stream, then printed with a `for` loop, because the numbering needs a counter that changes, which lambdas can't do. Pick the tool that fits each step.
- **`Optional` all the way through.** Jabbar's biggest deposit is `max` on an empty list → an empty `Optional`. `map(Transaction::toString)` skips it, and `orElse("none")` gives the text. No `null` and no `if` needed.
- **About efficiency:** `finalBalance` loops over all transactions each time it's called, and the ranking calls it often. For 10 transactions that's nothing. With millions you'd calculate each balance once and store it (for example in a `Map` from the Collections topic).

> **বাংলায়:** `where(list, rule)` হলো তোমার নিজের higher-order মেথড: যে মেথড প্যারামিটার হিসেবে আচরণ (একটা `Predicate<Transaction>`) নেয়। প্রোগ্রামের প্রতিটি প্রশ্ন ("AC-101-এর জমা", "বড় উত্তোলন") আলাদা lambda দিয়ে মাত্র একটা কল; `filter` নিজেও ঠিক এভাবেই তৈরি। ছোট ছোট মেথড একটার ওপর আরেকটা দাঁড়িয়ে: `finalBalance` বানানো `where` আর `sum` দিয়ে, আর সারাংশ, ঋণাত্মক যাচাই ও র‍্যাঙ্কিং সবাই `finalBalance` ব্যবহার করে। সারাংশে বাইরের lambda `a` পায়, আর ভেতরের lambda সেটা ব্যবহার করে; `a` বদলায় না বলে এটা চলে।
>
> র‍্যাঙ্কিংয়ে `(Account a)` কেন? Lambda কোথায় ব্যবহার হচ্ছে দেখে জাভা তার প্যারামিটারের টাইপ বোঝে; কিন্তু `.reversed()` ডাকলে comparator-টা যে `Account`-এর জন্য সেটা জানার *আগেই* lambda-র টাইপ ঠিক করতে হয়, তাই জাভা ধরে নেয় `Object`। `(Account a)` লিখে দিলে আর অনুমান করতে হয় না (method reference-এ ক্লাসের নাম থাকে বলে সেখানে এই সমস্যা হয় না)। নম্বর দেওয়ার জন্য বদলানো যায় এমন কাউন্টার লাগে, যেটা lambda পারে না, তাই সাজানো হয়েছে stream দিয়ে আর প্রিন্ট করা হয়েছে `for` লুপ দিয়ে: প্রতিটি ধাপের জন্য মানানসই টুল বেছে নাও। Jabbar-এর কোনো জমা নেই, তাই `max` খালি `Optional` দেয়, `map` সেটা এড়িয়ে যায়, আর `orElse("none")` লেখা দেয়; কোনো `null` বা `if` লাগে না। আর দক্ষতার কথা: `finalBalance` প্রতিবার সব লেনদেনের ওপর দিয়ে যায়; ১০টা লেনদেনে এটা কিছুই না, কিন্তু লাখ লাখ হলে প্রতিটি ব্যালেন্স একবার হিসাব করে রেখে দেওয়া (যেমন Collections টপিকের `Map`-এ) ভালো।

---

## What to do next

1. Compare your solutions with these. Different code with the same output is still correct.
2. Tell me **"I finished the Lambdas and Streams exercises"** and share your `Exercise1.java` … `Exercise5.java`, and I'll review them.
3. When you're comfortable, the next topic is **06-Design-Patterns / 01-Singleton**. You'll see lambdas again in **Strategy** and **Observer**.

> **বাংলায়:** নিজের সমাধান এগুলোর সাথে মিলিয়ে দেখো; কোড আলাদা হলেও আউটপুট একই হলে সেটাও সঠিক। শেষ হলে আমাকে জানাও আর তোমার `Exercise1.java` … `Exercise5.java` দেখাও, আমি রিভিউ করব। স্বচ্ছন্দ হয়ে গেলে পরের টপিক **06-Design-Patterns / 01-Singleton**; **Strategy** আর **Observer** প্যাটার্নে lambda আবার দেখবে।
