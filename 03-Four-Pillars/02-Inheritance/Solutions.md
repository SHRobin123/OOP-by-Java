# 02 · Inheritance: Solutions

⚠️ **Spoiler warning.** Complete solutions are below. Attempt each exercise **on your own first**, run it, and only then compare. Reading a solution before trying teaches far less than struggling for 20 minutes. Your solution doesn't have to match mine exactly: if it follows the rules and produces the right kind of output, it's correct.

> **বাংলায়:** ⚠️ **সতর্কতা: নিচে পূর্ণ সমাধান আছে।** প্রতিটি অনুশীলনী আগে **নিজে** চেষ্টা করো, রান করো, তারপর মিলিয়ে দেখো। চেষ্টা না করে সমাধান পড়লে শেখা হয় অনেক কম। তোমার সমাধান হুবহু আমার মতো হতে হবে না: নিয়ম মেনে সঠিক ধরনের আউটপুট দিলেই সেটা সঠিক।

Each solution is **one complete file**: save it as `ExerciseN.java` in this folder and run it with `java ExerciseN.java`. The extra classes are written without `public` at the bottom of the same file.

> **বাংলায়:** প্রতিটি সমাধান **একটি সম্পূর্ণ ফাইল**: এই ফোল্ডারে `ExerciseN.java` নামে সেভ করে `java ExerciseN.java` দিয়ে রান করো। বাড়তি ক্লাসগুলো একই ফাইলের নিচে `public` ছাড়া লেখা আছে।

---

## Exercise 1: Vehicle and Car ⭐

**`Exercise1.java`**

```java
public class Exercise1 {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("Toyota", 2018);
        Car car = new Car("Honda", 2022, 4);

        vehicle.displayInfo();
        System.out.println("---");
        car.displayInfo();          // Car's version, which starts with super.displayInfo()
        System.out.println("---");
        System.out.println("The car's brand (inherited getter): " + car.getBrand());
    }
}

class Vehicle {
    private String brand;
    private int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public void displayInfo() {
        System.out.println("Brand : " + brand);
        System.out.println("Year  : " + year);
    }
}

class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String brand, int year, int numberOfDoors) {
        super(brand, year);                 // Vehicle stores brand and year
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();                // Brand and Year lines
        System.out.println("Doors : " + numberOfDoors);
    }
}
```

**Output**

```
Brand : Toyota
Year  : 2018
---
Brand : Honda
Year  : 2022
Doors : 4
---
The car's brand (inherited getter): Honda
```

**Key idea.** `Car` writes only what is **new** (the doors). `brand` and `year` are stored by `Vehicle`'s constructor through `super(brand, year)`, `getBrand()` is inherited for free, and the overridden `displayInfo()` reuses the parent's two lines through `super.displayInfo()` instead of copying them.

> **বাংলায়:** `Car` শুধু **নতুন** অংশটুকু (দরজার সংখ্যা) লেখে। `brand` আর `year` রাখে `Vehicle`-এর constructor, `super(brand, year)`-এর মাধ্যমে; `getBrand()` বিনা পরিশ্রমে inherit হয়; আর override করা `displayInfo()` parent-এর দুই লাইন কপি না করে `super.displayInfo()` দিয়ে পুনরায় ব্যবহার করে।

---

## Exercise 2: Predict the Output ⭐

**`Exercise2.java`** (the given code, with the correct prediction at the top)

```java
// My prediction (the correct one):
// Creating a SmartPhone...
// A. Device constructor
// B. Phone constructor: Galaxy A15
// C. SmartPhone constructor
// ---
// I can browse the internet.
// I am a device.
// I can make calls.
// ---
// A. Device constructor
// B. Phone constructor: Nokia 105
// I am a device.
// I can make calls.
// Model: Galaxy A15

public class Exercise2 {
    public static void main(String[] args) {
        System.out.println("Creating a SmartPhone...");
        SmartPhone p = new SmartPhone("Galaxy A15");
        System.out.println("---");
        p.describe();
        System.out.println("---");
        Phone basic = new Phone("Nokia 105");
        basic.describe();
        System.out.println("Model: " + p.getModel());
    }
}

class Device {
    public Device() {
        System.out.println("A. Device constructor");
    }

    public void describe() {
        System.out.println("I am a device.");
    }
}

class Phone extends Device {
    private String model;

    public Phone(String model) {
        this.model = model;
        System.out.println("B. Phone constructor: " + model);
    }

    public String getModel() {
        return model;
    }

    @Override
    public void describe() {
        super.describe();
        System.out.println("I can make calls.");
    }
}

class SmartPhone extends Phone {
    public SmartPhone(String model) {
        super(model);
        System.out.println("C. SmartPhone constructor");
    }

    @Override
    public void describe() {
        System.out.println("I can browse the internet.");
        super.describe();
    }
}
```

