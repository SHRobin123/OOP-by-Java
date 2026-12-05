# 04 · Abstraction: Solutions

⚠️ **Spoiler warning.** Complete solutions are below. Attempt each exercise **on your own first**, run it, and only then compare. Reading a solution before trying teaches far less than struggling for 20 minutes. Your solution doesn't have to match mine exactly: if it follows the rules and produces the right kind of output, it's correct.

> **বাংলায়:** ⚠️ **সতর্কতা: নিচে পূর্ণ সমাধান আছে।** প্রতিটি অনুশীলনী আগে **নিজে** চেষ্টা করো, রান করো, তারপর মিলিয়ে দেখো। চেষ্টা না করে সমাধান পড়লে শেখা হয় অনেক কম। তোমার সমাধান হুবহু আমার মতো হতে হবে না: নিয়ম মেনে সঠিক ধরনের আউটপুট দিলেই সেটা সঠিক।

Each solution is **one complete file**: save it as `ExerciseN.java` in this folder and run it with `java ExerciseN.java`. The extra classes and interfaces are written without `public` at the bottom of the same file. (Only the bonus of Exercise 4 also uses a file from this folder: `Employee.java`.)

> **বাংলায়:** প্রতিটি সমাধান **একটি সম্পূর্ণ ফাইল**: এই ফোল্ডারে `ExerciseN.java` নামে সেভ করে `java ExerciseN.java` দিয়ে রান করো। বাড়তি ক্লাস আর interface একই ফাইলের নিচে `public` ছাড়া লেখা আছে। (শুধু Exercise 4-এর বোনাস অংশ এই ফোল্ডারের `Employee.java` ফাইলটাও ব্যবহার করে।)

---

## Exercise 1: Fix the Fake Area ⭐

**`Exercise1.java`**

```java
public class Exercise1 {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Square(4)
        };
        for (int i = 0; i < shapes.length; i++) {
            shapes[i].describe();
        }

        // Shape s = new Shape("Mystery");   // error: Shape is abstract; cannot be instantiated
    }
}

abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // WHAT every shape must provide; each child decides HOW
    public abstract double area();

    public abstract double perimeter();

    // Concrete: written once, uses the children's versions
    public void describe() {
        System.out.println(name + " | area " + String.format("%.2f", area())
                + " | perimeter " + String.format("%.2f", perimeter()));
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Square extends Shape {
    private double side;

    public Square(double side) {
        super("Square");
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public double perimeter() {
        return 4 * side;
    }
}
```

**Output**

```
Circle | area 78.54 | perimeter 31.42
Square | area 16.00 | perimeter 16.00
```

**Key idea.** `area()` and `perimeter()` are now **abstract**, so there's no fake `0.0` anywhere, and a new shape class that forgets one of them won't compile. `describe()` is written once in the abstract class and calls the children's versions. And because `Shape` is abstract, `new Shape("Mystery")` gives `Shape is abstract; cannot be instantiated`.

> **বাংলায়:** `area()` আর `perimeter()` এখন **abstract**, তাই কোথাও নকল `0.0` নেই, আর নতুন কোনো আকৃতির ক্লাস এর একটা লিখতে ভুলে গেলে কম্পাইলই হবে না। `describe()` abstract class-এ একবারই লেখা, আর এটা child-দের সংস্করণ ডাকে। `Shape` abstract, তাই `new Shape("Mystery")` লিখলে error আসে: `Shape is abstract; cannot be instantiated`।

---

## Exercise 2: Find and Fix the Bugs ⭐

**`Exercise2.java`** (fixed)

