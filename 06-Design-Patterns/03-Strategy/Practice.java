// =============================================================
// Topic 06-03: Strategy Pattern (more practice examples)
//
// Classes used (each in its own file in this folder):
//   Example 1: GradingStrategy, LetterGrading, PassFailGrading, ResultSheet
//   Example 2: FeedPost, NewsFeed (strategy = java.util.Comparator)
//   Example 3: InterestStrategy, SimpleInterest, CompoundInterest, FixedDeposit
//   Example 4: ExportFormat (strategies as lambdas, picked from a Map)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Student management (grading rules) ----------
        // The SAME marks, graded by two different rules.
        System.out.println("=== Example 1: Grading Strategies ===");
        ResultSheet sheet = new ResultSheet("CSE-1101", new LetterGrading());
        sheet.addMarks("Robin", 86);
        sheet.addMarks("Tanvir", 72.5);
        sheet.addMarks("Mitu", 58);
        sheet.addMarks("Sabbir", 35);

        sheet.print("letter grades");

        sheet.setGradingStrategy(new PassFailGrading(40));   // swap the rule
        sheet.print("pass/fail, pass mark 40");
        System.out.println();

        // ---------- Example 2: Social media feed (sorting rules) ----------
        // A Comparator IS a strategy: "how do I order two posts?"
        System.out.println("=== Example 2: Feed Sorting Strategies ===");
        NewsFeed feed = new NewsFeed();
        feed.addPost(new FeedPost("Mitu", "Sunset at Cox's Bazar", 340, 180));
        feed.addPost(new FeedPost("Rafi", "Finished my Java lab!", 12, 5));
        feed.addPost(new FeedPost("Robin", "Exam tips for CSE-1101", 510, 600));
        feed.addPost(new FeedPost("Tanvir", "New coding vlog is live", 95, 30));

        feed.show("Latest first (default):");

        feed.setSortStrategy(Comparator.comparingInt(FeedPost::getLikes).reversed());
        feed.show("Most liked first:");

        // "Trending": likes per minute, highest first, written as a lambda
        feed.setSortStrategy((a, b) -> Double.compare(
                (double) b.getLikes() / b.getMinutesAgo(),
                (double) a.getLikes() / a.getMinutesAgo()));
        feed.show("Trending (likes per minute):");
        System.out.println();

        // ---------- Example 3: Banking (interest rules) ----------
        // 100000 Tk for 3 years at 8% per year, with different rules.
        System.out.println("=== Example 3: Interest Strategies ===");
        FixedDeposit deposit = new FixedDeposit(100000, 0.08, 3);

        deposit.printMaturity("Simple interest");

        deposit.setInterestStrategy(new CompoundInterest());
        deposit.printMaturity("Compound interest");

        // A promotional rule as a lambda: simple interest + 2000 Tk bonus
        deposit.setInterestStrategy((principal, rate, years) -> principal * rate * years + 2000);
        deposit.printMaturity("Promo (+2000 Tk)");
        System.out.println();

        // ---------- Example 4: Export feature (no if/else at all) ----------
        // The strategies live in a Map. The user's choice is just a key,
        // so picking a strategy is a lookup, not an if/else chain.
        System.out.println("=== Example 4: Export Format Strategies ===");
        Map<String, ExportFormat> formats = new LinkedHashMap<>();
        formats.put("CSV", (id, name, cgpa) -> id + "," + name + "," + cgpa);
        formats.put("JSON", (id, name, cgpa) ->
                "{\"id\": \"" + id + "\", \"name\": \"" + name + "\", \"cgpa\": " + cgpa + "}");
        formats.put("TEXT", (id, name, cgpa) -> name + " (" + id + ") has a CGPA of " + cgpa);

        String[] userChoices = {"JSON", "CSV", "TEXT", "XML"};
        for (String choice : userChoices) {
            // getOrDefault: if the format is unknown, fall back to TEXT
            ExportFormat format = formats.getOrDefault(choice, formats.get("TEXT"));
            System.out.println(choice + " -> " + format.format("261010159", "Sabbir Hossain Robin", 3.85));
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Grading Strategies ===
 *     CSE-1101 (letter grades)
 *       Robin - 86.0 -> A+
 *       Tanvir - 72.5 -> A-
 *       Mitu - 58.0 -> B-
 *       Sabbir - 35.0 -> F
 *     CSE-1101 (pass/fail, pass mark 40)
 *       Robin - 86.0 -> PASS
 *       Tanvir - 72.5 -> PASS
 *       Mitu - 58.0 -> PASS
 *       Sabbir - 35.0 -> FAIL
 *
 *     === Example 2: Feed Sorting Strategies ===
 *     Latest first (default):
 *       Rafi: Finished my Java lab! (12 likes, 5 min ago)
 *       Tanvir: New coding vlog is live (95 likes, 30 min ago)
 *       Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
 *       Robin: Exam tips for CSE-1101 (510 likes, 600 min ago)
 *     Most liked first:
 *       Robin: Exam tips for CSE-1101 (510 likes, 600 min ago)
 *       Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
 *       Tanvir: New coding vlog is live (95 likes, 30 min ago)
 *       Rafi: Finished my Java lab! (12 likes, 5 min ago)
 *     Trending (likes per minute):
 *       Tanvir: New coding vlog is live (95 likes, 30 min ago)
 *       Rafi: Finished my Java lab! (12 likes, 5 min ago)
 *       Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
 *       Robin: Exam tips for CSE-1101 (510 likes, 600 min ago)
 *
 *     === Example 3: Interest Strategies ===
 *     Simple interest   | interest  24000.00 | you get 124000.00 Tk
 *     Compound interest | interest  25971.20 | you get 125971.20 Tk
 *     Promo (+2000 Tk)  | interest  26000.00 | you get 126000.00 Tk
 *
 *     === Example 4: Export Format Strategies ===
 *     JSON -> {"id": "261010159", "name": "Sabbir Hossain Robin", "cgpa": 3.85}
 *     CSV -> 261010159,Sabbir Hossain Robin,3.85
 *     TEXT -> Sabbir Hossain Robin (261010159) has a CGPA of 3.85
 *     XML -> Sabbir Hossain Robin (261010159) has a CGPA of 3.85
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: the SAME four marks are graded by two rules. 86 prints
 *     as "86.0" because ResultSheet stores marks as Double, so the int
 *     86 becomes 86.0. LetterGrading tests from the top (>= 80 first)
 *     and stops at the first true test: 72.5 gives A- (>= 70) and 58
 *     gives B- (>= 55).
 *     বাংলায়: Example 1-এ একই চারটা নম্বর দুই নিয়মে গ্রেড করা হয়েছে।
 *     নম্বর Double হিসেবে রাখা হয়, তাই 86 ছাপা হয় "86.0"।
 *     LetterGrading ওপর থেকে (>= 80 আগে) পরীক্ষা করে, আর প্রথম সত্য
 *     শর্তেই থামে: 72.5 পায় A- (>= 70), 58 পায় B- (>= 55)।
 *
 *  2. Students always print in the order they were added (Robin,
 *     Tanvir, Mitu, Sabbir) because ResultSheet uses a LinkedHashMap.
 *     A plain HashMap does not promise any order.
 *     বাংলায়: স্টুডেন্টরা যে ক্রমে যোগ হয়েছে সেই ক্রমেই ছাপা হয়, কারণ
 *     ResultSheet-এ LinkedHashMap আছে। সাধারণ HashMap কোনো ক্রমের
 *     নিশ্চয়তা দেয় না।
 *
 *  3. Example 2: the same 4 posts appear in 3 orders. Trending means
 *     likes per minute: Tanvir 95/30 = 3.17, Rafi 12/5 = 2.4,
 *     Mitu 340/180 = 1.89, Robin 510/600 = 0.85. The lambda compares
 *     b before a, so the HIGHEST value comes first. The (double) cast
 *     matters: without it, 12 / 5 is just 2 (integer division). Here
 *     the order happens to stay the same (3, 2, 1, 0), but close posts
 *     could tie.
 *     বাংলায়: Example 2-এ একই ৪টা পোস্ট ৩ রকম ক্রমে এসেছে। Trending
 *     মানে প্রতি মিনিটে লাইক: 3.17, 2.4, 1.89, 0.85। lambda-তে a-র আগে
 *     b লেখা, তাই সবচেয়ে বড় মান আগে আসে। (double) না দিলে 12 / 5 হয়
 *     শুধু 2 (integer division)। এখানে ভাগ্যক্রমে ক্রম একই থাকে
 *     (3, 2, 1, 0), কিন্তু কাছাকাছি পোস্টগুলো সমান হয়ে যেতে পারে।
 *
 *  4. Example 3: simple = 100000 x 0.08 x 3 = 24000. Compound =
 *     100000 x 1.08^3 - 100000, and the real double is
 *     25971.20000000001 (a tiny rounding error). %9.2f rounds it to
 *     25971.20, so you never see it. Promo = 24000 + 2000 = 26000.
 *     বাংলায়: Example 3-এ simple = 24000। Compound-এর আসল double মান
 *     25971.20000000001 (ছোট্ট rounding error); %9.2f দুই দশমিকে গোল
 *     করে 25971.20 দেখায়, তাই এটা চোখে পড়ে না। Promo = 24000 + 2000।
 *
 *  5. Example 4: "XML" is not in the map, so getOrDefault() gives back
 *     the TEXT strategy, and the XML line looks exactly like the TEXT
 *     line. The lines follow the userChoices array (JSON, CSV, TEXT,
 *     XML), not the order of the map. In the JSON lambda, \" inside a
 *     String prints one double quote.
 *     বাংলায়: Example 4-এ "XML" ম্যাপে নেই, তাই getOrDefault() TEXT
 *     strategy ফেরত দেয়; সেজন্য XML লাইনটা TEXT লাইনের মতোই। লাইনগুলো
 *     userChoices array-র ক্রমে আসে, ম্যাপের ক্রমে নয়। JSON lambda-তে
 *     String-এর ভেতরে \" লিখলে একটা ডাবল কোট ছাপা হয়।
 *
 *  6. Exam point: a lambda may only use local variables that never
 *     change. If you write  double bonus = 2000; bonus = 3000;  and use
 *     bonus inside the promo lambda, javac says:
 *         error: local variables referenced from a lambda expression must be final or effectively final
 *     বাংলায়: পরীক্ষার পয়েন্ট: lambda-র ভেতরে শুধু এমন local ভেরিয়েবল
 *     ব্যবহার করা যায় যার মান পরে আর বদলায় না। bonus-এর মান বদলে
 *     lambda-তে ব্যবহার করলে ওপরের error আসে।
 */
