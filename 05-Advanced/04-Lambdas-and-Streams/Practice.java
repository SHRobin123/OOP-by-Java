// =============================================================
// Topic 04 (Advanced): Lambdas and Streams (more practice examples)
//
// Files used: Practice.java, DiscountRule.java, Student.java,
//             Post.java, Account.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Practice {

    public static void main(String[] args) {
        functionalInterfaces();
        topStudents();
        postStatistics();
        methodReferences();
        banking();
    }

    // ---------- Example 1: Functional interfaces (our own + built-in) ----------
    static void functionalInterfaces() {
        System.out.println("=== Example 1: Functional Interfaces ===");

        // Our own interface, DiscountRule, implemented by three lambdas
        DiscountRule eidSale = price -> price * 0.80;      // 20% off
        DiscountRule flat100 = price -> price - 100;       // 100 Tk off
        DiscountRule noDiscount = price -> price;          // full price

        // The SAME method behaves differently depending on the lambda we pass in
        printPrice("Eid sale (20% off)", 2500, eidSale);
        printPrice("Flat 100 Tk off", 2500, flat100);
        printPrice("No discount", 2500, noDiscount);

        // Four built-in functional interfaces from java.util.function
        Predicate<Integer> canVote = age -> age >= 18;                // T -> boolean
        Function<String, Integer> wordCount = text -> text.split(" ").length;   // T -> R
        Consumer<String> notify = message -> System.out.println("  [Notification] " + message);  // T -> nothing
        Supplier<String> greeting = () -> "Assalamu Alaikum!";        // nothing -> T

        System.out.println("canVote.test(17)       : " + canVote.test(17));
        System.out.println("wordCount.apply(...)   : " + wordCount.apply("Java streams are fun"));
        notify.accept("Your order has been shipped");
        System.out.println("greeting.get()         : " + greeting.get());
        System.out.println();
    }

    // A method that receives BEHAVIOUR (a DiscountRule) as a parameter
    static void printPrice(String label, double price, DiscountRule rule) {
        System.out.println(label + ": " + price + " -> " + rule.apply(price));
    }

    // ---------- Example 2: Top students (sorting with Comparator, matching, joining) ----------
    static void topStudents() {
        System.out.println("=== Example 2: Top Students ===");

        // List.of(...) builds a fixed (unchangeable) list in one line
        List<Student> students = List.of(
                new Student("Sabbir Hossain Robin", "CSE", 3.92),
                new Student("Tanvir Hasan", "EEE", 3.45),
                new Student("Farhana Akter", "CSE", 3.78),
                new Student("Rakib Hossain", "BBA", 3.92),
                new Student("Sadia Islam", "CSE", 3.15),
                new Student("Mehedi Hasan", "EEE", 3.88));

        // Highest CGPA first; if two CGPAs are equal, order by name (A to Z)
        System.out.println("Top 3:");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getCgpa).reversed()
                        .thenComparing(Student::getName))
                .limit(3)
                .forEach(s -> System.out.println("  " + s));

        List<String> cseNames = students.stream()
                .filter(s -> s.getDepartment().equals("CSE"))
                .map(Student::getName)
                .sorted()                               // Strings sort alphabetically
                .collect(Collectors.toList());
        double cseAverage = students.stream()
                .filter(s -> s.getDepartment().equals("CSE"))
                .mapToDouble(Student::getCgpa)
                .average()
                .orElse(0.0);
        long deansList = students.stream()
                .filter(s -> s.getCgpa() >= 3.75)
                .count();

        System.out.println("CSE students (A-Z) : " + cseNames);
        System.out.println("CSE average CGPA   : " + String.format("%.2f", cseAverage));
        System.out.println("Dean's list (3.75+): " + deansList);
        System.out.println("Anyone with 4.00?  : " + students.stream().anyMatch(s -> s.getCgpa() == 4.0));
        System.out.println("Everyone above 3.0?: " + students.stream().allMatch(s -> s.getCgpa() > 3.0));
        System.out.println("EEE students       : " + students.stream()
                .filter(s -> s.getDepartment().equals("EEE"))
                .map(Student::getName)
                .collect(Collectors.joining(", ")));    // glue Strings together with ", "
        System.out.println();
    }

    // ---------- Example 3: Social media post statistics ----------
    static void postStatistics() {
        System.out.println("=== Example 3: Post Statistics ===");

        List<Post> posts = List.of(
                new Post("robin.codes", "Finished my first Java project!", 240, 18),
                new Post("rahim_dev", "Streams make loops so short", 95, 30),
                new Post("robin.codes", "Exam tomorrow, wish me luck", 60, 2),
                new Post("tanvir99", "Lambdas explained in 1 minute", 180, 50),
                new Post("rahim_dev", "Coffee + code", 35, 1));

        int totalLikes = posts.stream().mapToInt(Post::getLikes).sum();
        double averageLikes = posts.stream().mapToInt(Post::getLikes).average().orElse(0);

        // max(...) returns an Optional, because an empty list has no maximum
        Optional<Post> mostLiked = posts.stream().max(Comparator.comparingInt(Post::getLikes));

        List<String> viral = posts.stream()
                .filter(p -> p.getLikes() > 100)
                .map(Post::getText)
                .collect(Collectors.toList());

        List<String> authors = posts.stream()
                .map(Post::getAuthor)
                .distinct()                           // remove duplicates
                .sorted()
                .collect(Collectors.toList());

        // Engagement score = likes + 2 x shares (shares spread a post further)
        Optional<Post> bestEngagement = posts.stream()
                .max(Comparator.comparingInt(p -> p.getLikes() + 2 * p.getShares()));

        System.out.println("Total likes      : " + totalLikes);
        System.out.println("Average likes    : " + averageLikes);
        mostLiked.ifPresent(p -> System.out.println("Most liked       : " + p));
        System.out.println("Viral (100+)     : " + viral);
        System.out.println("Authors          : " + authors);
        bestEngagement.ifPresent(p -> System.out.println("Best engagement  : " + p.getText()));
        System.out.println();
    }

    // ---------- Example 4: The four kinds of method reference ----------
    static void methodReferences() {
        System.out.println("=== Example 4: Method References ===");

        // 1. Static method:                    Integer::parseInt   same as  s -> Integer.parseInt(s)
        List<String> priceTexts = List.of("850", "1500", "250");
        int total = priceTexts.stream()
                .map(Integer::parseInt)
                .mapToInt(n -> n)                     // Integer -> int, so we can sum
                .sum();
        System.out.println("Sum of prices: " + total);

        // 2. Instance method of ANY object:    String::toUpperCase  same as  s -> s.toUpperCase()
        // 3. Instance method of ONE object:    System.out::println  same as  s -> System.out.println(s)
        List<String> hashtags = List.of("java", "oop", "streams");
        hashtags.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        // 4. Constructor:                      ArrayList::new       same as  () -> new ArrayList<>()
        Supplier<ArrayList<String>> newList = ArrayList::new;
        ArrayList<String> wishlist = newList.get();
        wishlist.add("Smart Watch");
        wishlist.add("Headphones");
        System.out.println("Wishlist: " + wishlist);
        System.out.println();
    }

    // ---------- Example 5: Banking: forEach, removeIf, sort and Optional ----------
    static void banking() {
        System.out.println("=== Example 5: Banking ===");

        // A normal ArrayList (List.of would not allow removeIf or sort)
        List<Account> accounts = new ArrayList<>();
        accounts.add(new Account("AC-103", "Sumi", 12000.0));
        accounts.add(new Account("AC-101", "Rahim", 50000.0));
        accounts.add(new Account("AC-104", "Jabbar", 0.0));
        accounts.add(new Account("AC-102", "Karim", 8000.0));

        // removeIf: safe removal without an Iterator (closing empty accounts)
        accounts.removeIf(a -> a.getBalance() == 0);

        // forEach: add 5% interest to every account
        accounts.forEach(a -> a.addInterest(0.05));

        // sort: by owner's name, A to Z
        accounts.sort(Comparator.comparing(Account::getOwner));
        accounts.forEach(a -> System.out.println("  " + a));

        double totalMoney = accounts.stream().mapToDouble(Account::getBalance).sum();
        System.out.println("Money in the bank: " + totalMoney);

        // Search by ID: the answer is an Optional, because the ID might not exist
        System.out.println("Owner of AC-102  : " + ownerOf(accounts, "AC-102"));
        System.out.println("Owner of AC-999  : " + ownerOf(accounts, "AC-999"));
    }

    static String ownerOf(List<Account> accounts, String id) {
        Optional<Account> found = accounts.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
        if (found.isPresent()) {
            return found.get().getOwner();
        }
        return "No such account";
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Functional Interfaces ===
 *     Eid sale (20% off): 2500.0 -> 2000.0
 *     Flat 100 Tk off: 2500.0 -> 2400.0
 *     No discount: 2500.0 -> 2500.0
 *     canVote.test(17)       : false
 *     wordCount.apply(...)   : 4
 *       [Notification] Your order has been shipped
 *     greeting.get()         : Assalamu Alaikum!
 *
 *     === Example 2: Top Students ===
 *     Top 3:
 *       Rakib Hossain (BBA, 3.92)
 *       Sabbir Hossain Robin (CSE, 3.92)
 *       Mehedi Hasan (EEE, 3.88)
 *     CSE students (A-Z) : [Farhana Akter, Sabbir Hossain Robin, Sadia Islam]
 *     CSE average CGPA   : 3.62
 *     Dean's list (3.75+): 4
 *     Anyone with 4.00?  : false
 *     Everyone above 3.0?: true
 *     EEE students       : Tanvir Hasan, Mehedi Hasan
 *
 *     === Example 3: Post Statistics ===
 *     Total likes      : 610
 *     Average likes    : 122.0
 *     Most liked       : robin.codes: "Finished my first Java project!" (240 likes, 18 shares)
 *     Viral (100+)     : [Finished my first Java project!, Lambdas explained in 1 minute]
 *     Authors          : [rahim_dev, robin.codes, tanvir99]
 *     Best engagement  : Lambdas explained in 1 minute
 *
 *     === Example 4: Method References ===
 *     Sum of prices: 2600
 *     JAVA
 *     OOP
 *     STREAMS
 *     Wishlist: [Smart Watch, Headphones]
 *
 *     === Example 5: Banking ===
 *       AC-102 Karim: 8400.0
 *       AC-101 Rahim: 52500.0
 *       AC-103 Sumi: 12600.0
 *     Money in the bank: 73500.0
 *     Owner of AC-102  : Karim
 *     Owner of AC-999  : No such account
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: printPrice() receives 2500 (an int) into a double
 *     parameter, so it prints 2500.0. The SAME method gives three
 *     different answers because a different lambda is passed in each
 *     time: 2500.0 * 0.80 = 2000.0, 2500.0 - 100 = 2400.0. The
 *     "[Notification]" line is printed by the Consumer lambda itself,
 *     when notify.accept(...) runs.
 *     বাংলায়: একই মেথড, কিন্তু প্রতিবার আলাদা lambda দেওয়ায় আলাদা ফল।
 *     int 2500 double প্যারামিটারে গিয়ে 2500.0 হয়ে যায়।
 *
 *  2. Example 2: Rakib and Robin both have 3.92. thenComparing(
 *     Student::getName) breaks the tie A to Z: "Rakib Hossain" starts
 *     with R and "Sabbir Hossain Robin" with S, so Rakib comes first.
 *     CSE average = (3.92 + 3.78 + 3.15) / 3 = 3.6166..., shown as 3.62.
 *     The EEE names are NOT sorted (there is no sorted() in that
 *     stream), so they keep the list order: Tanvir Hasan, Mehedi Hasan.
 *     joining(", ") makes ONE String, so there are no [ ] brackets.
 *     বাংলায়: CGPA সমান হলে thenComparing নাম দিয়ে ক্রম ঠিক করে।
 *     EEE-র নামগুলো sort করা হয়নি, তাই লিস্টের ক্রমেই আসে। joining()
 *     একটা String বানায়, তাই ব্র্যাকেট নেই।
 *
 *  3. Example 3: average() returns a double, so 610 / 5 prints 122.0.
 *     "Most liked" and "Best engagement" are different posts.
 *     Engagement = likes + 2 x shares: 240 + 36 = 276 for the first post,
 *     but 180 + 100 = 280 for "Lambdas explained in 1 minute", so that
 *     one wins. distinct() removes the repeated authors.
 *     বাংলায়: শুধু লাইক ধরলে প্রথম পোস্ট সেরা, কিন্তু শেয়ারকে দ্বিগুণ
 *     ধরলে "Lambdas explained..." পোস্টের স্কোর বেশি (280 > 276)।
 *
 *  4. Example 4: mapToInt(...).sum() gives an int, so "Sum of prices:
 *     2600" has no .0. forEach(System.out::println) prints JAVA, OOP and
 *     STREAMS on separate lines, because println runs once per element.
 *     বাংলায়: int-এর যোগফল int, তাই .0 নেই। forEach প্রতিটি element-এর
 *     জন্য একবার println চালায়, তাই তিনটা আলাদা লাইন।
 *
 *  5. Example 5: removeIf deletes Jabbar (balance 0.0) BEFORE the
 *     interest is added, then 5% interest: 8000 -> 8400.0,
 *     50000 -> 52500.0, 12000 -> 12600.0. Sorted by owner: Karim, Rahim,
 *     Sumi. A List.of(...) list cannot be changed; removeIf on it gives:
 *         Exception in thread "main" java.lang.UnsupportedOperationException
 *     That is why banking() uses a normal ArrayList.
 *     বাংলায়: removeIf আগে Jabbar-কে বাদ দেয়, তারপর সবার ৫% সুদ যোগ
 *     হয়। List.of() দিয়ে বানানো লিস্ট বদলানো যায় না, তাই ArrayList।
 *
 *  6. A lambda may READ a local variable but not CHANGE it. For example
 *     int count = 0;  list.forEach(s -> count++);  gives:
 *         error: local variables referenced from a lambda expression must be final or effectively final
 *     Use a stream's count() instead.
 *     বাংলায়: lambda বাইরের লোকাল ভেরিয়েবল পড়তে পারে, কিন্তু বদলাতে
 *     পারে না। গুনতে হলে stream-এর count() ব্যবহার করো।
 */