```java
public class Exercise2 {
    public static void main(String[] args) {
        // FIX 5: removed  Vehicle v = new Vehicle("Generic");  (an abstract class can't be instantiated)
        Vehicle bus = new Bus("Double-decker bus", 60);
        Vehicle bike = new Motorbike("Yamaha FZ");
        bus.describe();
        bike.describe();
    }
}

abstract class Vehicle {   // FIX 1: a class with abstract methods must be declared abstract
    private String model;

    public Vehicle(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public abstract int getWheels();   // FIX 2: an abstract method has no body, just ;

    public abstract double getTollFee();

    public void describe() {
        System.out.println(model + " | wheels: " + getWheels() + " | toll: " + getTollFee() + " Tk");
    }
}

class Bus extends Vehicle {
    private int seats;

    public Bus(String model, int seats) {
        super(model);
        this.seats = seats;
    }

    @Override
    public int getWheels() {
        return 6;
    }

    @Override
    public double getTollFee() {   // FIX 3: was missing public (weaker access than the parent's method)
        return 450;
    }
}

class Motorbike extends Vehicle {
    public Motorbike(String model) {
        super(model);
    }

    @Override
    public int getWheels() {
        return 2;
    }

    @Override
    public double getTollFee() {   // FIX 4: a concrete child must implement EVERY abstract method
        return 30;
    }
}
```

**Output**

```
Double-decker bus | wheels: 6 | toll: 450.0 Tk
Yamaha FZ | wheels: 2 | toll: 30.0 Tk
```

**The five mistakes**

| # | Mistake | Compiler says |
|---|---|---|
| 1 | `class Vehicle` has abstract methods but isn't abstract | `Vehicle is not abstract and does not override abstract method getTollFee() in Vehicle` |
| 2 | `public abstract int getWheels() { return 0; }` | `abstract methods cannot have a body` |
| 3 | `double getTollFee()` in `Bus` without `public` | `getTollFee() in Bus cannot override getTollFee() in Vehicle` … `attempting to assign weaker access privileges; was public` |
| 4 | `Motorbike` doesn't implement `getTollFee()` | `Motorbike is not abstract and does not override abstract method getTollFee() in Vehicle` |
| 5 | `new Vehicle("Generic")` | `Vehicle is abstract; cannot be instantiated` |

**Key idea.** Mistakes 3–5 only appeared after fixing 1–2. Once `Vehicle` really became abstract, the compiler started **enforcing the contract**: no objects of the abstract class, and every concrete child must implement every abstract method with the right access.

> **বাংলায়:** ৩ থেকে ৫ নম্বর ভুল দেখা গেছে কেবল ১ আর ২ ঠিক করার পর। `Vehicle` সত্যিই abstract হওয়ার পর কম্পাইলার **চুক্তিটা প্রয়োগ** করতে শুরু করে: abstract class-এর অবজেক্ট বানানো যাবে না, আর প্রতিটি concrete child-কে সঠিক access দিয়ে প্রতিটি abstract method implement করতে হবে।

---

## Exercise 3: University Tuition Fees ⭐⭐

**`Exercise3.java`**

