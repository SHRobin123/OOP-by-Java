# 04 · Observer

**Roadmap:** 03-Strategy → **04-Observer** → (07-Projects) 01-Bank-Management-System

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: followers get notified when a social media creator posts |
| `Subject.java` | The **subject interface**: `subscribe`, `unsubscribe`, `notifyObservers` |
| `Observer.java` | The **observer interface**: `update` |
| `ContentCreator.java` | The **concrete subject**: the creator being followed |
| `Follower.java`, `PostAnalytics.java` | The **concrete observers**: a user and an analytics tool |
| `Practice.java` | Three more examples: bank alerts, back-in-stock alerts, a notice board with lambda observers |
| `BalanceListener.java`, `MonitoredAccount.java`, `SmsAlertService.java`, `FraudDetector.java` | Practice Example 1 (banking, **push** style) |
| `StockSubscriber.java`, `ProductStock.java`, `WaitingCustomer.java` | Practice Example 2 (e-commerce, **pull** style) |
| `NoticeListener.java`, `NoticeBoard.java` | Practice Example 3 (university notice board, **lambda** observers) |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Complete solutions: open only after you've tried |

---

## 1. Why do we need Observer?

A creator on a social media app publishes a post. Several things must happen: every follower gets a notification, and the analytics tool records the post. The first version of the code usually looks like this:

```java
// BAD: the creator knows every follower and every tool by name
public class ContentCreator {
    private Follower nusrat = new Follower("Nusrat");
    private Follower tanvir = new Follower("Tanvir");
    private PostAnalytics analytics = new PostAnalytics();

    public void publishPost(String postTitle) {
        System.out.println("New post: " + postTitle);
        nusrat.showNotification(postTitle);
        tanvir.showNotification(postTitle);
        analytics.recordPost(postTitle);
        // Mitu followed today?   -> edit this class, add a line, recompile
        // Tanvir unfollowed?     -> edit this class, delete a line, recompile
        // Email digest feature?  -> edit this class again...
    }
}
```

What goes wrong:

1. **The creator knows too much.** It must know every class that cares about a post (`Follower`, `PostAnalytics`, …) and each one's method name (`showNotification`, `recordPost`). This is called **tight coupling**.
2. **Nobody can follow or unfollow while the app runs.** The list of followers is written in the source code. A real app has millions of users who follow and unfollow every second.
3. **Every new feature edits working code.** An email digest, a "trending" counter, a backup service: each one means opening `ContentCreator` again and re-testing it.
4. **The other option is worse: polling.** Each follower could ask the creator every minute, *"Any new post? Any new post?"* Most of the time the answer is "no", so that's wasted work, and when a post does arrive it is noticed up to a minute late.

We want the creator to keep a **list** of "anyone who is interested", let people **join and leave** that list at any time, and, when something happens, simply **tell everyone on the list**, without knowing who they are. That's the Observer pattern.

> **বাংলায়:** একটা সোশ্যাল মিডিয়া অ্যাপে একজন creator পোস্ট দিলে কয়েকটা কাজ হতে হয়: প্রতিটি follower নোটিফিকেশন পাবে, আর analytics টুল পোস্টটা রেকর্ড করবে। প্রথম সংস্করণে সাধারণত creator-এর ক্লাসের ভেতরেই প্রত্যেক follower-এর নাম লিখে সরাসরি তাদের মেথড কল করা হয়। সমস্যাগুলো: (১) creator অনেক বেশি জানে: কোন কোন ক্লাস পোস্টের খবর চায় আর তাদের মেথডের নাম কী (`showNotification`, `recordPost`); একে বলে **tight coupling**। (২) অ্যাপ চলার সময় কেউ follow বা unfollow করতে পারে না, কারণ follower-দের তালিকা সোর্স কোডেই লেখা; অথচ আসল অ্যাপে প্রতি সেকেন্ডে লাখো মানুষ follow-unfollow করে। (৩) প্রতিটি নতুন ফিচারের জন্য (ইমেইল ডাইজেস্ট, ট্রেন্ডিং কাউন্টার) চালু কোড আবার এডিট আর টেস্ট করতে হয়। (৪) বিকল্প উপায় আরও খারাপ: **polling**, অর্থাৎ প্রত্যেক follower প্রতি মিনিটে জিজ্ঞেস করবে "নতুন পোস্ট আছে?"; বেশিরভাগ সময় উত্তর "না", তাই কাজটা অপচয়, আর পোস্ট এলেও এক মিনিট পর্যন্ত দেরিতে জানা যায়। আমরা চাই creator একটা **তালিকা** রাখুক "যারা আগ্রহী", যে কেউ যেকোনো সময় সেই তালিকায় **যোগ দিতে বা বের হতে** পারুক, আর কিছু ঘটলে creator শুধু **তালিকার সবাইকে জানিয়ে দিক**, তারা কারা তা না জেনেই। এটাই Observer pattern।

---

## 2. A real-world example: subscribing to a YouTube channel

You like a cooking channel, so you press **Subscribe** and the **bell** icon. You don't visit the channel every hour to check for new videos. Instead, the moment a new video is uploaded, **YouTube notifies you**, along with thousands of other subscribers. The channel owner doesn't know your name or phone model; they just upload. If you lose interest, you press **Unsubscribe**, and the next video doesn't reach you. Other people keep getting it.

| Real world | Observer in Java |
|---|---|
| The channel | The **subject**: `ContentCreator` |
| Subscribers (you, your friends, a fan page that counts uploads) | The **observers**: `Follower`, `PostAnalytics` |
| Pressing "Subscribe" + bell | `creator.subscribe(observer)` |
| Pressing "Unsubscribe" | `creator.unsubscribe(observer)` |
| Uploading a new video | `creator.publishPost(title)` (the **state change**) |
| YouTube sending the notifications | `notifyObservers(...)` calling `update(...)` on each one |
| The channel doesn't know who you are | The subject only knows the `Observer` **interface** |