**Output**

```
Creating a SmartPhone...
A. Device constructor
B. Phone constructor: Galaxy A15
C. SmartPhone constructor
---
I can browse the internet.
I am a device.
I can make calls.
---
A. Device constructor
B. Phone constructor: Nokia 105
I am a device.
I can make calls.
Model: Galaxy A15
```

**Why each part looks like this**

1. **`A. Device constructor` comes first**, although `Phone`'s constructor never writes `super()`. Java inserts `super();` automatically as the first statement of every constructor that doesn't call `super(...)` or `this(...)` itself. So `SmartPhone` → `super(model)` → `Phone` → hidden `super()` → `Device` runs first, then the messages appear in the order B, C.
2. **`p.describe()`** runs `SmartPhone`'s version: it prints `I can browse the internet.` **first**, and only then calls `super.describe()`, which is `Phone`'s version. `Phone`'s version calls `Device`'s first (`I am a device.`) and then prints `I can make calls.`
3. **Creating `basic`** runs the Device constructor **again**: every new object gets its own parent part. There's no `C` line because a plain `Phone` isn't a `SmartPhone`.
4. **`p.getModel()`** works on a `SmartPhone` because the getter is inherited from `Phone`, and it returns `Galaxy A15` because each object keeps its own `model`.

> **বাংলায়:** (১) `Phone`-এর constructor-এ `super()` লেখা না থাকলেও **সবার আগে** `A. Device constructor` আসে, কারণ যে constructor নিজে `super(...)` বা `this(...)` ডাকে না, তার শুরুতে জাভা নিজেই `super();` বসিয়ে দেয়। তাই ক্রম হয় A, B, C। (২) `p.describe()` চালায় `SmartPhone`-এর সংস্করণ: সে **আগে** নিজের লাইন `I can browse the internet.` প্রিন্ট করে, তারপর `super.describe()` দিয়ে `Phone`-এর সংস্করণ ডাকে; `Phone` আবার আগে `Device`-এরটা চালায়, তারপর `I can make calls.`। (৩) `basic` বানানোর সময় Device constructor **আবার** চলে, কারণ প্রতিটি নতুন অবজেক্টের নিজস্ব parent অংশ থাকে; সাধারণ `Phone` `SmartPhone` নয়, তাই `C` লাইন আসে না। (৪) `getModel()` `Phone` থেকে inherit হয়েছে, আর প্রতিটি অবজেক্ট নিজের `model` রাখে, তাই `Galaxy A15` আসে।

---

## Exercise 3: University Members ⭐⭐

**`Exercise3.java`**

```java
public class Exercise3 {
    public static void main(String[] args) {
        Teacher t1 = new Teacher("Dr. Ayesha Siddiqua", "T-101", "Associate Professor", "CSE");
        Teacher t2 = new Teacher("Mahmudul Hasan", "T-117", "Lecturer", "EEE");
        Officer o1 = new Officer("Shafiqul Islam", "O-205", "Exam Controller Office");

        // println() calls each object's own toString()
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(o1);
        System.out.println();

        // child-only methods
        t1.teach("CSE-1201");
        t2.teach("EEE-1101");
        o1.issueCertificate("Nadia Akter");
    }
}

class UniversityMember {
    private String name;
    private String memberId;

    public UniversityMember(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public String getMemberId() {
        return memberId;
    }

    @Override
    public String toString() {
        return name + " (" + memberId + ")";
    }
}

class Teacher extends UniversityMember {
    private String designation;
    private String department;

    public Teacher(String name, String memberId, String designation, String department) {
        super(name, memberId);
        this.designation = designation;
        this.department = department;
    }

    public void teach(String courseCode) {
        // name is private in the parent, so use getName()
        System.out.println(getName() + " is teaching " + courseCode);
    }

    @Override
    public String toString() {
        return super.toString() + " | " + designation + ", " + department;
    }
}

class Officer extends UniversityMember {
    private String office;

    public Officer(String name, String memberId, String office) {
        super(name, memberId);
        this.office = office;
    }

    public void issueCertificate(String studentName) {
        System.out.println(getName() + " issued a certificate to " + studentName);
    }

    @Override
    public String toString() {
        return super.toString() + " | " + office;
    }
}
```

