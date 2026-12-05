// =============================================================
// ContentCreator: a CONCRETE SUBJECT.
// A social media creator. When they publish a post, every
// subscribed observer is notified automatically.
// =============================================================

import java.util.ArrayList;
import java.util.List;

public class ContentCreator implements Subject {

    private String name;
    private int postCount;

    // The list of observers. Its type uses the INTERFACE, so any kind
    // of observer (Follower, PostAnalytics, ...) can be added.
    private List<Observer> observers = new ArrayList<>();

    public ContentCreator(String name) {
        this.name = name;
    }

    @Override
    public void subscribe(Observer observer) {
        if (observers.contains(observer)) {          // pressing "Follow" twice
            System.out.println("  (already subscribed: ignored)");
            return;
        }
        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String postTitle) {
        // The creator doesn't know WHO is listening or WHAT they will do.
        // It just calls update() on each one.
        for (Observer observer : observers) {
            observer.update(name, postTitle);
        }
    }

    // The state change: a new post. It triggers the notifications.
    public void publishPost(String postTitle) {
        postCount++;
        System.out.println(name + " published post #" + postCount + ": \"" + postTitle + "\"");
        notifyObservers(postTitle);
    }

    public int getSubscriberCount() {
        return observers.size();
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ContentCreator.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ContentCreator
 *
 *  That is NOT a bug. ContentCreator is a blueprint (the subject) with no
 *  main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ContentCreator একটা ব্লুপ্রিন্ট (subject), এতে
 *  main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  rafi.subscribe(nusrat)  (the second time)  prints:
 *       (already subscribed: ignored)
 *  rafi.publishPost("Java Singleton explained in 5 minutes")  prints:
 *     Rafi Codes published post #1: "Java Singleton explained in 5 minutes"
 *  rafi.publishPost("Factory pattern with real examples")     prints:
 *     Rafi Codes published post #2: "Factory pattern with real examples"
 *
 *  After each of those two lines, notifyObservers() makes the observers
 *  print their own lines. getSubscriberCount() prints nothing; it
 *  returns 0, 4 and 3, which Main prints as "Subscribers: ...".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Notification order = subscribe order. The observers sit in an
 *     ArrayList, and notifyObservers() walks it from the start. Post #1
 *     reaches Nusrat, Tanvir, Mitu, analytics; post #2 (Tanvir gone)
 *     reaches Nusrat, Mitu, analytics.
 *     বাংলায়: যে ক্রমে subscribe, সেই ক্রমেই নোটিফিকেশন। observer-রা
 *     ArrayList-এ থাকে, আর notifyObservers() শুরু থেকে চলে। post #1 পায়
 *     Nusrat, Tanvir, Mitu, analytics; post #2 পায় Nusrat, Mitu, analytics।
 *
 *  2. publishPost() prints its own line BEFORE it calls
 *     notifyObservers(), so "published post #..." is always above the
 *     observers' lines.
 *     বাংলায়: publishPost() আগে নিজের লাইন ছাপে, তারপর notifyObservers()
 *     কল করে, তাই "published post #..." সবসময় observer-দের লাইনের ওপরে।
 *
 *  3. The contains() check stops double follows. Remove it and Main
 *     shows "Subscribers: 5", and Nusrat gets post #1 twice (her second
 *     line comes last, after analytics).
 *     বাংলায়: contains() যাচাই দুবার follow আটকায়। এটা সরালে
 *     "Subscribers: 5" আসে, আর Nusrat post #1 দুবার পায় (দ্বিতীয়টা
 *     analytics-এর পরে, একদম শেষে)।
 */