Other everyday examples: a **newspaper subscription** (the paper comes to you; you don't go to the press every morning), a **university notice board app** (a new notice reaches every student who installed it), and **bKash/bank SMS alerts** (every transaction sends you an SMS).

> **বাংলায়:** তুমি একটা রান্নার চ্যানেল পছন্দ করো, তাই **Subscribe** আর **বেল** আইকনে চাপ দিলে। নতুন ভিডিও এসেছে কি না দেখতে তুমি প্রতি ঘণ্টায় চ্যানেলে ঢোকো না; বরং নতুন ভিডিও আপলোড হওয়ার সাথে সাথে **YouTube তোমাকে জানিয়ে দেয়**, সাথে আরও হাজারো subscriber-কে। চ্যানেলের মালিক তোমার নাম বা ফোনের মডেল জানে না; সে শুধু আপলোড করে। আগ্রহ হারালে **Unsubscribe** চাপো, তখন পরের ভিডিওর খবর আর তোমার কাছে আসে না, কিন্তু অন্যরা ঠিকই পায়। Java-তে: চ্যানেল হলো **subject** (`ContentCreator`), subscriber-রা হলো **observer** (`Follower`, `PostAnalytics`), Subscribe চাপা মানে `subscribe(observer)`, ভিডিও আপলোড মানে **state change** (`publishPost`), আর YouTube-এর নোটিফিকেশন পাঠানো মানে প্রত্যেকের `update(...)` কল করা। চ্যানেল তোমাকে চেনে না, ঠিক যেমন subject শুধু `Observer` **interface** চেনে। আরও উদাহরণ: **পত্রিকার গ্রাহক** হওয়া (প্রতিদিন সকালে পত্রিকা তোমার কাছে আসে, তোমাকে প্রেসে যেতে হয় না), **ইউনিভার্সিটির নোটিশ অ্যাপ**, আর **বিকাশ/ব্যাংকের SMS অ্যালার্ট** (প্রতিটি লেনদেনে তোমার কাছে SMS আসে)।

---

## 3. What is the Observer pattern?

> **Observer** is a **behavioral** design pattern that sets up a **one-to-many** relationship between objects: when one object (the **subject**) changes, all the objects that **subscribed** to it (the **observers**) are **notified automatically**, through a common interface, so the subject doesn't need to know their concrete classes.

You'll also hear it called **publish–subscribe** ("pub-sub") or the **listener** pattern. In Java libraries, observers are very often named `...Listener` (like `BalanceListener` and `NoticeListener` in this folder, or `ActionListener` for button clicks).

**The participants**

| Participant | Its job | In our code |
|---|---|---|
| **Subject** (interface) | Declares how to join, leave and notify | `Subject` with `subscribe`, `unsubscribe`, `notifyObservers` |
| **Concrete subject** | Keeps the list of observers; notifies them when its state changes | `ContentCreator` |
| **Observer** (interface) | Declares the method the subject calls | `Observer` with `update(creatorName, postTitle)` |
| **Concrete observers** | Decide what to **do** when notified | `Follower`, `PostAnalytics` |
| **Client** | Creates the objects and subscribes observers to subjects | `Main` |

> **বাংলায়:** **Observer** হলো একটি **behavioral** design pattern, যা object-গুলোর মধ্যে **এক-থেকে-অনেক** (one-to-many) সম্পর্ক তৈরি করে: একটা object (**subject**) বদলালে, যারা তাকে **subscribe** করেছে (**observer**-রা), তারা সবাই একটা common interface-এর মাধ্যমে **স্বয়ংক্রিয়ভাবে খবর পায়**; ফলে subject-কে তাদের আসল ক্লাস জানতে হয় না। একে **publish–subscribe** ("pub-sub") বা **listener** pattern-ও বলে। Java-তে observer-দের নাম প্রায়ই `...Listener` হয় (যেমন এই ফোল্ডারের `BalanceListener`, `NoticeListener`, বা বাটন ক্লিকের জন্য `ActionListener`)। অংশগুলো: **Subject interface** (কীভাবে যোগ দেবে, বের হবে, খবর পাঠাবে), **Concrete subject** (observer-দের তালিকা রাখে, অবস্থা বদলালে জানায়), **Observer interface** (subject যে মেথড কল করে), **Concrete observers** (খবর পেলে কী **করবে** তা ঠিক করে), আর **Client** (object বানায় আর observer-দের subscribe করায়)।

---

## 4. How it works

### 4.1 The structure

```
              <<interface>>                              <<interface>>
   +-----------------------------------+        +----------------------------------+
   |             Subject               |        |             Observer             |
   +-----------------------------------+        +----------------------------------+
   | + subscribe(observer)             |        | + update(creatorName, postTitle) |
   | + unsubscribe(observer)           |        +----------------------------------+
   | + notifyObservers(postTitle)      |                  ^                ^
   +-----------------------------------+                  |   implements   |
                     ^                                     |                |
                     | implements               +------------------+  +-----------------+
   +-----------------------------------+        |     Follower     |  |  PostAnalytics  |
   |    ContentCreator  (subject)      |        +------------------+  +-----------------+
   +-----------------------------------+        | - name           |  | - postsRecorded |
   | - name : String                   |        +------------------+  +-----------------+
   | - observers : List<Observer>  ----+------->  has 0..many Observers (any class!)
   +-----------------------------------+
   | + publishPost(postTitle)          |
   +-----------------------------------+
```

The creator **has a list** of `Observer`s. The list's type is the **interface**, so a `Follower`, a `PostAnalytics`, or any class written next year can be in it. The arrow points from the subject to the interface only: `ContentCreator` never mentions `Follower` or `PostAnalytics`.

> **বাংলায়:** Creator-এর কাছে `Observer`-দের একটা **তালিকা আছে**। তালিকার টাইপ **interface**, তাই এতে `Follower`, `PostAnalytics`, এমনকি আগামী বছর লেখা কোনো ক্লাসও রাখা যায়। তীরচিহ্ন subject থেকে শুধু interface-এর দিকে যায়: `ContentCreator`-এর কোডে কোথাও `Follower` বা `PostAnalytics`-এর নাম নেই।

### 4.2 Step 1: the observer interface

```java
public interface Observer {
    void update(String creatorName, String postTitle);
}
```

This is the **contract** every observer signs: *"When something happens, call my `update` method and I'll handle it."* The subject will call only this method.

> **বাংলায়:** প্রত্যেক observer এই **চুক্তিতে** সই করে: "কিছু ঘটলে আমার `update` মেথড কল করো, বাকিটা আমি সামলাব।" Subject শুধু এই মেথডটাই কল করবে।

### 4.3 Step 2: the subject interface

```java
public interface Subject {
    void subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObservers(String postTitle);
}
```

Three jobs: let observers **join**, let them **leave**, and **tell all of them**. Notice the parameter type of `subscribe`: it's `Observer`, the interface.

(Having a `Subject` interface is optional. In Practice.java, `MonitoredAccount`, `ProductStock` and `NoticeBoard` don't implement one; they just have the methods. The **observer** interface is the part you can't skip.)

> **বাংলায়:** তিনটি কাজ: observer-দের **যোগ দিতে** দেওয়া, **বের হতে** দেওয়া, আর **সবাইকে জানানো**। খেয়াল করো, `subscribe`-এর প্যারামিটারের টাইপ `Observer`, অর্থাৎ interface। (`Subject` interface রাখা ঐচ্ছিক। Practice.java-তে `MonitoredAccount`, `ProductStock` আর `NoticeBoard` কোনো Subject interface implement করে না, শুধু মেথডগুলো রাখে। কিন্তু **observer** interface বাদ দেওয়া যায় না, ওটাই মূল অংশ।)

### 4.4 Step 3: the subject keeps a list

```java
private List<Observer> observers = new ArrayList<>();

public void subscribe(Observer observer) {
    if (observers.contains(observer)) {     // pressing "Follow" twice
        return;
    }
    observers.add(observer);
}

public void unsubscribe(Observer observer) {
    observers.remove(observer);
}
```

Following and unfollowing are just **adding to and removing from a list**, so they can happen at any moment while the program runs. The `contains` check stops the same observer from being added twice (otherwise it would get every notification twice).

> **বাংলায়:** Follow আর unfollow মানে শুধু একটা **তালিকায় যোগ করা আর তালিকা থেকে বাদ দেওয়া**, তাই প্রোগ্রাম চলার যেকোনো মুহূর্তে এটা করা যায়। `contains` দিয়ে যাচাই করায় একই observer দুবার যোগ হয় না (নাহলে সে প্রতিটি নোটিফিকেশন দুবার পেত)।

### 4.5 Step 4: when the state changes, notify everyone

```java
public void publishPost(String postTitle) {
    postCount++;                              // 1. the state changes
    notifyObservers(postTitle);               // 2. tell everyone
}

public void notifyObservers(String postTitle) {
    for (Observer observer : observers) {
        observer.update(name, postTitle);     // polymorphism picks the right update()
    }
}
```

**The heart of the pattern.** The subject loops over its list and calls `update(...)` on each observer. It doesn't know (or care) whether an observer shows a phone notification, counts posts or sends an email. **Polymorphism** decides which `update()` actually runs.

> **বাংলায়:** **Pattern-এর মূল অংশ।** Subject তার তালিকার ওপর loop চালায় আর প্রত্যেক observer-এর `update(...)` কল করে। কোনো observer ফোনে নোটিফিকেশন দেখায়, পোস্ট গোনে নাকি ইমেইল পাঠায়, subject তা জানে না, জানার দরকারও নেই। আসলে কোন `update()` চলবে, সেটা **polymorphism** ঠিক করে।

### 4.6 Step 5: the client wires everything together

```java
ContentCreator rafi = new ContentCreator("Rafi Codes");
rafi.subscribe(new Follower("Nusrat"));
rafi.subscribe(new PostAnalytics());

rafi.publishPost("Java Singleton explained in 5 minutes");   // ONE call, everyone hears
```

Who listens to whom is decided **outside** the subject, in the client. One `publishPost(...)` call reaches every current subscriber.

The flow of one post:

```
Main                 ContentCreator                  Follower(Nusrat)   PostAnalytics
 |  publishPost(t)        |                                |                 |
 |----------------------->|  postCount++                   |                 |
 |                        |  notifyObservers(t)            |                 |
 |                        |------- update(name, t) ------->|                 |
 |                        |                                | prints          |
 |                        |------- update(name, t) ------------------------->|
 |                        |                                |                 | counts
 |<-----------------------|  done                          |                 |
```

> **বাংলায়:** কে কার কথা শুনবে, সেটা subject-এর **বাইরে**, client-এ ঠিক হয়। একটা মাত্র `publishPost(...)` কল বর্তমান সব subscriber-এর কাছে পৌঁছে যায়। ওপরের ছবিতে একটা পোস্টের পুরো যাত্রা দেখানো হয়েছে: `Main` পোস্ট করতে বলে, creator নিজের অবস্থা বদলায় (`postCount++`), তারপর তালিকার প্রত্যেকের `update` একে একে কল করে।

### 4.7 Push vs pull: how does the observer get the data?

There are two ways to hand over the information:

```java
// PUSH (Practice Example 1): the subject sends all the details as parameters
void onTransaction(String accountNo, String type, double amount, double newBalance);

// PULL (Practice Example 2): the subject sends ITSELF; the observer asks for what it needs
void backInStock(ProductStock product);
// inside the observer:  product.getName(), product.getQuantity()
```

| | Push | Pull |
|---|---|---|
| What the subject sends | The data itself | A reference to itself (`this`) |
| Observer's code | Simple: everything is in the parameters | Calls getters on the subject |
| If an observer needs one more detail | Change the interface (and every observer) | Just call another getter |
| One observer watching **many** subjects | Needs an extra parameter to say which one | Easy: the parameter tells you which subject changed |
| Can the observer call back (e.g. unsubscribe)? | Only if it saved the subject elsewhere | Yes: `product.cancel(this)` |

Both are fine. Our `Observer` interface is mostly push (it sends `creatorName` and `postTitle`).

> **বাংলায়:** তথ্য পৌঁছে দেওয়ার দুটি উপায় আছে। **Push** (Practice-এর Example 1): subject সব তথ্য প্যারামিটার হিসেবে পাঠিয়ে দেয়; observer-এর কোড সহজ, কিন্তু নতুন একটা তথ্য লাগলে interface আর সব observer বদলাতে হয়। **Pull** (Example 2): subject নিজেকেই (`this`) পাঠায়, আর observer getter কল করে যা দরকার নিয়ে নেয়; নতুন তথ্য লাগলে শুধু আরেকটা getter কল করলেই হয়, একজন observer অনেকগুলো subject দেখলেও বোঝা যায় কোনটা বদলেছে, আর observer চাইলে subject-কে ফিরতি কল করতে পারে (যেমন `product.cancel(this)`)। দুটোই ঠিক আছে। আমাদের `Observer` interface মূলত push ধরনের (`creatorName` আর `postTitle` পাঠায়)।

### 4.8 Observers as lambdas

If the observer interface has **exactly one** abstract method, it's a **functional interface**, so an observer can be a lambda (you met lambdas in 05-Advanced / 04-Lambdas-and-Streams):

```java
board.subscribe(notice -> System.out.println("  [Student app] " + notice));
```

There's a catch: to **unsubscribe** a lambda later, you must keep a reference to it. Every lambda expression creates a **new** object, so writing the "same" lambda again gives a different object:

```java
NoticeListener websiteBanner = notice -> System.out.println("  [Website banner] " + notice);
board.subscribe(websiteBanner);
...
board.unsubscribe(websiteBanner);   // works: the same object
```

> **বাংলায়:** Observer interface-এ **ঠিক একটা** abstract মেথড থাকলে সেটা **functional interface**, তাই observer হিসেবে একটা lambda দেওয়া যায় (lambda তুমি 05-Advanced / 04-Lambdas-and-Streams-এ শিখেছ)। তবে একটা সমস্যা আছে: পরে lambda-কে **unsubscribe** করতে চাইলে তার রেফারেন্স রেখে দিতে হবে। প্রতিটি lambda expression একটা **নতুন** object তৈরি করে, তাই "একই রকম" lambda আবার লিখলে সেটা আলাদা object হয়, তালিকা থেকে কিছুই বাদ যায় না। তাই lambda-টা একটা ভেরিয়েবলে (যেমন `websiteBanner`) রাখো আর সেই ভেরিয়েবলই `unsubscribe`-এ দাও।

### 4.9 When an observer unsubscribes during a notification

In Practice Example 2, each `WaitingCustomer` wants **one** email only, so inside `backInStock(...)` it calls `product.cancel(this)`. That removes it from the list **while the subject is still looping over that list**. A for-each loop over an `ArrayList` doesn't allow that (you saw this in 05-Advanced / 01-Collections). The fix is to loop over a **copy**:

```java
for (StockSubscriber subscriber : new ArrayList<>(subscribers)) {   // a copy
    subscriber.backInStock(this);
}
```

Removing from the real list doesn't disturb the copy we're walking through. (Section 7 shows what happens without the copy: sometimes a crash, sometimes something worse.)

> **বাংলায়:** Practice-এর Example 2-তে প্রত্যেক `WaitingCustomer` মাত্র **একটা** ইমেইল চায়, তাই `backInStock(...)`-এর ভেতরে সে `product.cancel(this)` কল করে। এতে subject যখন তালিকার ওপর loop চালাচ্ছে, **ঠিক তখনই** তালিকা থেকে একজন বাদ পড়ে যায়। `ArrayList`-এর ওপর for-each loop চলার সময় এটা করা যায় না (05-Advanced / 01-Collections-এ দেখেছ)। সমাধান: তালিকার একটা **কপির** ওপর loop চালাও। আসল তালিকা থেকে বাদ দিলেও কপিটা অক্ষত থাকে। (কপি না করলে কী হয়, section 7-এ দেখো: কখনো ক্র্যাশ, কখনো তার চেয়েও খারাপ কিছু।)

### 4.10 Loose coupling: who knows what

| | Knows | Doesn't know |
|---|---|---|
| Subject (`ContentCreator`) | "I have a list of `Observer`s, and each has `update()`" | Which classes they are, how many there will be, what they do |
| Observer (`Follower`) | What to do when `update()` is called | Who else is listening, or how the subject works inside |
| Client (`Main`) | Who should listen to whom | Nothing extra: it just wires them up |

Because the two sides only meet at the interface, you can add a new kind of observer (an email digest, a backup service) **without changing the subject at all**. This is the **open/closed principle**: open for extension, closed for modification.

> **বাংলায়:** Subject শুধু জানে "আমার কাছে `Observer`-দের একটা তালিকা আছে, আর প্রত্যেকের `update()` আছে"; তারা কোন ক্লাস, কতজন হবে বা কী করবে তা জানে না। Observer জানে `update()` কল হলে কী করতে হবে; আর কে কে শুনছে বা subject ভেতরে কীভাবে কাজ করে তা জানে না। Client শুধু ঠিক করে কে কার কথা শুনবে। দুই পক্ষ যেহেতু শুধু interface-এ এসে মেলে, তাই subject-এ **একটুও হাত না দিয়ে** নতুন ধরনের observer (ইমেইল ডাইজেস্ট, ব্যাকআপ সার্ভিস) যোগ করা যায়। একে বলে **open/closed principle**: নতুন কিছু যোগ করার জন্য খোলা, পুরোনো কোড বদলানোর জন্য বন্ধ।

---

## 5. The code: `Main.java` and the class files, line by line

Open the files next to this README. Here is what the important lines do.

---

**`Observer.java`**

```java
public interface Observer {
    void update(String creatorName, String postTitle);
}
```

One method, two pieces of data: who posted and what. Both are **pushed** to the observer. Since there is only one abstract method, a lambda could also be used as an observer here.

> **বাংলায়:** একটা মেথড, দুটো তথ্য: কে পোস্ট করেছে আর কী পোস্ট করেছে। দুটোই observer-এর কাছে **push** করা হয়। একটাই abstract মেথড থাকায় এখানে observer হিসেবে একটা lambda-ও ব্যবহার করা যেত।

---

**`Subject.java`**

```java
void subscribe(Observer observer);      // start following
void unsubscribe(Observer observer);    // stop following
void notifyObservers(String postTitle); // tell everyone on the list
```

Any class that can be "followed" implements these three methods. The parameter type is always the `Observer` interface.

> **বাংলায়:** যে ক্লাসকে "follow" করা যায়, সে এই তিনটি মেথড implement করে। প্যারামিটারের টাইপ সবসময় `Observer` interface।

---

**`ContentCreator.java`**

```java
private List<Observer> observers = new ArrayList<>();
```

The list of subscribers. Its element type is the **interface**, so it can hold a `Follower`, a `PostAnalytics`, or anything else that implements `Observer`. It's created right here (`= new ArrayList<>()`), so it is never `null`.

> **বাংলায়:** Subscriber-দের তালিকা। এর element-এর টাইপ **interface**, তাই এতে `Follower`, `PostAnalytics` বা `Observer` implement করা যেকোনো কিছু রাখা যায়। তালিকাটা এখানেই তৈরি (`= new ArrayList<>()`), তাই কখনো `null` হয় না।

---

```java
@Override
public void subscribe(Observer observer) {
    if (observers.contains(observer)) {          // pressing "Follow" twice
        System.out.println("  (already subscribed: ignored)");
        return;
    }
    observers.add(observer);
}
```

`contains` checks whether this exact object is already in the list. If Nusrat presses "Follow" twice, she is still added only once, so she won't get double notifications. `return;` leaves the method early.

> **বাংলায়:** `contains` দেখে এই object-টা আগে থেকেই তালিকায় আছে কি না। নুসরাত দুবার "Follow" চাপলেও সে একবারই যোগ হয়, তাই দুবার নোটিফিকেশন পাবে না। `return;` মেথড থেকে আগেভাগেই বের হয়ে যায়।

---

```java
@Override
public void unsubscribe(Observer observer) {
    observers.remove(observer);
}
```

Unfollowing is just removing from the list. If the observer isn't in the list, `remove` does nothing (no error).

> **বাংলায়:** Unfollow মানে শুধু তালিকা থেকে বাদ দেওয়া। Observer তালিকায় না থাকলে `remove` কিছুই করে না (কোনো error-ও দেয় না)।

---

```java
@Override
public void notifyObservers(String postTitle) {
    for (Observer observer : observers) {
        observer.update(name, postTitle);
    }
}
```

**The most important method in this lesson.** For each observer in the list, call `update`. The creator passes its own `name` and the post title. Which `update()` runs (Follower's or PostAnalytics') is decided at runtime by polymorphism.

> **বাংলায়:** **এই পাঠের সবচেয়ে গুরুত্বপূর্ণ মেথড।** তালিকার প্রত্যেক observer-এর জন্য `update` কল করো। Creator নিজের `name` আর পোস্টের শিরোনাম পাঠায়। কোন `update()` চলবে (Follower-এর নাকি PostAnalytics-এর), সেটা রানটাইমে polymorphism ঠিক করে।

---

```java
public void publishPost(String postTitle) {
    postCount++;
    System.out.println(name + " published post #" + postCount + ": \"" + postTitle + "\"");
    notifyObservers(postTitle);
}
```

This is the **state change**: the creator now has one more post. Right after changing, it calls `notifyObservers`. Notice the order: change first, notify second, so observers always see the new state. (`\"` prints a double quote inside a string.)

> **বাংলায়:** এটাই **state change**: creator-এর এখন আরও একটা পোস্ট হলো। বদলানোর ঠিক পরেই সে `notifyObservers` কল করে। ক্রমটা খেয়াল করো: আগে বদলাও, তারপর জানাও; তাহলে observer-রা সবসময় নতুন অবস্থাটাই দেখে। (স্ট্রিংয়ের ভেতরে `\"` লিখলে একটা ডাবল কোটেশন চিহ্ন প্রিন্ট হয়।)

---

**`Follower.java`**

```java
public class Follower implements Observer {
    @Override
    public void update(String creatorName, String postTitle) {
        System.out.println("  [Notification to " + name + "] " + creatorName + " posted: " + postTitle);
    }
}
```

`implements Observer` is what allows a `Follower` to be put in the creator's list. In a real app, `update` would show a phone notification; here it prints a line.

> **বাংলায়:** `implements Observer` লেখার কারণেই একটা `Follower`-কে creator-এর তালিকায় রাখা যায়। আসল অ্যাপে `update` ফোনে নোটিফিকেশন দেখাত; এখানে শুধু একটা লাইন প্রিন্ট করে।

---

**`PostAnalytics.java`**

```java
@Override
public void update(String creatorName, String postTitle) {
    postsRecorded++;
    System.out.println("  [Analytics] recorded post #" + postsRecorded + " by " + creatorName);
}
```

Not a person at all, but the creator treats it exactly like a `Follower`, because it also implements `Observer`. Each observer reacts **in its own way** and keeps its **own state** (`postsRecorded`).

> **বাংলায়:** এটা কোনো মানুষই না, তবু creator একে ঠিক একজন `Follower`-এর মতোই দেখে, কারণ এটাও `Observer` implement করে। প্রত্যেক observer **নিজের মতো করে** সাড়া দেয় আর **নিজের তথ্য** (`postsRecorded`) রাখে।

---

**`Main.java`**

```java
rafi.subscribe(nusrat);
rafi.subscribe(tanvir);
rafi.subscribe(mitu);
rafi.subscribe(analytics);     // not a person, but it is an Observer too
System.out.println("Nusrat presses Follow again...");
rafi.subscribe(nusrat);        // must NOT cause double notifications
```

Four observers join. The fifth call is ignored by the `contains` check, so the count stays 4.

> **বাংলায়:** চারজন observer যোগ দিল। পঞ্চম কলটা `contains` যাচাইয়ের কারণে বাদ পড়ে, তাই সংখ্যা ৪-ই থাকে।

---

```java
rafi.publishPost("Java Singleton explained in 5 minutes");
```

**One line, four reactions.** `Main` doesn't loop over the followers; the subject does that for it.

> **বাংলায়:** **এক লাইন, চারটি প্রতিক্রিয়া।** `Main` নিজে follower-দের ওপর loop চালায় না; কাজটা subject-ই করে দেয়।

---

```java
rafi.unsubscribe(tanvir);
...
rafi.publishPost("Factory pattern with real examples");
```

After Tanvir leaves, the next post reaches only Nusrat, Mitu and the analytics tool. The list changed **while the program was running**, with no code changes.

> **বাংলায়:** তানভীর চলে যাওয়ার পর পরের পোস্ট পৌঁছায় শুধু নুসরাত, মিতু আর analytics টুলের কাছে। তালিকাটা **প্রোগ্রাম চলার মাঝেই** বদলেছে, কোড না বদলেই।

---

```java
System.out.println("Posts recorded by analytics: " + analytics.getPostsRecorded());
```

We kept a reference (`analytics`) to the observer, so we can ask it for its own data at the end. It counted 2 posts because it was subscribed for both.

> **বাংলায়:** Observer-টার রেফারেন্স (`analytics`) রেখে দিয়েছিলাম, তাই শেষে তার নিজের তথ্য জিজ্ঞেস করা গেল। দুটো পোস্টের সময়ই সে subscribe করা ছিল, তাই ২টা গুনেছে।

---

### `Practice.java` highlights

**Example 1 (banking, push style).** `MonitoredAccount` calls `notifyListeners(...)` from inside `deposit` and `withdraw`. It's `private`: only the account itself decides when to notify. Two very different listeners watch it:

```java
// FraudDetector: reacts ONLY to big withdrawals
if (type.equals("WITHDRAW") && amount >= LIMIT) { ... }
```

The subject reports **everything**; each observer **filters** for itself. The account doesn't need an `if` for fraud checks.

**Example 2 (e-commerce, pull style).** `ProductStock.restock(...)` notifies only when the product goes from 0 to "in stock", and loops over a **copy** of the list because each `WaitingCustomer` calls `product.cancel(this)` (see 4.9).

**Example 3 (notice board, lambdas).** `NoticeListener` is a `@FunctionalInterface`, so each channel is a lambda. The guardian channel filters for the word "exam"; the website banner is stored in a variable so it can be unsubscribed later (see 4.8).

> **বাংলায়:** **Example 1 (ব্যাংকিং, push):** `MonitoredAccount` তার `deposit` আর `withdraw`-এর ভেতর থেকে `notifyListeners(...)` কল করে; মেথডটা `private`, কারণ কখন জানাতে হবে তা শুধু অ্যাকাউন্ট নিজেই ঠিক করবে। দুটি একদম আলাদা listener একে দেখে: SMS সার্ভিস সব লেনদেনে সাড়া দেয়, আর `FraudDetector` শুধু বড় উত্তোলনে। Subject **সবকিছু** জানায়, প্রত্যেক observer **নিজে বেছে নেয়** কোনটায় সাড়া দেবে। **Example 2 (ই-কমার্স, pull):** `ProductStock.restock(...)` শুধু তখনই জানায় যখন পণ্য ০ থেকে স্টকে ফেরে, আর তালিকার **কপির** ওপর loop চালায়, কারণ প্রত্যেক `WaitingCustomer` নিজেই `product.cancel(this)` কল করে (4.9 দেখো)। **Example 3 (নোটিশ বোর্ড, lambda):** `NoticeListener` একটা `@FunctionalInterface`, তাই প্রতিটি চ্যানেল একটা lambda। অভিভাবকের চ্যানেল শুধু "exam" শব্দওয়ালা নোটিশ নেয়; আর ওয়েবসাইট ব্যানারটা একটা ভেরিয়েবলে রাখা, যাতে পরে unsubscribe করা যায় (4.8 দেখো)।

---

## 6. Expected output

**`java Main.java`**

```
=== STEP 1: Create the creator and the observers ===
Subscribers: 0

=== STEP 2: Followers subscribe ===
Nusrat presses Follow again...
  (already subscribed: ignored)
Subscribers: 4

=== STEP 3: Rafi posts ===
Rafi Codes published post #1: "Java Singleton explained in 5 minutes"
  [Notification to Nusrat] Rafi Codes posted: Java Singleton explained in 5 minutes
  [Notification to Tanvir] Rafi Codes posted: Java Singleton explained in 5 minutes
  [Notification to Mitu] Rafi Codes posted: Java Singleton explained in 5 minutes
  [Analytics] recorded post #1 by Rafi Codes

=== STEP 4: Tanvir unfollows ===
Subscribers: 3

=== STEP 5: Rafi posts again ===
Rafi Codes published post #2: "Factory pattern with real examples"
  [Notification to Nusrat] Rafi Codes posted: Factory pattern with real examples
  [Notification to Mitu] Rafi Codes posted: Factory pattern with real examples
  [Analytics] recorded post #2 by Rafi Codes

=== STEP 6: Analytics report ===
Posts recorded by analytics: 2
```

Observers are notified **in the order they subscribed**, because the subject walks through its `ArrayList` from the start. After STEP 4, Tanvir's line is missing from the second post.

> **বাংলায়:** Observer-রা **যে ক্রমে subscribe করেছিল, সেই ক্রমেই** খবর পায়, কারণ subject তার `ArrayList` শুরু থেকে একে একে দেখে। STEP 4-এর পর দ্বিতীয় পোস্টে তানভীরের লাইনটা আর নেই।

**`java Practice.java`**

```
=== Example 1: Bank Account Alerts ===
DEPOSIT 25000.00 -> balance 75000.00
  [SMS to 01711-000111] A/C 1001-2345: DEPOSIT of 25000.00 Tk. Balance: 75000.00 Tk
WITHDRAW 3000.00 -> balance 72000.00
  [SMS to 01711-000111] A/C 1001-2345: WITHDRAW of 3000.00 Tk. Balance: 72000.00 Tk
WITHDRAW 60000.00 -> balance 12000.00
  [SMS to 01711-000111] A/C 1001-2345: WITHDRAW of 60000.00 Tk. Balance: 12000.00 Tk
  [Fraud check] Large withdrawal of 60000.00 Tk from A/C 1001-2345 flagged for review

=== Example 2: Back-in-Stock Alerts ===
Waiting for Wireless Earbuds: 2
Wireless Earbuds restocked: 20 in stock
  Email to Nusrat: "Wireless Earbuds" is back (20 left). Buy now!
  Email to Mitu: "Wireless Earbuds" is back (20 left). Buy now!
Waiting after the alerts: 0

=== Example 3: Notice Board with Lambda Observers ===
NOTICE: Mid-term exam routine published for CSE-2nd year
  [Student app] Mid-term exam routine published for CSE-2nd year
  [Guardian SMS] Mid-term exam routine published for CSE-2nd year
  [Website banner] Mid-term exam routine published for CSE-2nd year
NOTICE: Campus will remain closed on Friday
  [Student app] Campus will remain closed on Friday
  [Website banner] Campus will remain closed on Friday
NOTICE: Final exam form fill-up deadline: 20 December
  [Student app] Final exam form fill-up deadline: 20 December
  [Guardian SMS] Final exam form fill-up deadline: 20 December
```

In Example 1, the fraud detector stays silent for the first two transactions. In Example 2, Rafi cancelled before the restock, and after the alerts the waiting list is empty because each customer removed itself. In Example 3, the guardian SMS skips the "campus closed" notice (no "exam" in it), and the website banner is missing from the last notice because it was unsubscribed.

> **বাংলায়:** Example 1-এ প্রথম দুটি লেনদেনে fraud detector চুপ থাকে। Example 2-তে রাফি রিস্টকের আগেই বাতিল করেছিল, আর অ্যালার্টের পর অপেক্ষার তালিকা খালি, কারণ প্রত্যেক কাস্টমার নিজেকে নিজেই বাদ দিয়েছে। Example 3-এ "campus closed" নোটিশে "exam" শব্দ নেই, তাই অভিভাবকের SMS যায়নি; আর শেষ নোটিশে ওয়েবসাইট ব্যানার নেই, কারণ সেটা unsubscribe করা হয়েছিল।

---

## 7. Common mistakes and how to fix them

These are the **real** messages printed by the Java compiler or the JVM (OpenJDK 25).

| # | Mistake | What you see | Fix |
|---|---|---|---|
| 1 | An observer unsubscribes itself inside `update()` while the subject loops over the **real** list | Sometimes: `Exception in thread "main" java.util.ConcurrentModificationException` … `at ContentCreator.notifyObservers(ContentCreator.java:41)`. Sometimes (if it was second-to-last in the list): **no error at all**, but the next observer is **silently skipped** | Loop over a copy: `for (Observer o : new ArrayList<>(observers))` |
| 2 | The list is declared but never created: `private List<Observer> observers;` | `Exception in thread "main" java.lang.NullPointerException: Cannot invoke "java.util.List.contains(Object)" because "this.observers" is null` | `private List<Observer> observers = new ArrayList<>();` |
| 3 | Subscribing `null` (e.g. `Follower nusrat = null;` then `subscribe(nusrat)`) | Nothing at first; later, at the next post: `java.lang.NullPointerException: Cannot invoke "Observer.update(String, String)" because "<local3>" is null` (`<local3>` is the loop variable) | Reject `null` in `subscribe`: `if (observer == null) return;` or `Objects.requireNonNull(observer);` |
| 4 | The class has an `update` method but forgot `implements Observer` | `incompatible types: Teacher cannot be converted to Observer` (with `java Main.java`: `method subscribe in class ContentCreator cannot be applied to given types; … reason: argument mismatch; Teacher cannot be converted to Observer`) | Add `implements Observer` to the class |
| 5 | Wrong `update` signature: `update(String postTitle)` | `Teacher is not abstract and does not override abstract method update(String,String) in Observer` and `method does not override or implement a method from a supertype` | Copy the exact signature from the interface; always write `@Override` |
| 6 | VS Code auto-adds `import java.util.Observer;` | `Teacher is not abstract and does not override abstract method update(Observable,Object) in Observer` and `warning: [deprecation] Observer in java.util has been deprecated` | Delete the import. You want **this folder's** `Observer`, not the old one in `java.util` |
| 7 | No `contains` check in `subscribe`, and a user presses "Follow" twice | No error! That user gets **every notification twice** | Check `if (observers.contains(observer)) return;` before adding |
| 8 | Unsubscribing a lambda by writing it again: `board.unsubscribe(n -> System.out.println(n));` | No error! The original lambda **stays subscribed** | Store the lambda in a variable and pass that same variable to `unsubscribe` |
| 9 | Changing the state but forgetting to call `notifyObservers()` | No error! Nobody hears about the change | Call `notifyObservers(...)` right after every state change (and only after) |
| 10 | An observer makes the **same subject** fire again inside `update()` (e.g. an auto-reposter that calls `publishPost`) | `Rafi Codes published post #2: "Repost: Observer pattern"`, `#3: "Repost: Repost: …"`, … then `Exception in thread "main" java.lang.StackOverflowError` | Observers should react, not trigger the same event again. If they must, add a guard so it can't loop forever |
| 11 | One observer throws an exception | `Exception in thread "main" java.lang.IllegalStateException: SMS server is down` … the observers **after** it are never notified | Catch the exception **inside** the loop, around each `update(...)` call, so one broken observer can't stop the others |
| 12 | Forgetting to unsubscribe an object you no longer use | No error! It keeps receiving updates, and it can't be garbage-collected because the subject's list still points to it (a **memory leak**) | Call `unsubscribe(...)` when an observer is finished |

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: (১) Subject যখন **আসল** তালিকার ওপর loop চালাচ্ছে, তখন কোনো observer `update()`-এর ভেতরে নিজেকে unsubscribe করলে কখনো `ConcurrentModificationException` আসে, আর কখনো (সে যদি তালিকার শেষের আগেরটা হয়) **কোনো error ছাড়াই** পরের observer চুপচাপ বাদ পড়ে যায়, যা আরও বিপজ্জনক; সমাধান হলো তালিকার কপির ওপর loop চালানো। (২) তালিকা ঘোষণা করা হয়েছে কিন্তু `new ArrayList<>()` দিয়ে তৈরি করা হয়নি, ফলে `NullPointerException`। (৩) `null` subscribe করলে তখনই কিছু হয় না, কিন্তু পরের পোস্টে `NullPointerException` আসে (`<local3>` মানে loop-এর ভেরিয়েবলটা); `subscribe`-এ `null` বাতিল করো। (৪) ক্লাসে `update` মেথড আছে কিন্তু `implements Observer` লেখা হয়নি। (৫) `update`-এর signature ভুল; interface থেকে হুবহু কপি করো আর `@Override` লেখো। (৬) VS Code নিজে থেকে `import java.util.Observer;` যোগ করে দিলে Java পুরোনো, deprecated `java.util.Observer` ধরে নেয়, যার মেথড `update(Observable, Object)`; import-টা মুছে দাও। (৭) `contains` যাচাই না থাকলে দুবার Follow চাপা ইউজার প্রতিটি নোটিফিকেশন দুবার পায়। (৮) Lambda আবার লিখে unsubscribe করলে কিছুই বাদ যায় না, কারণ সেটা নতুন object। (৯) অবস্থা বদলে `notifyObservers()` কল করতে ভুলে গেলে কেউ খবর পায় না। (১০) কোনো observer `update()`-এর ভেতরে একই subject-কে আবার ঘটনা ঘটাতে বললে (যেমন auto-repost) অসীম চক্র তৈরি হয়ে `StackOverflowError`। (১১) একজন observer exception ছুড়লে তার পরের কেউ আর খবর পায় না; loop-এর ভেতরে প্রতিটি `update(...)`-কে try/catch দিয়ে ঘিরে রাখো। (১২) কাজ শেষ হওয়া observer-কে unsubscribe না করলে সে অকারণে খবর পেতেই থাকে, আর subject-এর তালিকা তাকে ধরে রাখায় মেমরি থেকেও মুছে যায় না (**memory leak**)।

---

## 8. Comparing similar ideas

### Observer vs polling

| | Polling ("Any news? Any news?") | Observer ("I'll tell you") |
|---|---|---|
| Who starts the conversation? | The interested object, again and again | The subject, only when something changes |
| Wasted work | Lots: most checks find nothing | None: a call happens only when there's news |
| How fast is the news? | Late: up to one checking interval | Immediately |
| Who must know whom? | Every observer must know the subject | The subject only knows the interface |
| Best when | The source can't send notifications (e.g. checking a website you don't control) | You control the subject and changes are occasional |