```java
public class Exercise3 {
    public static void main(String[] args) {
        UniversityStudent[] students = {
            new UndergraduateStudent("Rahat Kabir", "U-2301", 15),
            new PostgraduateStudent("Farhana Yasmin", "P-2305", 12),
            new ScholarshipStudent("Mehedi Hasan", "U-2310", 18)
        };

        double total = 0;
        for (int i = 0; i < students.length; i++) {
            students[i].printInvoice();
            total = total + students[i].calculateTuition();
        }
        System.out.println("Total tuition to collect: " + total + " Tk");
    }
}

abstract class UniversityStudent {
    private String name;
    private String studentId;
    private int credits;

    public UniversityStudent(String name, String studentId, int credits) {
        this.name = name;
        this.studentId = studentId;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getCredits() {
        return credits;
    }

    public abstract double calculateTuition();

    public abstract String getProgram();

    public void printInvoice() {
        System.out.println("----- Invoice -----");
        System.out.println("Name     : " + name + " (" + studentId + ")");
        System.out.println("Program  : " + getProgram());
        System.out.println("Credits  : " + credits);
        System.out.println("Tuition  : " + calculateTuition() + " Tk");
    }
}

class UndergraduateStudent extends UniversityStudent {
    public UndergraduateStudent(String name, String studentId, int credits) {
        super(name, studentId, credits);
    }

    @Override
    public double calculateTuition() {
        return getCredits() * 5500;
    }

    @Override
    public String getProgram() {
        return "Undergraduate";
    }
}

class PostgraduateStudent extends UniversityStudent {
    public PostgraduateStudent(String name, String studentId, int credits) {
        super(name, studentId, credits);
    }

    @Override
    public double calculateTuition() {
        return getCredits() * 7000 + 10000;     // + research fee
    }

    @Override
    public String getProgram() {
        return "Postgraduate";
    }
}

// A concrete class can be extended further: abstract -> concrete -> concrete
class ScholarshipStudent extends UndergraduateStudent {
    public ScholarshipStudent(String name, String studentId, int credits) {
        super(name, studentId, credits);
    }

    @Override
    public double calculateTuition() {
        return super.calculateTuition() * 50 / 100;   // 50% waiver
    }

    @Override
    public String getProgram() {
        return "Undergraduate (50% scholarship)";
    }
}
```

**Output**

```
----- Invoice -----
Name     : Rahat Kabir (U-2301)
Program  : Undergraduate
Credits  : 15
Tuition  : 82500.0 Tk
----- Invoice -----
Name     : Farhana Yasmin (P-2305)
Program  : Postgraduate
Credits  : 12
Tuition  : 94000.0 Tk
----- Invoice -----
Name     : Mehedi Hasan (U-2310)
Program  : Undergraduate (50% scholarship)
Credits  : 18
Tuition  : 49500.0 Tk
Total tuition to collect: 226000.0 Tk
```

**Key ideas.**

- `printInvoice()` lives in the abstract class and is identical for everyone; only the **formula** (`calculateTuition()`) and the **label** (`getProgram()`) change per child.
- **Abstract → concrete → concrete:** `ScholarshipStudent` extends a concrete class. It doesn't *have* to override anything (the parent already implemented the abstract methods), but it chooses to, and reuses the undergraduate formula through `super.calculateTuition()`.
- Check by hand: 15 × 5500 = 82500; 12 × 7000 + 10000 = 94000; 18 × 5500 ÷ 2 = 49500.

> **বাংলায়:** `printInvoice()` abstract class-এ আছে এবং সবার জন্য একই; প্রতিটি child-এ বদলায় শুধু **সূত্র** (`calculateTuition()`) আর **লেবেল** (`getProgram()`)। `ScholarshipStudent` একটা concrete ক্লাসকে extend করে (abstract → concrete → concrete); parent আগেই abstract method-গুলো implement করেছে, তাই তার কিছু override করা বাধ্যতামূলক নয়, তবু সে করে, আর `super.calculateTuition()` দিয়ে undergraduate-এর সূত্রটা পুনরায় ব্যবহার করে। হাতে মিলিয়ে দেখো: 15 × 5500 = 82500; 12 × 7000 + 10000 = 94000; 18 × 5500 ÷ 2 = 49500।

---

## Exercise 4: Everyone Who Gets Paid ⭐⭐

**`Exercise4.java`** (the bonus `Consultant` uses `Employee.java` from this folder)

