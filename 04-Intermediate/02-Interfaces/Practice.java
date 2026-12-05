// =============================================================
// Topic 04-02: Interfaces (more practice examples)
// Uses: Likeable.java, Shareable.java, PhotoPost.java,
//       PostComment.java, Notifier.java, EmailNotifier.java,
//       SmsNotifier.java, DiscountRule.java,
//       PercentageDiscount.java, FlatDiscount.java,
//       Camera.java, MusicPlayer.java, Smartphone.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Social media (one class, two interfaces) ----------
        // A photo is Likeable AND Shareable; a comment is only Likeable.
        System.out.println("=== Example 1: Social Media Reactions ===");
        PhotoPost photo = new PhotoPost("Nusrat", "Sunset at Cox's Bazar");
        PostComment comment = new PostComment("Arif", "Beautiful!");

        // Both can be liked, so both fit in an array of Likeable
        Likeable[] likeables = { photo, comment };
        for (int i = 0; i < likeables.length; i++) {
            likeables[i].like();
            likeables[i].like();
        }
        photo.like();                      // one more like for the photo

        // Only the photo can be shared
        Shareable shareable = photo;
        shareable.share("Messenger");
        shareable.share("WhatsApp");
        // Shareable wrong = comment;      // error: incompatible types: PostComment cannot be converted to Shareable

        photo.printSummary();
        comment.printSummary();
        System.out.println();

        // ---------- Example 2: Student management (program to an interface) ----------
        // publishResult() accepts ANY Notifier: email today, SMS today,
        // maybe a mobile-app notifier next year, without changing it.
        System.out.println("=== Example 2: Result Notifications ===");
        String[] emails = { "nusrat@dsu.edu", "arif@dsu.edu" };
        String[] phones = { "01711-000001", "01811-000002", "01911-000003" };
        publishResult(new EmailNotifier(), emails);
        publishResult(new SmsNotifier(), phones);
        System.out.println();

        // ---------- Example 3: E-commerce discounts (a functional interface) ----------
        // DiscountRule has exactly ONE abstract method: apply(price).
        // showDiscount() works with any rule we pass in.
        System.out.println("=== Example 3: Discount Rules (functional interface) ===");
        double price = 2000.0;
        showDiscount("10% student discount", new PercentageDiscount(10.0), price);
        showDiscount("300 Tk coupon", new FlatDiscount(300.0), price);
        showDiscount("Eid sale 25%", new PercentageDiscount(25.0), price);
        showDiscount("2500 Tk coupon", new FlatDiscount(2500.0), price);   // can't go below 0
        System.out.println();

        // ---------- Example 4: Smartphone (two interfaces, same default method) ----------
        // Camera and MusicPlayer both have a default getInfo(),
        // so Smartphone had to override it.
        System.out.println("=== Example 4: Smartphone (default method clash) ===");
        Smartphone phone = new Smartphone("Nova X5");
        Camera camera = phone;             // the phone, seen as a camera
        MusicPlayer player = phone;        // the SAME phone, seen as a music player
        camera.takePhoto();
        player.playSong("Ami Banglay Gaan Gai");
        System.out.println("Phone info : " + phone.getInfo());
        System.out.println("Camera view: " + camera.getInfo());   // still Smartphone's version
    }

    // Example 2 helper: the parameter type is the INTERFACE.
    public static void publishResult(Notifier notifier, String[] recipients) {
        notifier.sendToAll(recipients, "CSE 2nd semester results are published.");
    }

    // Example 3 helper: the parameter type is the FUNCTIONAL interface.
    public static void showDiscount(String label, DiscountRule rule, double price) {
        System.out.println(label + ": " + price + " -> " + rule.apply(price));
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Social Media Reactions ===
 *     Nusrat's photo shared to Messenger
 *     Nusrat's photo shared to WhatsApp
 *     Photo by Nusrat "Sunset at Cox's Bazar": 3 likes, 2 shares
 *     Comment by Arif "Beautiful!": 2 likes
 *
 *     === Example 2: Result Notifications ===
 *     Sending via Email to 2 students:
 *       [Email] To: nusrat@dsu.edu | Subject: Notice | CSE 2nd semester results are published.
 *       [Email] To: arif@dsu.edu | Subject: Notice | CSE 2nd semester results are published.
 *     Sending via SMS to 3 students:
 *       [SMS] 01711-000001: CSE 2nd semester results are published.
 *       [SMS] 01811-000002: CSE 2nd semester results are published.
 *       [SMS] 01911-000003: CSE 2nd semester results are published.
 *
 *     === Example 3: Discount Rules (functional interface) ===
 *     10% student discount: 2000.0 -> 1800.0
 *     300 Tk coupon: 2000.0 -> 1700.0
 *     Eid sale 25%: 2000.0 -> 1500.0
 *     2500 Tk coupon: 2000.0 -> 0.0
 *
 *     === Example 4: Smartphone (default method clash) ===
 *     Nova X5 took a photo.
 *     Nova X5 is playing "Ami Banglay Gaan Gai".
 *     Phone info : Nova X5 | Camera: 50 MP | Music: MP3 player
 *     Camera view: Nova X5 | Camera: 50 MP | Music: MP3 player
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Practice.java uses THIRTEEN other files from this folder (see the
 *     list at the top). "java Practice.java" compiles them all for you.
 *     None of them can be run alone: they have no main().
 *     বাংলায়: Practice.java এই ফোল্ডারের তেরোটা ফাইল ব্যবহার করে, আর
 *     "java Practice.java" সবগুলো নিজেই কম্পাইল করে নেয়। ওগুলোর কোনোটাই
 *     একা রান করা যায় না।
 *
 *  2. Example 1: the two "shared to" lines come BEFORE the summaries,
 *     because share() prints at the moment it is called. like() prints
 *     nothing. The photo has 3 likes (2 in the loop + 1 extra), the
 *     comment has 2.
 *     বাংলায়: Example 1-এ "shared to" লাইন দুটো সারাংশের আগে আসে, কারণ
 *     share() ডাকার সাথে সাথেই ছাপে। like() কিছু ছাপে না। ছবির লাইক 3
 *     (লুপে 2 + আলাদা 1), কমেন্টের 2।
 *
 *  3. Example 2: the "Sending via ... to N students:" line comes from the
 *     DEFAULT method sendToAll() in Notifier. It then calls send() for
 *     each recipient, and Java runs EmailNotifier's or SmsNotifier's
 *     send(). That is why the same method prints "[Email] To: ..." lines
 *     first and "[SMS] ..." lines next.
 *     বাংলায়: Example 2-এর "Sending via ..." লাইনটা Notifier-এর default
 *     sendToAll() ছাপে। তারপর এটা প্রত্যেকের জন্য send() ডাকে, আর Java
 *     আসল অবজেক্টের send() চালায়; তাই একবার Email আর একবার SMS লাইন।
 *
 *  4. Example 3 math (all doubles, so every result shows ".0"):
 *       2000 - 2000 * 10 / 100 = 1800.0
 *       2000 - 300            = 1700.0
 *       2000 - 2000 * 25 / 100 = 1500.0
 *       2000 - 2500 = -500, but FlatDiscount returns 0.0 instead
 *     বাংলায়: Example 3-এ সব double, তাই প্রতিটি ফলাফলে ".0" থাকে। 2500
 *     টাকার কুপনে দাম -500 হতো, কিন্তু FlatDiscount 0.0 ফেরত দেয়।
 *
 *  5. Example 4: "Camera view" prints the SAME text as "Phone info".
 *     camera is a Camera variable, but the object is a Smartphone, and
 *     Java runs the object's own getInfo(), not Camera's default.
 *     বাংলায়: Example 4-এ "Camera view" আর "Phone info" একই লেখা ছাপে।
 *     ভেরিয়েবলের টাইপ Camera হলেও অবজেক্টটা Smartphone, তাই Java
 *     Smartphone-এর getInfo() চালায়।
 *
 *  6. Common mistake: a PostComment is not Shareable. Removing the // in
 *     Shareable wrong = comment;  gives:
 *         error: incompatible types: PostComment cannot be converted to Shareable
 *     বাংলায়: সাধারণ ভুল: PostComment Shareable নয়, তাই
 *     Shareable wrong = comment; লিখলে ওপরের error আসে।
 */