> **বাংলায়:** **Polling**-এ আগ্রহী object বারবার জিজ্ঞেস করে "খবর আছে?"; বেশিরভাগ সময় উত্তর "না", তাই অপচয় হয়, আর খবর আসে দেরিতে। **Observer**-এ subject নিজেই জানায়, শুধু যখন কিছু বদলায়; কোনো অপচয় নেই, খবর আসে সাথে সাথে। তবে উৎসটা যদি তোমার নিয়ন্ত্রণে না থাকে আর নিজে থেকে খবর পাঠাতে না পারে (যেমন অন্য কারো ওয়েবসাইট), তখন polling ছাড়া উপায় থাকে না।

### A list of observers vs hard-coded calls

| | Hard-coded calls (section 1) | Observer |
|---|---|---|
| The subject's code mentions | Every concrete class and its method name | Only the `Observer` interface |
| Follow / unfollow while running | Impossible | `subscribe` / `unsubscribe` |
| Adding a new reaction | Edit and re-test the subject | Write a new observer class (or lambda) and subscribe it |
| Order of reactions | Fixed in the code, easy to see | Order of subscription |
| Easy to follow when reading the code | Yes: every call is right there | Harder: you must check who subscribed |
| Best when | One or two receivers that will never change | Many receivers, or receivers that change |

