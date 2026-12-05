// =============================================================
// Smartphone.java (used by Practice.java, Example 4)
// Implements Camera AND MusicPlayer. Both interfaces have a
// default getInfo(), so Java can't choose: Smartphone MUST
// override getInfo() itself.
// =============================================================

public class Smartphone implements Camera, MusicPlayer {

    private final String model;

    public Smartphone(String model) {
        this.model = model;
    }

    @Override
    public void takePhoto() {
        System.out.println(model + " took a photo.");
    }

    @Override
    public void playSong(String song) {
        System.out.println(model + " is playing \"" + song + "\".");
    }

    // REQUIRED: resolves the clash between the two default methods.
    // InterfaceName.super.method() calls that interface's default version.
    @Override
    public String getInfo() {
        return model + " | " + Camera.super.getInfo() + " | " + MusicPlayer.super.getInfo();
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Smartphone.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Smartphone
 *
 *  That is NOT a bug. Smartphone is a blueprint with no main() method.
 *  Practice.java uses it (Example 4), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Smartphone একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java (Example 4) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  camera.takePhoto()                     prints:
 *     Nova X5 took a photo.
 *  player.playSong("Ami Banglay Gaan Gai") prints:
 *     Nova X5 is playing "Ami Banglay Gaan Gai".
 *
 *  getInfo() prints nothing; it returns
 *  "Nova X5 | Camera: 50 MP | Music: MP3 player", and Practice prints
 *  it twice:
 *     Phone info : Nova X5 | Camera: 50 MP | Music: MP3 player
 *     Camera view: Nova X5 | Camera: 50 MP | Music: MP3 player
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Camera and MusicPlayer BOTH have a default getInfo(), so this
 *     class MUST override it. Delete getInfo() and you get:
 *         error: types Camera and MusicPlayer are incompatible;
 *           class Smartphone inherits unrelated defaults for getInfo() from types Camera and MusicPlayer
 *     বাংলায়: দুই ইন্টারফেসেই default getInfo() আছে, তাই এই ক্লাসকে
 *     getInfo() override করতেই হবে; মুছে দিলে ওপরের error আসে।
 *
 *  2. Camera.super.getInfo() calls Camera's default version ("Camera:
 *     50 MP"), and MusicPlayer.super.getInfo() calls MusicPlayer's
 *     ("Music: MP3 player"). That is how both pieces appear in one line.
 *     বাংলায়: InterfaceName.super.method() দিয়ে নির্দিষ্ট ইন্টারফেসের default
 *     ভার্সন ডাকা যায়; তাই দুটো অংশই এক লাইনে এসেছে।
 *
 *  3. phone, camera and player are ONE object. That is why "Camera view"
 *     prints the same text as "Phone info": Java always runs the
 *     object's own getInfo().
 *     বাংলায়: phone, camera, player তিনটাই একই অবজেক্ট। তাই
 *     "Camera view" আর "Phone info" একই লেখা দেখায়।
 *
 *  4. Inside the String,  \"  prints the double quotes around the song
 *     name.
 *     বাংলায়: String-এর ভেতরে \" লিখলে গানের নামের চারপাশে ডাবল কোট
 *     ছাপা হয়।
 */