**Output**

```
Dr. Ayesha Siddiqua (T-101) | Associate Professor, CSE
Mahmudul Hasan (T-117) | Lecturer, EEE
Shafiqul Islam (O-205) | Exam Controller Office

Dr. Ayesha Siddiqua is teaching CSE-1201
Mahmudul Hasan is teaching EEE-1101
Shafiqul Islam issued a certificate to Nadia Akter
```

**Key ideas.**

- **Hierarchical inheritance:** `Teacher` and `Officer` both extend `UniversityMember`, so the name, the ID and the basic `toString()` are written **once**.
- **`super.toString()`** builds on the parent's text. If you later change how a member's name and ID look, every child picks up the change automatically.
- **`println(t1)` calls `toString()` for you.** Without the overrides you would see something like `Teacher@1dbd16a6`.
- `name` is private in the parent, so `teach()` and `issueCertificate()` use `getName()`.

> **বাংলায়:** `Teacher` আর `Officer` দুজনেই `UniversityMember`-কে extend করে (hierarchical inheritance), তাই নাম, আইডি আর মূল `toString()` লিখতে হয়েছে **একবার**। `super.toString()` parent-এর লেখার ওপর ভিত্তি করে তৈরি; পরে নাম-আইডির ফরম্যাট বদলালে সব child নিজে থেকেই বদলে যাবে। `println(t1)` নিজেই `toString()` ডাকে; override না করলে `Teacher@1dbd16a6`-এর মতো কিছু দেখাত। আর parent-এ `name` private, তাই child-এর method-গুলো `getName()` ব্যবহার করে।

---

## Exercise 4: Delivery Orders ⭐⭐

**`Exercise4.java`**

```java
public class Exercise4 {
    public static void main(String[] args) {
        Order normal = new Order("ORD-1", "Sadia", 2000);
        ExpressOrder express = new ExpressOrder("ORD-2", "Imran", 2000);
        InternationalOrder abroad = new InternationalOrder("ORD-3", "Rubel", 2000, "Malaysia");

        normal.printReceipt();
        System.out.println();
        express.printReceipt();
        System.out.println();
        abroad.printReceipt();
    }
}

class Order {
    private String orderId;
    private String customerName;
    private double amount;

    public Order(String orderId, String customerName, double amount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getAmount() {
        return amount;
    }

    public double calculateTotal() {
        return amount + 60;                     // normal delivery charge
    }

    public void printReceipt() {
        System.out.println("Order    : " + orderId);
        System.out.println("Customer : " + customerName);
        System.out.println("Amount   : " + amount);
        System.out.println("Total    : " + calculateTotal());
    }
}

class ExpressOrder extends Order {
    public ExpressOrder(String orderId, String customerName, double amount) {
        super(orderId, customerName, amount);
    }

    @Override
    public double calculateTotal() {
        return super.calculateTotal() + 100;    // Order's total + express fee
    }
}

class InternationalOrder extends ExpressOrder {
    private String country;

    public InternationalOrder(String orderId, String customerName, double amount, String country) {
        super(orderId, customerName, amount);
        this.country = country;
    }

    @Override
    public double calculateTotal() {
        double customsDuty = getAmount() * 15 / 100;   // amount is private: use the getter
        return super.calculateTotal() + customsDuty;   // ExpressOrder's total + duty
    }

    @Override
    public void printReceipt() {
        System.out.println("Ship to  : " + country);
        super.printReceipt();
    }
}
```

**Output**

