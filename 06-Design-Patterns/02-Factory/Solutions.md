# 02 · Factory: Solutions

⚠️ **Spoiler warning.** Complete solutions are below. Attempt each exercise on your own first, and open a solution only after you've tried (or when you want to compare). Struggling with a problem first is where most of the learning happens.

> **বাংলায়:** ⚠️ **সাবধান!** নিচে সম্পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো; চেষ্টা করার পরে (বা নিজের উত্তর মিলিয়ে দেখতে চাইলে) তবেই সমাধান দেখো। নিজে চেষ্টা করে আটকে যাওয়ার সময়ই সবচেয়ে বেশি শেখা হয়।

**About these files:** each solution is **one file** (`Exercise1.java` … `Exercise5.java`). The interfaces and helper classes are written in the same file **without** `public`, and their names don't clash with any other file in this folder, so you can run each one with `java ExerciseN.java`. In a real project, each class would go in its own file.

> **বাংলায়:** প্রতিটি সমাধান **একটি ফাইলেই** লেখা। Interface আর সহায়ক ক্লাসগুলো একই ফাইলে `public` ছাড়া লেখা হয়েছে, আর এদের নাম এই ফোল্ডারের অন্য কোনো ফাইলের সাথে মেলে না, তাই `java ExerciseN.java` দিয়ে সরাসরি রান করা যাবে। আসল প্রজেক্টে অবশ্য প্রতিটি ক্লাস আলাদা ফাইলে রাখা হয়।

---

## Exercise 1: Ride-Sharing Fares ⭐

```java
// Exercise 1: Ride-sharing fares with a simple factory
public class Exercise1 {
    public static void main(String[] args) {
        double distanceKm = 8.0;
        String[] requests = {"BIKE", "car", "Cng"};

        for (String request : requests) {
            Ride ride = RideFactory.create(request);   // no "new BikeRide()" here
            System.out.println(ride.name() + " for " + distanceKm + " km: "
                    + String.format("%.2f", ride.fare(distanceKm)) + " Tk");
        }

        try {
            RideFactory.create("BUS");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// The product interface
interface Ride {
    String name();
    double fare(double km);
}

// Concrete products
class BikeRide implements Ride {
    public String name() { return "Bike"; }
    public double fare(double km) { return 20 + 12 * km; }
}

class CarRide implements Ride {
    public String name() { return "Car"; }
    public double fare(double km) { return 50 + 25 * km; }
}

class CngRide implements Ride {
    public String name() { return "CNG"; }
    public double fare(double km) { return 30 + 18 * km; }
}

// The factory: the only place that knows the concrete classes
class RideFactory {
    private RideFactory() {
    }

    public static Ride create(String type) {
        return switch (type.trim().toUpperCase()) {
            case "BIKE" -> new BikeRide();
            case "CAR"  -> new CarRide();
            case "CNG"  -> new CngRide();
            default     -> throw new IllegalArgumentException("Unknown ride type: " + type);
        };
    }
}
```

**Output**

```
Bike for 8.0 km: 116.00 Tk
Car for 8.0 km: 250.00 Tk
CNG for 8.0 km: 174.00 Tk
Error: Unknown ride type: BUS
```

**Explanation.** `Ride` is the product interface, the three classes are the concrete products, and `RideFactory` is the only place that writes `new`. `main` works only with the `Ride` type, so the same two lines print three different fares (polymorphism). Because the factory does `type.trim().toUpperCase()`, `"car"` and `"Cng"` work, and the `default` case turns `"BUS"` into a clear exception instead of a `null`.

> **বাংলায়:** `Ride` হলো product interface, তিনটি ক্লাস concrete product, আর `new` লেখা হয়েছে শুধু `RideFactory`-তে। `main` শুধু `Ride` টাইপ চেনে, তাই একই দুই লাইন তিনটি আলাদা ভাড়া প্রিন্ট করে (polymorphism)। Factory-তে `type.trim().toUpperCase()` থাকায় `"car"` বা `"Cng"` কাজ করে, আর `default` case `"BUS"`-এর জন্য `null` না দিয়ে স্পষ্ট exception ছোড়ে।

---

## Exercise 2: Find and Fix the Bugs ⭐