```java
public class Exercise4 {
    public static void main(String[] args) {
        Payable[] payments = {
            new SupplierInvoice("Rahman Stationers", "A4 paper ream", 40, 450),
            new Freelancer("Shahriar", 30, 800),
            new SupplierInvoice("Dhaka Tech Supply", "Keyboard", 10, 1200),
            new Freelancer("Lamia", 18, 1000),
            new Consultant("Dr. Naznin Sultana", "C-001", 60000)   // bonus
        };

        System.out.println();
        double total = 0;
        for (int i = 0; i < payments.length; i++) {
            System.out.println(payments[i].getPayeeName() + " gets " + payments[i].getPaymentAmount() + " Tk");
            total = total + payments[i].getPaymentAmount();
        }
        System.out.println("Total payments this month: " + total + " Tk");
    }
}

interface Payable {
    double getPaymentAmount();
    String getPayeeName();
}

class SupplierInvoice implements Payable {
    private String supplierName;
    private String itemName;
    private int quantity;
    private double pricePerItem;

    public SupplierInvoice(String supplierName, String itemName, int quantity, double pricePerItem) {
        this.supplierName = supplierName;
        this.itemName = itemName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    @Override
    public double getPaymentAmount() {
        return quantity * pricePerItem;
    }

    @Override
    public String getPayeeName() {
        return supplierName + " (" + quantity + " x " + itemName + ")";
    }
}

class Freelancer implements Payable {
    private String name;
    private int hoursWorked;
    private double hourlyRate;

    public Freelancer(String name, int hoursWorked, double hourlyRate) {
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double getPaymentAmount() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public String getPayeeName() {
        return name + " (freelancer, " + hoursWorked + " h)";
    }
}

// Bonus: ONE parent class (Employee, from Employee.java in this folder) + ONE interface
class Consultant extends Employee implements Payable {
    private double monthlyFee;

    public Consultant(String name, String employeeId, double monthlyFee) {
        super(name, employeeId);
        this.monthlyFee = monthlyFee;
    }

    // From the abstract class Employee
    @Override
    public double calculateSalary() {
        return monthlyFee;
    }

    @Override
    public String getEmploymentType() {
        return "Consultant";
    }

    // From the interface Payable
    @Override
    public double getPaymentAmount() {
        return calculateSalary();
    }

    @Override
    public String getPayeeName() {
        return getName() + " (consultant)";
    }
}
```

**Output**

```
  [Employee constructor] C-001 Dr. Naznin Sultana

Rahman Stationers (40 x A4 paper ream) gets 18000.0 Tk
Shahriar (freelancer, 30 h) gets 24000.0 Tk
Dhaka Tech Supply (10 x Keyboard) gets 12000.0 Tk
Lamia (freelancer, 18 h) gets 18000.0 Tk
Dr. Naznin Sultana (consultant) gets 60000.0 Tk
Total payments this month: 132000.0 Tk
```

**Key ideas.**

- `SupplierInvoice` and `Freelancer` share **no parent class**, yet one `Payable[]` array holds both, and one loop pays them all. That's what an interface gives you: polymorphism based on an **ability**, not on a family tree.
- Interface methods are automatically `public`, so the implementing methods must be written `public` too.
- **Bonus:** `Consultant extends Employee implements Payable` has **one** parent class and **one** interface, and must implement the abstract methods of both. The first output line comes from `Employee`'s constructor, which runs through `super(...)`.
- A class could implement several interfaces at once: `class X implements Payable, Shareable`. Extending two classes is never allowed.

> **বাংলায়:** `SupplierInvoice` আর `Freelancer`-এর কোনো সাধারণ parent ক্লাস নেই, তবু একটা `Payable[]` অ্যারেতে দুটোই থাকে, আর একটা লুপেই সবাইকে টাকা দেওয়া যায়। interface ঠিক এটাই দেয়: পারিবারিক গাছের বদলে **সক্ষমতার** ভিত্তিতে polymorphism। interface-এর method নিজে থেকেই `public`, তাই implement করা method-গুলোও `public` লিখতে হয়। বোনাসে `Consultant`-এর **একটা** parent ক্লাস আর **একটা** interface, এবং দুটোর abstract method-ই তাকে লিখতে হয়েছে; আউটপুটের প্রথম লাইনটা আসে `Employee`-এর constructor থেকে, যা `super(...)` দিয়ে চলে। একটা ক্লাস একসাথে কয়েকটা interface implement করতে পারে (`class X implements Payable, Shareable`), কিন্তু দুটো ক্লাস extend করা কখনোই যায় না।

