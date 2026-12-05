// =============================================================
// NoticeBoard: the subject (Practice.java, Example 3).
// A university notice board that pushes every new notice to
// all subscribed channels.
// =============================================================

import java.util.ArrayList;
import java.util.List;

public class NoticeBoard {

    private List<NoticeListener> listeners = new ArrayList<>();

    public void subscribe(NoticeListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void unsubscribe(NoticeListener listener) {
        listeners.remove(listener);
    }

    public void publish(String notice) {
        System.out.println("NOTICE: " + notice);
        for (NoticeListener listener : listeners) {
            listener.onNotice(notice);
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java NoticeBoard.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: NoticeBoard
 *
 *  That is NOT a bug. NoticeBoard is a blueprint (the subject) with no
 *  main() method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। NoticeBoard একটা ব্লুপ্রিন্ট (subject), এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  board.publish(...) x 3 prints the NOTICE lines:
 *     NOTICE: Mid-term exam routine published for CSE-2nd year
 *     NOTICE: Campus will remain closed on Friday
 *     NOTICE: Final exam form fill-up deadline: 20 December
 *
 *  After each NOTICE line, the subscribed lambdas print their own
 *  indented lines, in the order they subscribed.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Order: the NOTICE line first, then Student app, Guardian SMS,
 *     Website banner (subscribe order). After unsubscribe(websiteBanner)
 *     the last notice has no banner line.
 *     বাংলায়: ক্রম: আগে NOTICE লাইন, তারপর Student app, Guardian SMS,
 *     Website banner (subscribe-এর ক্রম)। unsubscribe(websiteBanner)-এর
 *     পর শেষ নোটিশে banner-এর লাইন নেই।
 *
 *  2. unsubscribe() removes the SAME object you subscribed. That is why
 *     Practice keeps the banner lambda in a variable; writing the lambda
 *     again makes a new object and removes nothing.
 *     বাংলায়: unsubscribe() ঠিক সেই object-টাই সরায় যেটা subscribe করা
 *     হয়েছিল। তাই Practice banner lambda-টা ভেরিয়েবলে রাখে; আবার লিখলে
 *     নতুন object হয়, কিছুই সরে না।
 */