```java
// Exercise 2: Find and fix the bugs (fixed version). main() is unchanged.
public class Exercise2 {
    public static void main(String[] args) {
        Document report = DocumentFactory.create("pdf");
        report.open("CSE-101-Report");
        Document notes = DocumentFactory.create("WORD");
        notes.open("Lecture-Notes");
        Document sheet = DocumentFactory.create("EXCEL");
        sheet.open("Marks-Sheet");

        try {
            Document archive = DocumentFactory.create("ZIP");
            archive.open("Old-Files");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

interface Document {
    void open(String fileName);
}

class PdfDocument implements Document {
    public void open(String fileName) {
        System.out.println("Opening " + fileName + ".pdf in the PDF viewer");
    }
}

class WordDocument implements Document {
    public void open(String fileName) {
        System.out.println("Opening " + fileName + ".docx in the word processor");
    }
}

class SpreadsheetDocument implements Document {
    public void open(String fileName) {          // FIX 1: was show(), so open() was never implemented
        System.out.println("Opening " + fileName + ".xlsx in the spreadsheet app");
    }
}

class DocumentFactory {
    public static Document create(String type) {          // FIX 2: was not static
        String cleanType = type.trim().toUpperCase();       // FIX 3: "pdf" must work too
        if (cleanType.equals("PDF")) {                      // FIX 4: == compares objects, use equals()
            return new PdfDocument();
        } else if (cleanType.equals("WORD")) {
            return new WordDocument();
        } else if (cleanType.equals("EXCEL")) {
            return new SpreadsheetDocument();
        }
        // FIX 5: was "return null", which crashed later with a NullPointerException
        throw new IllegalArgumentException("Unknown document type: " + type);
    }
}
```

**Output**

```
Opening CSE-101-Report.pdf in the PDF viewer
Opening Lecture-Notes.docx in the word processor
Opening Marks-Sheet.xlsx in the spreadsheet app
Error: Unknown document type: ZIP
```

**Explanation.** The five bugs:

1. `SpreadsheetDocument` had `show()` instead of `open()`, so it didn't fulfil the interface: `SpreadsheetDocument is not abstract and does not override abstract method open(String) in Document`.
2. `create()` was not `static`: `non-static method create(String) cannot be referenced from a static context`.
3. `"pdf"` (lowercase) never matched `"PDF"`. The factory must clean the input with `trim().toUpperCase()`.
4. `==` compares **objects**, not text. It happened to work for `"WORD"` (both literals are the same object), but `"pdf".toUpperCase()` creates a **new** `String`, so `==` was `false`. This bug only appeared after fixing bug 3. Use `.equals()`.
5. `return null` made `report.open(...)` crash with `Cannot invoke "Document.open(String)" because "<local1>" is null`. Throwing `IllegalArgumentException` gives a clear message and lets `main` catch it for `"ZIP"`.

> **বাংলায়:** পাঁচটি ভুল: (১) `SpreadsheetDocument`-এ `open()`-এর বদলে `show()` ছিল, তাই interface-এর শর্ত পূরণ হয়নি; (২) `create()` `static` ছিল না; (৩) ছোট হাতের `"pdf"` কখনো `"PDF"`-এর সাথে মিলত না, তাই `trim().toUpperCase()` দিয়ে ইনপুট পরিষ্কার করতে হবে; (৪) `==` লেখা না, **object** তুলনা করে; `"WORD"`-এর বেলায় কাকতালীয়ভাবে কাজ করেছিল (দুটো literal একই object), কিন্তু `"pdf".toUpperCase()` একটা **নতুন** `String` বানায়, তাই `==` হয় `false`; এই ভুলটা ৩ নম্বর ঠিক করার পরেই ধরা পড়ে, সমাধান `.equals()`; (৫) `return null`-এর কারণে `report.open(...)` লাইনে `NullPointerException` হচ্ছিল; exception ছুড়লে স্পষ্ট মেসেজ পাওয়া যায় আর `"ZIP"`-এর বেলায় `main` সেটা ধরতে পারে।

---

## Exercise 3: Refactor the Shipping Options ⭐⭐