> **বাংলায়:** সরাসরি কল লিখলে subject-এর কোডে প্রত্যেকটা ক্লাস আর তাদের মেথডের নাম থাকে, চলার সময় follow/unfollow করা যায় না, আর নতুন প্রতিক্রিয়া যোগ করতে subject এডিট করতে হয়; তবে কোড পড়ে সহজেই বোঝা যায় কী কী ঘটবে। Observer-এ subject শুধু interface চেনে, চলার সময়েই follow/unfollow করা যায়, নতুন প্রতিক্রিয়া মানে নতুন observer; কিন্তু কে কে শুনছে তা বুঝতে subscribe-এর জায়গাগুলো খুঁজতে হয়। মাত্র এক-দুইজন গ্রহীতা থাকলে, যারা কখনো বদলাবে না, সরাসরি কলই পরিষ্কার।

### Observer vs Strategy

Both patterns use an **interface** and **composition** (one object holds another through an interface), so they look similar on paper. Their purpose is different:

| | Strategy | Observer |
|---|---|---|
| Question it answers | "**How** should I do this task?" | "**Who** needs to know that something happened?" |
| How many plugged-in objects? | Exactly **one** at a time | **Zero, one or many** at once |
| Direction | The context **asks** the strategy to do work, and uses the result | The subject **tells** the observers; it doesn't wait for an answer |
| Return value | Usually returns something (`calculateDiscount` returns a `double`) | Usually `void` |
| Example | `cart.setDiscountStrategy(new EidSaleDiscount())` | `rafi.subscribe(new Follower("Nusrat"))` |