---

## Exercise 5: E-commerce Delivery Options ⭐⭐⭐

**`Exercise5.java`**

```java
public class Exercise5 {
    public static void main(String[] args) {
        Delivery[] deliveries = {
            new StandardDelivery("ORD-501", 2, 30),
            new StandardDelivery("ORD-502", 1.5, 220),
            new ExpressDelivery("ORD-503", -2, 40),         // invalid weight -> warning
            new PickupPointDelivery("ORD-504", 3, 15, "Mirpur 10")
        };
        System.out.println();

        // 1) Every receipt + total charges
        double total = 0;
        for (int i = 0; i < deliveries.length; i++) {
            deliveries[i].printReceipt();
            total = total + deliveries[i].calculateCharge();
        }
        System.out.println("Total delivery charges: " + total + " Tk");

        // 2) The fastest delivery
        Delivery fastest = deliveries[0];
        for (int i = 1; i < deliveries.length; i++) {
            if (deliveries[i].getEstimatedDays() < fastest.getEstimatedDays()) {
                fastest = deliveries[i];
            }
        }
        System.out.println("Fastest: " + fastest.getOrderId() + " by " + fastest.getServiceName()
                + " (" + fastest.getEstimatedDays() + " day(s))");

        // 3) Tracking codes, only for Trackable deliveries
        System.out.println("Tracking codes:");
        for (int i = 0; i < deliveries.length; i++) {
            if (deliveries[i] instanceof Trackable t) {
                System.out.println("  " + deliveries[i].getOrderId() + " -> " + t.getTrackingCode());
            }
        }
    }
}

interface Trackable {
    String getTrackingCode();
}

abstract class Delivery {
    private String orderId;
    private double weightKg;
    private double distanceKm;

    public Delivery(String orderId, double weightKg, double distanceKm) {
        this.orderId = orderId;
        if (weightKg <= 0) {
            System.out.println("Warning: " + orderId + " has weight " + weightKg + " kg, using 0.5 kg.");
            this.weightKg = 0.5;
        } else {
            this.weightKg = weightKg;
        }
        if (distanceKm < 0) {
            this.distanceKm = 0;
        } else {
            this.distanceKm = distanceKm;
        }
    }

    public String getOrderId() {
        return orderId;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public abstract double calculateCharge();

    public abstract int getEstimatedDays();

    public abstract String getServiceName();

    public void printReceipt() {
        System.out.println("----- " + orderId + " -----");
        System.out.println("Service : " + getServiceName());
        System.out.println("Weight  : " + weightKg + " kg, distance " + distanceKm + " km");
        System.out.println("Charge  : " + calculateCharge() + " Tk");
        System.out.println("Arrives : in " + getEstimatedDays() + " day(s)");
    }
}

class StandardDelivery extends Delivery {
    public StandardDelivery(String orderId, double weightKg, double distanceKm) {
        super(orderId, weightKg, distanceKm);
    }

    @Override
    public double calculateCharge() {
        return 60 + 15 * getWeightKg();
    }

    @Override
    public int getEstimatedDays() {
        if (getDistanceKm() <= 50) {
            return 2;
        }
        return 4;
    }

    @Override
    public String getServiceName() {
        return "Standard";
    }
}

class ExpressDelivery extends Delivery implements Trackable {
    public ExpressDelivery(String orderId, double weightKg, double distanceKm) {
        super(orderId, weightKg, distanceKm);
    }

    @Override
    public double calculateCharge() {
        return 120 + 25 * getWeightKg() + 0.5 * getDistanceKm();
    }

    @Override
    public int getEstimatedDays() {
        return 1;
    }

    @Override
    public String getServiceName() {
        return "Express";
    }

    @Override
    public String getTrackingCode() {
        return "EXP-" + getOrderId();
    }
}

class PickupPointDelivery extends Delivery {
    private String pointName;

    public PickupPointDelivery(String orderId, double weightKg, double distanceKm, String pointName) {
        super(orderId, weightKg, distanceKm);
        this.pointName = pointName;
    }

    @Override
    public double calculateCharge() {
        return 40;
    }

    @Override
    public int getEstimatedDays() {
        return 3;
    }

    @Override
    public String getServiceName() {
        return "Pickup point (" + pointName + ")";
    }
}
```