```java
// Exercise 3: Refactor the shipping if/else chains into a factory
//
// Adding SAME_DAY:
//   New code : 2 places -> one new class (SameDayShipping) + one new case in ShippingFactory.
//              (Plus adding "SAME_DAY" to the array, which is just test data.)
//   Old code : 2 if/else chains to edit (cost AND time), and in a real shop every
//              other page with its own copy too. Forgetting one gives "-1" or "unknown".
public class Exercise3 {
    public static void main(String[] args) {
        String[] orderTypes = {"STANDARD", "EXPRESS", "PICKUP", "SAME_DAY"};
        double weightKg = 3.0;

        // ONE loop, no if/else: each option knows its own cost and time
        for (String type : orderTypes) {
            ShippingOption option = ShippingFactory.create(type);
            System.out.println(type + " costs " + option.cost(weightKg) + " Tk (" + option.deliveryTime() + ")");
        }
    }
}

interface ShippingOption {
    double cost(double weightKg);
    String deliveryTime();
}

class StandardShipping implements ShippingOption {
    public double cost(double weightKg) { return 60 + weightKg * 10; }
    public String deliveryTime() { return "3-5 days"; }
}

class ExpressShipping implements ShippingOption {
    public double cost(double weightKg) { return 120 + weightKg * 20; }
    public String deliveryTime() { return "1 day"; }
}

class StorePickup implements ShippingOption {
    public double cost(double weightKg) { return 0; }
    public String deliveryTime() { return "Ready in 2 hours"; }
}

// The new option: ONE new class + ONE new line in the factory
class SameDayShipping implements ShippingOption {
    public double cost(double weightKg) { return 150 + weightKg * 25; }
    public String deliveryTime() { return "Today by 9 PM"; }
}

class ShippingFactory {
    private ShippingFactory() {
    }

    public static ShippingOption create(String type) {
        return switch (type.trim().toUpperCase()) {
            case "STANDARD" -> new StandardShipping();
            case "EXPRESS"  -> new ExpressShipping();
            case "PICKUP"   -> new StorePickup();
            case "SAME_DAY" -> new SameDayShipping();
            default         -> throw new IllegalArgumentException("Unknown shipping type: " + type);
        };
    }
}
```

**Output**

```
STANDARD costs 90.0 Tk (3-5 days)
EXPRESS costs 180.0 Tk (1 day)
PICKUP costs 0.0 Tk (Ready in 2 hours)
SAME_DAY costs 225.0 Tk (Today by 9 PM)
```

**Explanation.** Each option's two rules (cost and delivery time) now live **together** in one class, instead of being split across two `if/else` chains. `main` shrank to one loop with no decisions at all. Adding `SAME_DAY` needed one new class and one new `case`; nothing else changed. In the old code, you'd have had to edit both chains, and forgetting one would have printed `-1` or `unknown` without any error.

> **বাংলায়:** প্রতিটি অপশনের দুটো নিয়ম (খরচ আর ডেলিভারির সময়) এখন একটা ক্লাসে **একসাথে** থাকে, দুটো আলাদা `if/else` চেইনে ছড়িয়ে থাকে না। `main` এখন কোনো সিদ্ধান্ত ছাড়াই একটা loop। `SAME_DAY` যোগ করতে লেগেছে একটা নতুন ক্লাস আর একটা নতুন `case`, আর কিছু না। পুরোনো কোডে দুটো চেইনই এডিট করতে হতো, আর একটা ভুলে গেলে কোনো error ছাড়াই `-1` বা `unknown` প্রিন্ট হতো।

---

## Exercise 4: University Portal Users ⭐⭐