```
Order    : ORD-1
Customer : Sadia
Amount   : 2000.0
Total    : 2060.0

Order    : ORD-2
Customer : Imran
Amount   : 2000.0
Total    : 2160.0

Ship to  : Malaysia
Order    : ORD-3
Customer : Rubel
Amount   : 2000.0
Total    : 2460.0
```

**Key ideas.**

- **`super.calculateTotal()` climbs the chain one level at a time:** `InternationalOrder` asks `ExpressOrder`, which asks `Order`. Each level adds only its own charge: 2000 + 60 = 2060 → + 100 = 2160 → + 300 = 2460.
- **`amount` is private in `Order`**, so `InternationalOrder` uses the inherited `getAmount()`.
- **Something to notice:** `printReceipt()` is written only in `Order`, yet for an `ExpressOrder` it printed `2160.0`, not `2060.0`. When `printReceipt()` calls `calculateTotal()`, Java uses the version belonging to the **actual object**. That's a sneak preview of the next topic, Polymorphism.

> **বাংলায়:** `super.calculateTotal()` চেইন বেয়ে এক ধাপ করে ওপরে ওঠে: `InternationalOrder` জিজ্ঞেস করে `ExpressOrder`-কে, সে জিজ্ঞেস করে `Order`-কে; প্রতিটি ধাপ শুধু নিজের চার্জটুকু যোগ করে (2060 → 2160 → 2460)। `amount` `Order`-এ private, তাই inherit করা `getAmount()` ব্যবহার করা হয়েছে। একটা জিনিস খেয়াল করো: `printReceipt()` লেখা আছে শুধু `Order`-এ, তবু `ExpressOrder`-এর জন্য সেটা `2160.0` দেখিয়েছে। `printReceipt()` যখন `calculateTotal()` ডাকে, জাভা **আসল অবজেক্টের** সংস্করণটা চালায়। এটাই পরের টপিক Polymorphism-এর একটা ঝলক।

---

## Exercise 5: Library Management System ⭐⭐⭐

**`Exercise5.java`**

```java
public class Exercise5 {
    public static void main(String[] args) {
        Book book = new Book("B-001", "Amar Bondhu Rashed", "Muhammed Zafar Iqbal", 112);
        EBook ebook = new EBook("E-001", "Head First Java", "Kathy Sierra", 688, 24.5);
        Magazine magazine = new Magazine("M-001", "Kishor Alo", 120);

        System.out.println("--- Borrowing ---");
        book.borrow("Rafi");
        book.borrow("Tania");          // already borrowed
        ebook.borrow("Rafi");
        ebook.borrow("Tania");         // e-books never run out
        magazine.borrow("Rafi");       // reading room only

        System.out.println("--- Returning ---");
        book.returnItem();
        book.returnItem();             // wasn't borrowed any more
        ebook.returnItem();

        System.out.println("--- Catalogue ---");
        System.out.println(book);
        System.out.println(ebook);
        System.out.println(magazine);

        System.out.println("--- Bonus: the parent chain of EBook ---");
        System.out.println(ebook.getClass().getSimpleName());
        System.out.println("  extends " + ebook.getClass().getSuperclass().getSimpleName());
        System.out.println("    extends " + ebook.getClass().getSuperclass().getSuperclass().getSimpleName());
        System.out.println("      extends " + ebook.getClass().getSuperclass().getSuperclass().getSuperclass().getSimpleName());
    }
}

class LibraryItem {
    private String itemId;
    private String title;
    protected boolean available = true;     // children may read and change it

    public LibraryItem(String itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public void borrow(String memberName) {
        if (!available) {
            System.out.println(memberName + " can't borrow '" + title + "': it is already borrowed.");
            return;
        }
        available = false;
        System.out.println(memberName + " borrowed '" + title + "'.");
    }

    public void returnItem() {
        if (available) {
            System.out.println("'" + title + "' was not borrowed.");
            return;
        }
        available = true;
        System.out.println("'" + title + "' was returned.");
    }

    @Override
    public String toString() {
        String status;
        if (available) {
            status = "available";
        } else {
            status = "borrowed";
        }
        return "[" + itemId + "] " + title + " (" + status + ")";
    }
}

class Book extends LibraryItem {
    private String author;
    private int pages;

    public Book(String itemId, String title, String author, int pages) {
        super(itemId, title);
        this.author = author;
        this.pages = pages;
    }

    @Override
    public String toString() {
        return super.toString() + " by " + author + ", " + pages + " pages";
    }
}

class EBook extends Book {
    private double fileSizeMb;

    public EBook(String itemId, String title, String author, int pages, double fileSizeMb) {
        super(itemId, title, author, pages);
        this.fileSizeMb = fileSizeMb;
    }

    @Override
    public void borrow(String memberName) {
        // A digital copy never runs out, so 'available' is never changed
        System.out.println(memberName + " downloaded the e-book '" + getTitle() + "'.");
    }

    @Override
    public void returnItem() {
        System.out.println("'" + getTitle() + "' is an e-book: nothing to return.");
    }

    @Override
    public String toString() {
        return super.toString() + ", " + fileSizeMb + " MB";
    }
}

class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String itemId, String title, int issueNumber) {
        super(itemId, title);
        this.issueNumber = issueNumber;
    }

    @Override
    public void borrow(String memberName) {
        System.out.println("Sorry " + memberName + ", magazines are for the reading room only.");
    }

    @Override
    public String toString() {
        return super.toString() + ", issue " + issueNumber;
    }
}
```