**Output**

```
Warning: ORD-503 has weight -2.0 kg, using 0.5 kg.

----- ORD-501 -----
Service : Standard
Weight  : 2.0 kg, distance 30.0 km
Charge  : 90.0 Tk
Arrives : in 2 day(s)
----- ORD-502 -----
Service : Standard
Weight  : 1.5 kg, distance 220.0 km
Charge  : 82.5 Tk
Arrives : in 4 day(s)
----- ORD-503 -----
Service : Express
Weight  : 0.5 kg, distance 40.0 km
Charge  : 152.5 Tk
Arrives : in 1 day(s)
----- ORD-504 -----
Service : Pickup point (Mirpur 10)
Weight  : 3.0 kg, distance 15.0 km
Charge  : 40.0 Tk
Arrives : in 3 day(s)
Total delivery charges: 365.0 Tk
Fastest: ORD-503 by Express (1 day(s))
Tracking codes:
  ORD-503 -> EXP-ORD-503
```

**Key ideas.**

- **Validation in the abstract constructor:** the weight and distance rules are written **once**, in `Delivery`, and protect every kind of delivery. The warning appears while the array is being built, before any receipt.
- **The abstract class defines the steps, the children fill in the numbers:** `printReceipt()` never changes, while each child supplies its own charge, days and service name.
- **Abstract class + interface together:** `ExpressDelivery` **is a** `Delivery` (extends) and **can be** tracked (implements `Trackable`). The tracking loop uses `instanceof Trackable` because only some deliveries have that ability.
- **Finding the minimum:** start with the first element as "fastest so far" and replace it whenever a faster one appears.
- Check by hand: 60 + 15 × 2 = 90; 60 + 15 × 1.5 = 82.5; 120 + 25 × 0.5 + 0.5 × 40 = 152.5; flat 40. Total: 365.

**Alternative:** `StandardDelivery` could also implement `Trackable` (e.g. `"STD-" + orderId`); the tracking loop would pick it up without any change.

> **বাংলায়:** ওজন আর দূরত্বের নিয়ম লেখা হয়েছে **একবার**, abstract `Delivery`-র constructor-এ, যা সব ধরনের ডেলিভারিকে সুরক্ষা দেয়; সতর্কবার্তাটা আসে অ্যারে তৈরির সময়েই, কোনো রসিদের আগে। abstract class ধাপগুলো ঠিক করে (`printReceipt()` কখনো বদলায় না), আর child-রা নিজেদের চার্জ, দিন আর সার্ভিসের নাম দেয়। `ExpressDelivery` একটা `Delivery` (**is-a**, extends) এবং ট্র্যাক **করা যায়** (**can-do**, implements `Trackable`); শুধু কিছু ডেলিভারির এই সক্ষমতা আছে বলে tracking-এর লুপে `instanceof Trackable` ব্যবহার করা হয়েছে। সবচেয়ে দ্রুতটা খুঁজতে প্রথম element-কে "এখন পর্যন্ত দ্রুততম" ধরে শুরু করা হয়, আর এর চেয়ে দ্রুত কিছু পেলেই সেটা বদলে দেওয়া হয়। হাতে মিলিয়ে দেখো: 90 + 82.5 + 152.5 + 40 = 365। বিকল্প হিসেবে `StandardDelivery`-ও `Trackable` implement করতে পারে; tracking-এর লুপ কোনো পরিবর্তন ছাড়াই সেটাকেও ধরবে।