```java
// Exercise 4: University portal users (factory with parameters, rules and a report)
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Exercise4 {
    public static void main(String[] args) {
        // Imagine these rows were read from a CSV file
        String[][] rows = {
            {"student", "Nusrat"},
            {"teacher", "Dr. Karim"},
            {"STUDENT", "Tanvir"},
            {"admin", "Registrar Office"},
            {"student", "   "},
            {"guest", "Visitor"}
        };

        PortalUser tanvir = null;
        for (String[] row : rows) {
            try {
                PortalUser user = UserFactory.create(row[0], row[1]);
                System.out.println(user.getRole() + ": " + user.getName()
                        + " | can: " + String.join(", ", user.getPermissions()));
                if (user.getName().equals("Tanvir")) {
                    tanvir = user;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Rejected: " + e.getMessage());
            }
        }

        System.out.println("Can Tanvir upload marks? " + tanvir.canDo("upload marks"));
        System.out.println("Created so far: " + UserFactory.getCreatedCount());
    }
}

// Abstract product: shared fields and behaviour
abstract class PortalUser {
    private String name;

    protected PortalUser(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String getRole();

    public abstract List<String> getPermissions();

    public boolean canDo(String action) {
        return getPermissions().contains(action);
    }
}

class StudentUser extends PortalUser {
    public StudentUser(String name) { super(name); }
    public String getRole() { return "Student"; }
    public List<String> getPermissions() { return List.of("view results", "register courses"); }
}

class TeacherUser extends PortalUser {
    public TeacherUser(String name) { super(name); }
    public String getRole() { return "Teacher"; }
    public List<String> getPermissions() { return List.of("view results", "upload marks"); }
}

class AdminUser extends PortalUser {
    public AdminUser(String name) { super(name); }
    public String getRole() { return "Admin"; }
    public List<String> getPermissions() {
        return List.of("view results", "upload marks", "register courses", "manage users");
    }
}

class UserFactory {
    // How many users of each role were created (TreeMap keeps keys sorted)
    private static Map<String, Integer> createdCount = new TreeMap<>();

    private UserFactory() {
    }

    public static PortalUser create(String role, String name) {
        // Rule 1: a name is required (checked in ONE place for every role)
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        String cleanRole = role.trim().toUpperCase();

        PortalUser user = switch (cleanRole) {
            case "STUDENT" -> new StudentUser(name.trim());
            case "TEACHER" -> new TeacherUser(name.trim());
            case "ADMIN"   -> new AdminUser(name.trim());
            default        -> throw new IllegalArgumentException("Unknown role: " + role);
        };

        // Count it: getOrDefault returns 0 the first time
        createdCount.put(cleanRole, createdCount.getOrDefault(cleanRole, 0) + 1);
        return user;
    }

    public static Map<String, Integer> getCreatedCount() {
        return createdCount;
    }
}
```

**Output**

```
Student: Nusrat | can: view results, register courses
Teacher: Dr. Karim | can: view results, upload marks
Student: Tanvir | can: view results, register courses
Admin: Registrar Office | can: view results, upload marks, register courses, manage users
Rejected: Name must not be empty
Rejected: Unknown role: guest
Can Tanvir upload marks? false
Created so far: {ADMIN=1, STUDENT=2, TEACHER=1}
```

**Explanation.** The product here is an **abstract class**, because all users share a `name` field and the `canDo()` logic. The factory does three jobs that would otherwise be repeated everywhere: it **validates** (blank name, unknown role), it **chooses** the class, and it **records** how many of each were made. `createdCount.getOrDefault(cleanRole, 0) + 1` reads the old count (or 0 the first time) and stores it plus one. `List.of(...)` is itself a static factory method from the JDK.

> **বাংলায়:** এখানে product একটা **abstract ক্লাস**, কারণ সব ইউজারের `name` field আর `canDo()` লজিক একই। Factory এমন তিনটি কাজ করে যা না হলে সব জায়গায় বারবার লিখতে হতো: **যাচাই** করা (ফাঁকা নাম, অচেনা role), ক্লাস **বেছে নেওয়া**, আর কোন টাইপের কয়টা তৈরি হলো তা **গুনে রাখা**। `createdCount.getOrDefault(cleanRole, 0) + 1` আগের সংখ্যা পড়ে (প্রথমবার 0) আর এক বাড়িয়ে রাখে। খেয়াল করো, `List.of(...)` নিজেও JDK-র একটা static factory method।

---

## Exercise 5: A Menu Registry for a Food Delivery App ⭐⭐⭐

