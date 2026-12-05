// =============================================================
// Topic 04: Methods
// Model class: GameCharacter (used by Practice.java, Example 1)
//
// Built in the same style as the VirtualPet class from your lab,
// but with camelCase names: checkStatus() instead of check_status().
// =============================================================

public class GameCharacter {

    // ---------- Attributes ----------
    String name;
    int health;     // 0 to 100
    int energy;     // 0 to 100
    int coins;

    // ---------- Methods ----------

    // Returns true or false. Other methods use it to make decisions.
    boolean isTired() {
        return energy < 30;
    }

    // Working costs energy and earns coins.
    // Validation: refuses if there isn't enough energy.
    void work(int hours) {
        int energyNeeded = hours * 15;
        if (energyNeeded > energy) {
            System.out.println(name + " can't work " + hours + " hours: needs " + energyNeeded
                    + " energy, has only " + energy + ".");
        } else {
            energy = energy - energyNeeded;
            coins = coins + hours * 20;
            System.out.println(name + " worked " + hours + " hours and earned " + (hours * 20) + " coins.");
        }
    }

    // Resting gives back energy, but never more than 100.
    void rest() {
        energy = energy + 50;
        if (energy > 100) {
            energy = 100;
        }
        System.out.println(name + " rested. Energy is now " + energy + ".");
    }

    // Returns true if the potion was bought, false if not.
    boolean buyPotion() {
        if (coins < 50) {
            System.out.println(name + " needs 50 coins for a potion, but has only " + coins + ".");
            return false;
        }
        coins = coins - 50;
        health = health + 30;
        if (health > 100) {
            health = 100;
        }
        System.out.println(name + " drank a potion. Health is now " + health + ".");
        return true;
    }

    // Prints the current state. It calls isTired() to decide what to show.
    void checkStatus() {
        System.out.print(name + " -> health: " + health + ", energy: " + energy + ", coins: " + coins);
        if (isTired()) {
            System.out.println(" (tired)");
        } else {
            System.out.println(" (ready)");
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java GameCharacter.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: GameCharacter
 *
 *  That is NOT a bug. GameCharacter is a blueprint with no main()
 *  method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। GameCharacter একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  hero.checkStatus()  (at the start) prints:
 *     Mithila -> health: 60, energy: 80, coins: 10 (ready)
 *  hero.work(3)  prints:
 *     Mithila worked 3 hours and earned 60 coins.
 *  hero.buyPotion()  prints this, then returns true:
 *     Mithila drank a potion. Health is now 90.
 *  hero.work(3)  again prints (refused):
 *     Mithila can't work 3 hours: needs 45 energy, has only 35.
 *  hero.rest()  prints:
 *     Mithila rested. Energy is now 85.
 *  hero.checkStatus()  prints:
 *     Mithila -> health: 90, energy: 85, coins: 20 (ready)
 *  hero.buyPotion()  again prints this, then returns false:
 *     Mithila needs 50 coins for a potion, but has only 20.
 *
 *  isTired() prints nothing; it returns true or false. The line
 *  "Tip: work a bit more to earn coins." is printed by Practice.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. checkStatus() uses print() first, which does NOT end the line,
 *     then println(" (ready)"). That is why "(ready)" sits on the SAME
 *     line as the numbers.
 *     বাংলায়: print() লাইন শেষ করে না, তাই পরের println(" (ready)")
 *     একই লাইনে বসে।
 *
 *  2. isTired() is  energy < 30. Energy is 80 and then 85 when
 *     checkStatus() runs, so both lines say "(ready)". With energy 29
 *     it would say "(tired)".
 *     বাংলায়: শর্তটা energy < 30। দুবারই energy 30-এর বেশি (80, 85),
 *     তাই দুবারই "(ready)"। energy 29 হলে "(tired)" দেখাত।
 *
 *  3. return ends a method at once. In buyPotion(), when coins < 50 it
 *     prints the message and returns false; the lines below never run,
 *     so the coins and health do not change.
 *     বাংলায়: return লেখার সঙ্গে সঙ্গে মেথড শেষ হয়ে যায়। coins 50-এর
 *     কম হলে buyPotion() false ফেরত দেয়, নিচের লাইনগুলো আর চলে না।
 *
 *  4. Same idea as the VirtualPet class from your lab, but with
 *     camelCase names: checkStatus(), not check_status().
 *     বাংলায়: ল্যাবের VirtualPet-এর মতোই, তবে নাম camelCase-এ:
 *     checkStatus(), check_status() নয়।
 */