> **বাংলায়:** দুটো pattern-ই **interface** আর **composition** ব্যবহার করে, তাই কাগজে দেখতে একই রকম লাগে, কিন্তু উদ্দেশ্য আলাদা। **Strategy** উত্তর দেয় "কাজটা **কীভাবে** করব?"; এক সময়ে ঠিক **একটা** strategy লাগানো থাকে, context তাকে কাজ করতে বলে আর ফলাফল ব্যবহার করে (যেমন `calculateDiscount` একটা `double` ফেরত দেয়)। **Observer** উত্তর দেয় "কিছু ঘটেছে, **কাদের** জানাতে হবে?"; একসাথে **শূন্য, এক বা অনেক** observer থাকতে পারে, subject শুধু জানিয়ে দেয়, উত্তরের অপেক্ষা করে না (মেথড সাধারণত `void`)।

### Your own interface vs `java.util.Observer` vs Java's listeners

- **`java.util.Observer` and `java.util.Observable`** were Java's original built-in version of this pattern. They have been **deprecated since Java 9**: `Observable` is a class (so your subject must extend it and can't extend anything else), and `update(Observable, Object)` passes data as a plain `Object` that must be cast. That's why we write our **own** small interfaces, exactly as this folder does. (It's also why mistake 6 in section 7 happens.)
- **Listeners everywhere.** Java's GUI libraries are built on this pattern. In Swing, `button.addActionListener(e -> System.out.println("Clicked!"));` subscribes an observer (an `ActionListener`) to a subject (the button); every click calls it. JavaFX, Android's `setOnClickListener`, and JavaScript's `addEventListener` are the same idea.
- **The `java.beans` package** (for example `PropertyChangeListener`) is what the Java documentation points to instead of the deprecated classes, if you want a ready-made, general-purpose version.

