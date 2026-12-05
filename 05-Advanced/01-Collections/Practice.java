// =============================================================
// Topic 01 (Advanced): Collections (more practice examples)
//
// Files used: Practice.java, Student.java
//
// How to run (from this folder):
//   java Practice.java
// (Java finds Student.java in the same folder automatically.)
// =============================================================

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Student management (your own objects in a list) ----------
        // ArrayList<Student> holds Student OBJECTS, not just Strings or numbers.
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("261010101", "Sabbir Hossain Robin", 3.85));
        students.add(new Student("261010102", "Tanvir Hasan", 2.75));
        students.add(new Student("261010103", "Rakib Hossain", 1.95));
        students.add(new Student("261010104", "Farhana Akter", 3.40));

        System.out.println("=== Example 1: Student List ===");
        for (Student s : students) {
            System.out.println("  " + s);            // uses Student.toString()
        }

        // Find the topper and the average CGPA with one loop
        Student topper = students.get(0);            // assume the first one is the best...
        double sum = 0;
        for (Student s : students) {
            if (s.getCgpa() > topper.getCgpa()) {    // ...and replace it if we find better
                topper = s;
            }
            sum = sum + s.getCgpa();
        }
        System.out.println("Topper      : " + topper.getName());
        System.out.println("Average CGPA: " + (sum / students.size()));

        // Remove students on probation (CGPA below 2.0) SAFELY with an Iterator.
        // Never call students.remove(s) inside a for-each loop (see README, section 7).
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getCgpa() < 2.0) {
                it.remove();
                System.out.println("On probation, removed: " + s.getName());
            }
        }
        System.out.println("Students left: " + students.size());
        System.out.println();

        // ---------- Example 2: Social media followers (HashSet = no duplicates) ----------
        HashSet<String> followers = new HashSet<>();
        followers.add("rahim_dev");
        followers.add("robin.codes");
        followers.add("tanvir99");
        followers.add("farhana_bd");

        // add() returns true if the item was new, false if it was already there
        boolean addedAgain = followers.add("rahim_dev");

        System.out.println("=== Example 2: Followers ===");
        System.out.println("Followed twice, added again? " + addedAgain);   // false
        System.out.println("Followers: " + followers);   // order is NOT guaranteed
        System.out.println("Count    : " + followers.size());
        System.out.println("Does tanvir99 follow you? " + followers.contains("tanvir99"));

        followers.remove("tanvir99");                     // tanvir99 unfollowed
        System.out.println("After unfollow, count: " + followers.size());

        // A quick way to remove duplicates from a list: copy it into a set
        ArrayList<String> storyViews = new ArrayList<>();
        storyViews.add("rahim_dev");
        storyViews.add("farhana_bd");
        storyViews.add("rahim_dev");      // watched the story twice
        storyViews.add("rahim_dev");      // and again!
        HashSet<String> uniqueViewers = new HashSet<>(storyViews);
        System.out.println("Story views: " + storyViews.size()
                + ", unique viewers: " + uniqueViewers.size());
        System.out.println();

        // ---------- Example 3: Word count (HashMap: word -> how many times) ----------
        String post = "java is fun and java is powerful and java is everywhere";
        String[] words = post.split(" ");               // split the text at every space

        HashMap<String, Integer> counts = new HashMap<>();
        for (String word : words) {
            // first time: getOrDefault gives 0, so we store 1
            // next times: we get the old count and store old + 1
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }

        System.out.println("=== Example 3: Word Count ===");
        System.out.println("'java' appears   : " + counts.get("java") + " times");
        System.out.println("Has 'python'?    : " + counts.containsKey("python"));
        System.out.println("Different words  : " + counts.size());
        System.out.println("Words (keySet)   : " + counts.keySet());   // HashMap order: not guaranteed

        // TreeMap keeps its keys SORTED, so we copy the counts into one to print A to Z.
        TreeMap<String, Integer> sorted = new TreeMap<>(counts);
        System.out.println("Alphabetical (entrySet of a TreeMap):");
        for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();

        // ---------- Example 4: Exam marks (wrapper classes + Collections helpers) ----------
        // A collection can only hold OBJECTS, so we write Integer, not int.
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(78);           // autoboxing: the int 78 becomes an Integer object
        marks.add(92);
        marks.add(65);
        marks.add(88);
        marks.add(92);

        int firstMark = marks.get(0);     // unboxing: Integer -> int, automatically
        int total = 0;
        for (int m : marks) {             // each Integer is unboxed to an int
            total = total + m;
        }

        System.out.println("=== Example 4: Exam Marks ===");
        System.out.println("Marks      : " + marks);
        System.out.println("First mark : " + firstMark);
        System.out.println("Total      : " + total);
        System.out.println("Highest    : " + Collections.max(marks));
        System.out.println("Lowest     : " + Collections.min(marks));

        Collections.sort(marks);          // smallest to largest
        System.out.println("Sorted     : " + marks);
        Collections.reverse(marks);       // now largest to smallest
        System.out.println("Reversed   : " + marks);

        // The remove() trap with Integer lists:
        marks.remove(1);                     // removes the element at INDEX 1 (a 92)
        System.out.println("remove(1)                  : " + marks);
        marks.remove(Integer.valueOf(65));   // removes the VALUE 65
        System.out.println("remove(Integer.valueOf(65)): " + marks);

        // Wrapper classes also convert text to numbers
        int parsed = Integer.parseInt("85");
        System.out.println("Integer.parseInt(\"85\") + 5 = " + (parsed + 5));
        System.out.println();

        // ---------- Example 5: Bank token queue (LinkedList) ----------
        // LinkedList is fast at adding/removing at the FRONT and the BACK.
        LinkedList<String> queue = new LinkedList<>();
        queue.addLast("Token 101: Rahim (deposit)");
        queue.addLast("Token 102: Karim (withdraw)");
        queue.addLast("Token 103: Sumi (new account)");
        queue.addFirst("Token 100: Senior citizen (priority)");   // jumps to the front

        System.out.println("=== Example 5: Bank Queue ===");
        System.out.println("Waiting      : " + queue.size());
        System.out.println("Next customer: " + queue.getFirst());
        System.out.println("Last in line : " + queue.getLast());

        while (!queue.isEmpty()) {
            String customer = queue.removeFirst();   // take from the front
            System.out.println("Serving -> " + customer);
        }
        System.out.println("Queue empty? " + queue.isEmpty());
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Student List ===
 *       261010101 | Sabbir Hossain Robin | CGPA 3.85
 *       261010102 | Tanvir Hasan | CGPA 2.75
 *       261010103 | Rakib Hossain | CGPA 1.95
 *       261010104 | Farhana Akter | CGPA 3.4
 *     Topper      : Sabbir Hossain Robin
 *     Average CGPA: 2.9875
 *     On probation, removed: Rakib Hossain
 *     Students left: 3
 *
 *     === Example 2: Followers ===
 *     Followed twice, added again? false
 *     Followers: [robin.codes, tanvir99, rahim_dev, farhana_bd]
 *     Count    : 4
 *     Does tanvir99 follow you? true
 *     After unfollow, count: 3
 *     Story views: 4, unique viewers: 2
 *
 *     === Example 3: Word Count ===
 *     'java' appears   : 3 times
 *     Has 'python'?    : false
 *     Different words  : 6
 *     Words (keySet)   : [java, powerful, and, everywhere, is, fun]
 *     Alphabetical (entrySet of a TreeMap):
 *       and -> 2
 *       everywhere -> 1
 *       fun -> 1
 *       is -> 3
 *       java -> 3
 *       powerful -> 1
 *
 *     === Example 4: Exam Marks ===
 *     Marks      : [78, 92, 65, 88, 92]
 *     First mark : 78
 *     Total      : 415
 *     Highest    : 92
 *     Lowest     : 65
 *     Sorted     : [65, 78, 88, 92, 92]
 *     Reversed   : [92, 92, 88, 78, 65]
 *     remove(1)                  : [92, 88, 78, 65]
 *     remove(Integer.valueOf(65)): [92, 88, 78]
 *     Integer.parseInt("85") + 5 = 90
 *
 *     === Example 5: Bank Queue ===
 *     Waiting      : 4
 *     Next customer: Token 100: Senior citizen (priority)
 *     Last in line : Token 103: Sumi (new account)
 *     Serving -> Token 100: Senior citizen (priority)
 *     Serving -> Token 101: Rahim (deposit)
 *     Serving -> Token 102: Karim (withdraw)
 *     Serving -> Token 103: Sumi (new account)
 *     Queue empty? true
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1 prints each Student through its toString(), so you see
 *     "261010101 | Sabbir Hossain Robin | CGPA 3.85". Farhana's 3.40 prints as
 *     3.4, because a double does not keep zeros at the end.
 *     বাংলায়: Student-এর toString() ঠিক করে দেয় কী ছাপা হবে।
 *     double শেষের শূন্য রাখে না, তাই 3.40 ছাপা হয় 3.4।
 *
 *  2. The average is calculated BEFORE Rakib is removed, so it uses all
 *     4 students: (3.85 + 2.75 + 1.95 + 3.4) / 4 = 11.95 / 4 = 2.9875.
 *     Only after that is Rakib (1.95) removed: "Students left: 3".
 *     বাংলায়: গড় বের করা হয়েছে Rakib-কে বাদ দেওয়ার আগে, তাই ৪ জনের
 *     গড় 2.9875। তারপর Rakib (1.95) বাদ পড়ে, থাকে ৩ জন।
 *
 *  3. A HashSet keeps NO duplicates. add("rahim_dev") a second time
 *     returns false and the count stays 4. For the same reason, 4 story
 *     views give only 2 unique viewers.
 *     বাংলায়: HashSet-এ একই জিনিস দুবার থাকে না। আগে থেকে থাকলে
 *     add() false দেয়, আর count বাড়ে না। তাই ৪টা ভিউ, কিন্তু
 *     আলাদা দর্শক মাত্র ২ জন।
 *
 *  4. ORDER: "Followers: [robin.codes, tanvir99, rahim_dev, farhana_bd]"
 *     and "Words (keySet)" are NOT in the order we added them. HashSet
 *     and HashMap place items by their hash code. For these exact values
 *     you get the same order on every run, but Java does NOT promise any
 *     order: other values (or another Java version) can come out
 *     differently. When order matters, use a TreeMap (sorted A-Z, like
 *     the "Alphabetical" list) or a LinkedHashMap (keeps adding order).
 *     বাংলায়: HashSet/HashMap ঢোকানোর ক্রম মনে রাখে না; hash code ধরে
 *     জায়গা ঠিক করে। এই মানগুলোর জন্য প্রতিবার একই ক্রম আসে, কিন্তু
 *     Java কোনো ক্রমের নিশ্চয়তা দেয় না। ক্রম দরকার হলে TreeMap
 *     (সাজানো) বা LinkedHashMap (ঢোকানোর ক্রম) ব্যবহার করো।
 *
 *  5. The remove() trap with Integer lists: marks.remove(1) removes the
 *     element at INDEX 1 (the second 92), not the number 1. To remove the
 *     VALUE 65 you need Integer.valueOf(65). If you write marks.remove(65),
 *     Java treats 65 as an index and crashes:
 *         Exception in thread "main" java.lang.IndexOutOfBoundsException: Index 65 out of bounds for length 4
 *     বাংলায়: Integer লিস্টে remove(1) মানে index 1-এর জিনিস মোছা,
 *     সংখ্যা 1 নয়। মান মুছতে চাইলে remove(Integer.valueOf(65)) লেখো।
 *     শুধু remove(65) লিখলে Java 65-কে index ধরে, আর প্রোগ্রাম ক্র্যাশ করে।
 *
 *  6. Example 5: Token 100 was added LAST, but addFirst() put it at the
 *     front, so it is served first. removeFirst() always takes from the
 *     front, so the rest are served in the order they joined (FIFO:
 *     first in, first out).
 *     বাংলায়: Token 100 সবার শেষে যোগ হলেও addFirst() তাকে লাইনের
 *     সামনে বসায়, তাই সে আগে সার্ভিস পায়। বাকিরা যে ক্রমে এসেছে সেই
 *     ক্রমেই সার্ভিস পায় (FIFO)।
 */
