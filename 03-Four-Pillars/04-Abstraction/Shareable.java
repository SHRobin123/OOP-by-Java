// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: Shareable.java  (used by Practice.java, Example 4)
//
// A FIRST LOOK at an interface: a list of abilities ("can-do"),
// with no fields and no constructor. Any class can promise to
// have these abilities by writing "implements Shareable".
// =============================================================

public interface Shareable {

    // No body, no "abstract" keyword needed: interface methods
    // like this one are automatically public and abstract.
    void share(String platform);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Shareable.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Shareable
 *
 *  That is NOT a bug. Shareable is an INTERFACE with no main() method
 *  (Java still says "class" in the message). Practice.java uses it
 *  (Example 4), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Shareable একটা interface, এতে main() নেই
 *  (মেসেজে তবু "class" লেখা থাকে)। Practice.java এটা ব্যবহার করে,
 *  তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  NOTHING. An interface has no working code here, only a promise (a
 *  contract): every class that "implements Shareable" must have a
 *  share(String) method. The lines come from those classes:
 *     Shared blog post "10 Java tips for beginners" by Sadia on Facebook
 *  (BlogPost's share()), and
 *     Shared product "Wireless Earbuds" (2200.0 Tk) on Facebook
 *     Shared product "Smart Watch" (4500.0 Tk) on WhatsApp
 *  (Product's share()).
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Interface methods like share() are automatically public and
 *     abstract, even without those words. There are no fields and no
 *     constructor.
 *     বাংলায়: interface-এর share()-এর মতো মেথড নিজে থেকেই public আর
 *     abstract; এতে কোনো field বা constructor নেই।
 *
 *  2. You cannot create an interface object. new Shareable() gives:
 *         error: Shareable is abstract; cannot be instantiated
 *     (yes, the message says "abstract" even for an interface).
 *     বাংলায়: interface-এর অবজেক্ট বানানো যায় না; মেসেজে interface
 *     হলেও "abstract" লেখা আসে।
 *
 *  3. A Shareable variable only knows share(). With
 *     Shareable s = new Product(...),  s.getPrice()  gives:
 *         error: cannot find symbol
 *           symbol:   method getPrice()
 *           location: variable s of type Shareable
 *     বাংলায়: Shareable variable শুধু share() চেনে; তাই s.getPrice()
 *     লিখলে ওপরের error আসে।
 *
 *  4. The implementing method must stay public. Remove "public" from
 *     share() in BlogPost and you get:
 *         error: share(String) in BlogPost cannot implement share(String) in Shareable
 *           attempting to assign weaker access privileges; was public
 *     বাংলায়: implement করা মেথডকে public রাখতেই হবে; public বাদ দিলে
 *     ওপরের error আসে।
 */