> **বাংলায়:** **`java.util.Observer` আর `java.util.Observable`** ছিল এই pattern-এর জন্য Java-র পুরোনো built-in সংস্করণ; **Java 9 থেকে এগুলো deprecated**। কারণ `Observable` একটা ক্লাস (তাই তোমার subject-কে এটা extend করতে হতো, অন্য কিছু extend করা যেত না), আর `update(Observable, Object)` তথ্য পাঠায় সাধারণ `Object` হিসেবে, যেটা cast করতে হয়। এজন্যই আমরা এই ফোল্ডারের মতো **নিজেদের** ছোট interface লিখি (আর এজন্যই section 7-এর ৬ নম্বর ভুলটা ঘটে)। **Listener সবখানে:** Java-র GUI লাইব্রেরিগুলো এই pattern দিয়েই তৈরি। Swing-এ `button.addActionListener(e -> ...)` আসলে বাটন (subject)-এ একটা observer (`ActionListener`) subscribe করায়; প্রতিটি ক্লিকে সেটা কল হয়। JavaFX, Android-এর `setOnClickListener`, আর JavaScript-এর `addEventListener`-ও একই ধারণা। তৈরি করা সাধারণ সমাধান চাইলে Java-র ডকুমেন্টেশন deprecated ক্লাসগুলোর বদলে **`java.beans`** প্যাকেজ (যেমন `PropertyChangeListener`) ব্যবহারের পরামর্শ দেয়।

