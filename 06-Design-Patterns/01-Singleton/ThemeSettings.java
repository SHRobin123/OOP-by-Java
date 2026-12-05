// =============================================================
// ThemeSettings: a LAZY Singleton for a social media app.
// Used by Practice.java (Example 3).
//
// Why a singleton? Dark mode is ONE setting for the whole app.
// When the user switches it on in the Settings screen, the Feed
// and Profile screens must see the change too.
// =============================================================

public class ThemeSettings {

    private static ThemeSettings instance;

    private boolean darkMode;      // false = light mode (the default)
    private int fontSize = 14;

    private ThemeSettings() {
    }

    public static ThemeSettings getInstance() {
        if (instance == null) {
            instance = new ThemeSettings();
        }
        return instance;
    }

    public boolean isDarkMode() {
        return darkMode;
    }

    public void setDarkMode(boolean darkMode) {
        this.darkMode = darkMode;
    }

    public int getFontSize() {
        return fontSize;
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ThemeSettings.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ThemeSettings
 *
 *  That is NOT a bug. ThemeSettings has no main() method. Practice.java
 *  uses it (Example 3), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ThemeSettings-এ main() নেই। Practice.java
 *  (Example 3) এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING. It only stores two settings and gives
 *  them back. Practice's showScreen() reads them and prints:
 *
 *  before the change (isDarkMode() is false, getFontSize() is 14):
 *     Feed screen -> LIGHT mode, font 14px
 *  after setDarkMode(true) and setFontSize(16):
 *     Feed screen -> DARK mode, font 16px
 *     Profile screen -> DARK mode, font 16px
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. darkMode is never given a value, so it starts as false (the
 *     default for a boolean field). That is why the first line says
 *     LIGHT. fontSize starts at 14 because of  = 14  in the class.
 *     বাংলায়: darkMode-এ কোনো মান দেওয়া হয়নি, তাই boolean ফিল্ডের
 *     ডিফল্ট মান false; এজন্য প্রথমে LIGHT। fontSize শুরুতে 14, কারণ
 *     ক্লাসেই = 14 লেখা আছে।
 *
 *  2. The setters are called once, on Practice's  settings  variable.
 *     showScreen() gets its own  theme  variable from getInstance(),
 *     but it is the SAME object, so both Feed and Profile see the
 *     change. With a normal class and "new" in every screen, Feed would
 *     still say LIGHT.
 *     বাংলায়: setter একবারই কল হয়েছে settings ভেরিয়েবলে। showScreen()
 *     getInstance() থেকে নিজের theme ভেরিয়েবল পায়, কিন্তু অবজেক্ট একই,
 *     তাই Feed আর Profile দুটোই পরিবর্তন দেখে। প্রতিটি স্ক্রিন new দিয়ে
 *     আলাদা অবজেক্ট বানালে Feed তখনো LIGHT দেখাত।
 */
