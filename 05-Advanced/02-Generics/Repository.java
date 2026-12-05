// =============================================================
// Repository<T>: a generic storage class (used by Practice.java, Example 2)
// Write it once, then store Products, Strings, Students... anything.
// =============================================================

import java.util.ArrayList;

public class Repository<T> {

    private String name;
    private ArrayList<T> items = new ArrayList<>();   // a list of whatever T is

    public Repository(String name) {
        this.name = name;
    }

    public void save(T item) {
        items.add(item);
    }

    // Returns the item, or null if the position doesn't exist
    public T findByPosition(int position) {
        if (position < 0 || position >= items.size()) {
            return null;
        }
        return items.get(position);
    }

    // Returns a COPY, so outside code can't change our private list
    public ArrayList<T> findAll() {
        return new ArrayList<>(items);
    }

    public int count() {
        return items.size();
    }

    public String getName() {
        return name;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Repository.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Repository
 *
 *  That is NOT a bug. Repository is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Repository একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  Repository prints NOTHING itself. Practice prints what it returns:
 *
 *  getName() and count():
 *     Products: 3 saved
 *     Usernames: 2 saved
 *
 *  findByPosition(1), findByPosition(0) and findByPosition(9):
 *     Product at position 1 : Keyboard (Tk 1500.0)
 *     Username at position 0: rahim_dev
 *     Product at position 9 : null
 *
 *  findAll() returns a copy of the product list, which Practice adds up:
 *     Total of all prices   : 4850.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Positions start at 0, so position 1 is the SECOND product
 *     (Keyboard). Position 9 does not exist, so the method returns null
 *     instead of crashing, and null prints as the word "null".
 *     বাংলায়: position শুরু হয় 0 থেকে, তাই 1 মানে দ্বিতীয় প্রোডাক্ট।
 *     9 নম্বর নেই, তাই ক্র্যাশ না করে null ফেরত দেয়।
 *
 *  2. One class, many types: Repository<Product> and Repository<String>
 *     are the same code. save() only accepts the chosen type, so
 *     products.save("Laptop") does not compile:
 *         error: incompatible types: String cannot be converted to Product
 *     বাংলায়: একই কোড দিয়ে Product আর String দুই ধরনের repository।
 *     ভুল টাইপ save করতে গেলে compile error আসে।
 *
 *  3. findAll() returns a NEW ArrayList (a copy). Code outside can
 *     change that copy, but not the private list inside the repository.
 *     বাংলায়: findAll() একটা কপি ফেরত দেয়, তাই বাইরে থেকে ভেতরের
 *     private লিস্ট বদলানো যায় না।
 */