**Output**

```
--- Borrowing ---
Rafi borrowed 'Amar Bondhu Rashed'.
Tania can't borrow 'Amar Bondhu Rashed': it is already borrowed.
Rafi downloaded the e-book 'Head First Java'.
Tania downloaded the e-book 'Head First Java'.
Sorry Rafi, magazines are for the reading room only.
--- Returning ---
'Amar Bondhu Rashed' was returned.
'Amar Bondhu Rashed' was not borrowed.
'Head First Java' is an e-book: nothing to return.
--- Catalogue ---
[B-001] Amar Bondhu Rashed (available) by Muhammed Zafar Iqbal, 112 pages
[E-001] Head First Java (available) by Kathy Sierra, 688 pages, 24.5 MB
[M-001] Kishor Alo (available), issue 120
--- Bonus: the parent chain of EBook ---
EBook
  extends Book
    extends LibraryItem
      extends Object
```

**Key ideas.**

- **Two kinds of inheritance in one design:** `Book` and `Magazine` share a parent (hierarchical), and `EBook → Book → LibraryItem` is a chain (multilevel). `EBook`'s `toString()` shows all three levels' information because each level adds to `super.toString()`.
- **Overriding to change the rules:** `EBook` and `Magazine` keep the same method names (`borrow`, `returnItem`) but replace the behaviour, so code that uses a library item doesn't need to know which kind it is.
- **`protected boolean available`:** the children are allowed to read and change it directly. In this solution only `LibraryItem` changes it, but a future child (for example a `ReferenceBook` that can never leave the library) could set it in its own methods. Keeping it `private` with a `protected` setter would be equally good.

**Alternative:** `toString()` in `LibraryItem` could use the conditional operator (`available ? "available" : "borrowed"`), which you'll meet later; the `if/else` version does the same thing.

> **বাংলায়:** এক ডিজাইনেই দুই ধরনের inheritance: `Book` আর `Magazine`-এর parent একই (hierarchical), আর `EBook → Book → LibraryItem` একটা চেইন (multilevel)। প্রতিটি স্তর `super.toString()`-এর সাথে নিজের তথ্য যোগ করে, তাই `EBook`-এর `toString()`-এ তিন স্তরের তথ্যই দেখা যায়। `EBook` আর `Magazine` method-এর নাম একই রাখে (`borrow`, `returnItem`), কিন্তু আচরণ বদলে দেয়; ফলে লাইব্রেরি আইটেম ব্যবহারকারী কোডকে জানতে হয় না সেটা কোন ধরনের। `available` protected, তাই child-রা সরাসরি পড়তে ও বদলাতে পারে; এই সমাধানে শুধু `LibraryItem` বদলায়, কিন্তু ভবিষ্যতের কোনো child (যেমন লাইব্রেরির বাইরে নেওয়া যায় না এমন `ReferenceBook`) নিজের method-এ এটা ব্যবহার করতে পারবে। `private` field আর `protected` setter রাখাও সমান ভালো সমাধান।
