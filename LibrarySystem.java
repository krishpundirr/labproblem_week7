// File: LibrarySystem.java
class LibraryUser {
    protected String name;
    public LibraryUser(String name) { this.name = name; }
    public void access() { System.out.println(name + " is accessing library resources."); }
}

class Student extends LibraryUser {
    public Student(String name) { super(name); }
    public void access() { System.out.println(name + " borrows books and uses computers."); }
}

class Faculty extends LibraryUser {
    public Faculty(String name) { super(name); }
    public void access() { System.out.println(name + " reserves books and accesses research databases."); }
}

class Guest extends LibraryUser {
    public Guest(String name) { super(name); }
    public void access() { System.out.println(name + " can only browse books."); }
}

public class LibrarySystem {
    public static void main(String[] args) {
        LibraryUser[] users = {
            new Student("Alice"),
            new Faculty("Dr. Brown"),
            new Guest("Visitor Tom")
        };

        for (LibraryUser u : users) {
            u.access(); // Upcasting: all treated as LibraryUser
        }
    }
}