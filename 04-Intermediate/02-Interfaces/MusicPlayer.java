// =============================================================
// MusicPlayer.java (used by Practice.java, Example 4)
// Has a default getInfo() too: the SAME name as in Camera.
// =============================================================

public interface MusicPlayer {

    void playSong(String song);

    default String getInfo() {
        return "Music: MP3 player";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java MusicPlayer.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: MusicPlayer
 *
 *  That is NOT a bug. MusicPlayer is an interface (a contract) with no
 *  main() method. Practice.java uses it (Example 4), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। MusicPlayer একটা ইন্টারফেস, এতে main()
 *  নেই। Practice.java (Example 4) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  MusicPlayer prints NOTHING by itself. player.playSong(...) runs
 *  Smartphone's playSong(), which prints:
 *     Nova X5 is playing "Ami Banglay Gaan Gai".
 *
 *  The default getInfo() returns "Music: MP3 player". Smartphone's
 *  getInfo() calls MusicPlayer.super.getInfo() and puts it at the END
 *  of the info lines:
 *     Phone info : Nova X5 | Camera: 50 MP | Music: MP3 player
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Camera ALSO has a default getInfo(). A class that implements both
 *     gets two versions and Java cannot choose, so the class MUST
 *     override it. Without Smartphone's getInfo() you get:
 *         error: types Camera and MusicPlayer are incompatible;
 *           class Smartphone inherits unrelated defaults for getInfo() from types Camera and MusicPlayer
 *     বাংলায়: Camera-তেও একই নামের default getInfo() আছে। দুটো ইন্টারফেস
 *     implement করলে Java ঠিক করতে পারে না কোনটা নেবে, তাই ক্লাসকে নিজেই
 *     getInfo() override করতে হয়; না করলে ওপরের error আসে।
 *
 *  2. player and camera point to the SAME phone, but a MusicPlayer
 *     variable sees only MusicPlayer's methods. player.takePhoto();
 *     gives:
 *         error: cannot find symbol
 *     বাংলায়: player আর camera একই ফোন, কিন্তু MusicPlayer ভেরিয়েবল শুধু
 *     MusicPlayer-এর মেথড দেখে, তাই player.takePhoto() লিখলে error আসে।
 */