---

## 9. When to use it / when NOT to use it

**Use Observer when:**

- **One change must reach many objects**: a new post (followers), a transaction (SMS, fraud check, statement), a restock (waiting customers), a new notice (student app, guardians, website).
- The set of interested objects **changes while the program runs** (people follow, unfollow, turn alerts on and off).
- You want to add new reactions **without editing** the object that changes.
- You're handling **events**: button clicks, key presses, messages arriving, timers.

**Do NOT use Observer when:**

- There is exactly **one** receiver that will never change. A direct method call is clearer.
- The reactions must happen in a **strict order** or depend on each other's results. Observers shouldn't rely on the order of the list.
- You need an **answer back** from the receiver. Observer is "tell", not "ask" (that's more like Strategy, or a plain method call).
- Observers start triggering more notifications that trigger more notifications. The chain becomes very hard to follow and debug (see mistake 10).

> **বাংলায়:** **কখন Observer ব্যবহার করবে:** **একটা পরিবর্তনের খবর অনেকগুলো object-এর কাছে** পৌঁছাতে হলে (নতুন পোস্ট হলে follower-রা; লেনদেন হলে SMS, fraud চেক, স্টেটমেন্ট; রিস্টক হলে অপেক্ষায় থাকা কাস্টমার; নতুন নোটিশ হলে স্টুডেন্ট অ্যাপ, অভিভাবক, ওয়েবসাইট); আগ্রহীদের তালিকা যদি **প্রোগ্রাম চলার সময় বদলায়**; যে object বদলায় তাকে **এডিট না করে** নতুন প্রতিক্রিয়া যোগ করতে চাইলে; আর **event** সামলাতে (বাটন ক্লিক, কি-প্রেস, মেসেজ আসা)। **কখন ব্যবহার করবে না:** গ্রহীতা মাত্র **একজন** আর কখনো বদলাবে না, তখন সরাসরি মেথড কলই পরিষ্কার; প্রতিক্রিয়াগুলো **নির্দিষ্ট ক্রমে** হতে হলে বা একটা আরেকটার ফলাফলের ওপর নির্ভর করলে; গ্রহীতার কাছ থেকে **উত্তর ফেরত** লাগলে (Observer মানে "জানানো", "জিজ্ঞেস করা" না); আর observer-রা যদি আরও নোটিফিকেশন ঘটাতে থাকে, যেগুলো আবার আরও নোটিফিকেশন ঘটায়, তখন পুরো চক্রটা বোঝা আর ডিবাগ করা খুব কঠিন হয়ে যায় (১০ নম্বর ভুল দেখো)।

---

## 10. How to run

**In the terminal.** The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/06-Design-Patterns/04-Observer"

java Main.java        # runs the main example
java Practice.java    # runs the practice examples
```

Since Java 22, `java Main.java` automatically compiles the other files it uses (`ContentCreator.java`, `Observer.java`, …) from the same folder. The classic `javac *.java` then `java Main` also works, but leaves `.class` files behind.

**In VS Code:** open `Main.java` (or `Practice.java`) and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই পুরো পথ কোটেশনের ভেতরে লেখো। Java 22 থেকে `java Main.java` একই ফোল্ডারের দরকারি ফাইলগুলো (`ContentCreator.java`, `Observer.java` …) নিজেই কম্পাইল করে নেয়। পুরোনো নিয়মে `javac *.java` তারপর `java Main` চালালেও হবে, তবে ফোল্ডারে `.class` ফাইল থেকে যাবে। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে।

---

## 11. Quick revision notes

- **Observer** = a **one-to-many** relationship: when the **subject** changes, every subscribed **observer** is notified automatically.
- Also called **publish–subscribe** or the **listener** pattern.
- Participants: **Subject** (interface), **concrete subject**, **Observer** (interface), **concrete observers**, the **client**.
- The subject keeps a `List<Observer>`: the element type is the **interface**, never a concrete class.
- `subscribe` = add to the list (check `contains` first); `unsubscribe` = remove from the list.
- Change the state **first**, then call `notifyObservers()`, which calls `update(...)` on each observer.
- **Push** = send the data as parameters; **pull** = send the subject (`this`) and let observers call getters.
- An observer interface with one abstract method is a **functional interface**: lambdas work. Keep a reference if you'll unsubscribe it.
- If observers may unsubscribe during a notification, loop over a **copy** of the list.
- `java.util.Observer`/`Observable` are **deprecated**: write your own interface.
- Strategy = **one** object that does the work for you; Observer = **many** objects that hear about a change.

> **বাংলায়:** **Observer** মানে **এক-থেকে-অনেক** সম্পর্ক: **subject** বদলালে subscribe করা প্রত্যেক **observer** স্বয়ংক্রিয়ভাবে খবর পায়; একে publish–subscribe বা listener pattern-ও বলে। অংশ পাঁচটি: Subject interface, concrete subject, Observer interface, concrete observers আর client। Subject একটা `List<Observer>` রাখে, যার টাইপ সবসময় interface। `subscribe` মানে তালিকায় যোগ (আগে `contains` দেখে নাও), `unsubscribe` মানে তালিকা থেকে বাদ। আগে অবস্থা বদলাও, তারপর `notifyObservers()` কল করো, যেটা প্রত্যেকের `update(...)` কল করে। **Push** মানে তথ্য প্যারামিটারে পাঠানো, **pull** মানে subject নিজেকে (`this`) পাঠায় আর observer getter কল করে। একটা abstract মেথডওয়ালা observer interface হলো functional interface, তাই lambda চলে; পরে unsubscribe করতে চাইলে রেফারেন্স রেখে দাও। Notification চলার সময় observer নিজেকে বাদ দিতে পারলে তালিকার **কপির** ওপর loop চালাও। `java.util.Observer`/`Observable` deprecated, তাই নিজের interface লেখো। মনে রেখো: Strategy হলো **একটা** object যে তোমার হয়ে কাজ করে; Observer হলো **অনেকগুলো** object যারা পরিবর্তনের খবর পায়।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with section 6.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've tried, then tell me when you're done and I'll review your code.
4. This is the **last design pattern** in the roadmap. After you finish these exercises, the next stage is **07-Projects / 01-Bank-Management-System**: a complete program that combines classes, inheritance, abstraction, interfaces, exceptions and collections. (Once you've built it, try adding a `BalanceListener` like Practice Example 1 to it, so the bank can send SMS alerts.)

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট section 6-এর সাথে মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। নিজে চেষ্টা করার পরেই কেবল **`Solutions.md`** দেখো, তারপর আমাকে জানাও, আমি তোমার কোড রিভিউ করব। এটাই রোডম্যাপের **শেষ design pattern**। এই অনুশীলনীগুলো শেষ করার পর পরের ধাপ **07-Projects / 01-Bank-Management-System**: একটা পূর্ণাঙ্গ প্রোগ্রাম, যেখানে ক্লাস, inheritance, abstraction, interface, exception আর collection সব একসাথে কাজে লাগবে। (প্রজেক্টটা বানানো হয়ে গেলে Practice-এর Example 1-এর মতো একটা `BalanceListener` যোগ করে দেখো, যাতে ব্যাংক SMS অ্যালার্ট পাঠাতে পারে।)
