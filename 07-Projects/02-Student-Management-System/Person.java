// =============================================================
// Project 02 · Student Management System
// Person.java: the abstract parent class of every person in the university
// =============================================================

public abstract class Person {

    // private: other classes must use the getters and setters below
    private String name;
    private String email;

    // protected: only subclasses (like Student) can call this constructor
    protected Person(String name, String email) {
        this.name = validateName(name);
        this.email = validateEmail(email);
    }

    // Every kind of person must say what their role is ("Student", "Teacher", ...).
    // abstract = no body here; each subclass MUST write its own version.
    public abstract String getRole();

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Setters validate first: a bad value throws an exception and the old value stays
    public void setName(String name) {
        this.name = validateName(name);
    }

    public void setEmail(String email) {
        this.email = validateEmail(email);
    }

    // Checks a name and returns it without extra spaces at the ends
    private static String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        return name.trim();
    }

    // A simple e-mail check: text@text.text with no spaces (stored in lower case)
    private static String validateEmail(String email) {
        if (email == null) {
            throw new IllegalArgumentException("E-mail cannot be empty.");
        }
        String cleaned = email.trim().toLowerCase();
        int atPosition = cleaned.indexOf('@');                  // -1 if there is no '@'
        int dotAfterAt = cleaned.indexOf('.', atPosition + 1);  // first '.' after the '@'

        boolean valid = atPosition > 0                          // something before '@'
                && dotAfterAt > atPosition + 1                  // something between '@' and '.'
                && dotAfterAt < cleaned.length() - 1            // something after the '.'
                && !cleaned.contains(" ");
        if (!valid) {
            throw new IllegalArgumentException("Invalid e-mail address: " + email);
        }
        return cleaned;
    }

    @Override
    public String toString() {
        // getRole() is polymorphic: a Student object answers "Student"
        return getRole() + ": " + name + " <" + email + ">";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Person.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Person
 *
 *  That is NOT a bug. Person is an abstract class with no main().
 *  Main.java uses it directly (section 3); Practice.java uses it
 *  through Student (every Student IS-A Person). Run one of them:
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Person একটা abstract ক্লাস, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Person prints NOTHING itself. In section 3 Main uses a Person
 *  variable that holds a Student object:
 *
 *  person.getRole() runs Student's version (polymorphism):
 *     person.getRole() -> Student
 *  Printing  person  runs Student's toString(), NOT Person's:
 *     Person variable, Student object -> 261010160  Rahim Uddin             CSE    0.0 cr  CGPA 0.00
 *  validateEmail() (through setEmail) refuses a bad address, section 10:
 *     [ERROR] Invalid e-mail address: robin.example.com
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Person's own toString() would print "Student: Rahim Uddin
 *     <rahim@example.com>", but you never see it: Student overrides
 *     toString(). Java runs the method of the REAL object, not of the
 *     variable type.
 *     বাংলায়: Person-এর নিজের toString() কখনো চলে না, কারণ Student সেটা
 *     override করেছে; Java আসল অবজেক্টের মেথডই চালায়।
 *
 *  2. Person is abstract.  new Person("A", "a@b.com")  gives:
 *         error: Person is abstract; cannot be instantiated
 *     বাংলায়: abstract ক্লাসের অবজেক্ট বানানো যায় না।
 *
 *  3. Through a Person variable you can call only Person's methods.
 *     Person p = robin; p.getStudentId();   gives:
 *         error: cannot find symbol
 *           symbol:   method getStudentId()
 *           location: variable p of type Person
 *     বাংলায়: Person টাইপের ভেরিয়েবল দিয়ে শুধু Person-এর মেথড কল করা
 *     যায়, Student-এর নিজস্ব মেথড নয়।
 */