```java
// Exercise 5: A registry-based factory for a food delivery app
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class Exercise5 {
    public static void main(String[] args) {
        // At start-up the app registers its menu. Constructor references
        // (Biryani::new) are Suppliers: "here is HOW to make one".
        MealFactory.register("BIRYANI", Biryani::new);
        MealFactory.register("KHICHURI", Khichuri::new);
        MealFactory.register("FUCHKA", FuchkaPlate::new);
        System.out.println("Menu codes: " + MealFactory.availableCodes());

        // A customer's order arrives as codes
        String[] orderCodes = {"biryani", "FUCHKA", "fuchka"};
        double total = 0;
        System.out.println("Order:");
        for (String code : orderCodes) {
            Meal meal = MealFactory.create(code);
            System.out.println("  " + meal.name() + " - " + String.format("%.2f", meal.price()) + " Tk");
            total += meal.price();
        }
        System.out.println("Total: " + String.format("%.2f", total) + " Tk");

        // Unknown code
        try {
            MealFactory.create("PIZZA");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // The restaurant adds a new dish. MealFactory's code is NOT edited:
        // we only register one more Supplier (a lambda this time).
        MealFactory.register("TEHARI", () -> new Tehari());
        System.out.println("New item added! Menu codes: " + MealFactory.availableCodes());
        Meal tehari = MealFactory.create("tehari");
        System.out.println("  " + tehari.name() + " - " + String.format("%.2f", tehari.price()) + " Tk");

        // The same code can't be registered twice
        try {
            MealFactory.register("BIRYANI", Biryani::new);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

interface Meal {
    String name();
    double price();
}

class Biryani implements Meal {
    public String name() { return "Kacchi Biryani"; }
    public double price() { return 350; }
}

class Khichuri implements Meal {
    public String name() { return "Bhuna Khichuri"; }
    public double price() { return 180; }
}

class FuchkaPlate implements Meal {
    public String name() { return "Fuchka (1 plate)"; }
    public double price() { return 120; }
}

class Tehari implements Meal {
    public String name() { return "Beef Tehari"; }
    public double price() { return 280; }
}

class MealFactory {
    // code -> "a recipe for making that meal"
    private static final Map<String, Supplier<Meal>> registry = new HashMap<>();

    private MealFactory() {
    }

    public static void register(String code, Supplier<Meal> supplier) {
        String key = code.trim().toUpperCase();
        if (registry.containsKey(key)) {
            throw new IllegalArgumentException("Meal code already registered: " + key);
        }
        registry.put(key, supplier);
    }

    public static Meal create(String code) {
        Supplier<Meal> supplier = registry.get(code.trim().toUpperCase());
        if (supplier == null) {
            throw new IllegalArgumentException("Unknown meal code: " + code
                    + ". Available: " + availableCodes());
        }
        return supplier.get();   // runs "new Biryani()" (or whichever was registered)
    }

    public static List<String> availableCodes() {
        List<String> codes = new ArrayList<>(registry.keySet());
        Collections.sort(codes);   // HashMap has no order, so sort for a stable output
        return codes;
    }
}
```

**Output**

```
Menu codes: [BIRYANI, FUCHKA, KHICHURI]
Order:
  Kacchi Biryani - 350.00 Tk
  Fuchka (1 plate) - 120.00 Tk
  Fuchka (1 plate) - 120.00 Tk
Total: 590.00 Tk
Error: Unknown meal code: PIZZA. Available: [BIRYANI, FUCHKA, KHICHURI]
New item added! Menu codes: [BIRYANI, FUCHKA, KHICHURI, TEHARI]
  Beef Tehari - 280.00 Tk
Error: Meal code already registered: BIRYANI
```

**Explanation.** Instead of a `switch`, the factory holds a `Map` from a code to a `Supplier<Meal>`. A `Supplier` is a functional interface whose `get()` returns a new object, so `Biryani::new` and `() -> new Tehari()` are both "recipes". Adding Tehari needed **no change inside `MealFactory`**: that's the main advantage of a registry (in design terms, the factory is *open for extension but closed for modification*). `HashMap` keeps no order, so `availableCodes()` copies the keys into a list and sorts them to get the same output every time.

> **বাংলায়:** এখানে `switch`-এর বদলে factory একটা `Map` রাখে, যেখানে প্রতিটি কোডের সাথে একটা `Supplier<Meal>` জোড়া। `Supplier` একটা functional interface, যার `get()` একটা নতুন object ফেরত দেয়; তাই `Biryani::new` আর `() -> new Tehari()` দুটোই একেকটা "রেসিপি"। Tehari যোগ করতে `MealFactory`-র ভেতরে **কোনো পরিবর্তন লাগেনি**, এটাই registry-র সবচেয়ে বড় সুবিধা (ডিজাইনের ভাষায়: *extension-এর জন্য খোলা, কিন্তু modification-এর জন্য বন্ধ*)। `HashMap` কোনো ক্রম মানে না, তাই `availableCodes()` key-গুলো একটা লিস্টে কপি করে sort করে, যাতে প্রতিবার একই আউটপুট আসে।
