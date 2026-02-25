// Univeristy Department Info System
// OOP Class Activity 2

// --- INTERFACES (2 minimum) ---

interface Evaluatable {
    void evaluatePerformance();
}

interface Identifiable {
    String getDetails();
}

// --- ABSTRACT CLASSES (2 minimum) ---

abstract class Person implements Identifiable {
    // Encapsulation: private variables
    private String name;
    private String id;

    // Constructor with parameters
    public Person(String name, String id) {
        this.name = name; // using "this"
        this.id = id;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    // Abstract method to force subclasses to implement
    public abstract void performRole();
}

abstract class AcademicItem {
    private String title;
    
    public AcademicItem(String title) {
        this.title = title;
    }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public abstract void displayItem();
}

// --- CONCRETE CLASSES (3 minimum) ---

// Concrete Class 1 demonstrating Inheritance (IS-A)
class Student extends Person implements Evaluatable {
    private double gpa;
    private String major;

    public Student(String name, String id, double gpa, String major) {
        super(name, id); // using "super" to call parent constructor
        this.gpa = gpa;
        this.major = major;
    }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    // Method overriding
    @Override
    public String getDetails() {
        return "Student: " + getName() + " | ID: " + getId() + " | Major: " + major;
    }

    @Override
    public void performRole() {
        System.out.println(getName() + " is attending lectures and doing assignments.");
    }

    // forgot @Override annotation here - common mistake but still compiles and overrides!
    public void evaluatePerformance() {
        if(gpa >= 3.5) {
            System.out.println(getName() + " has excellent grades. Keep it up!");
        } else {
            System.out.println(getName() + " needs to put in a bit more study hours.");
        }
    }
}

// Concrete Class 2
class Professor extends Person implements Evaluatable {
    private String department;
    private double salary;

    public Professor(String name, String id, String department, double salary) {
        super(name, id);
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String getDetails() {
        return "Proffessor: " + getName() + " | Dept: " + department; // minor spelling error in string
    }

    @Override
    public void performRole() {
        System.out.println("Prof. " + getName() + " is teaching classes and grading papers.");
    }

    @Override
    public void evaluatePerformance() {
        System.out.println(getName() + " is evaluated based on student feedback and research output.");
    }
}

// Concrete Class 3
class Course extends AcademicItem {
    private String courseCode;
    private Professor instructor;

    public Course(String title, String courseCode, Professor instructor) {
        super(title);
        this.courseCode = courseCode;
        this.instructor = instructor;
    }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public Professor getInstructor() { return instructor; }
    public void setInstructor(Professor instructor) { this.instructor = instructor; }

    @Override
    public void displayItem() {
        System.out.println("Course: " + getTitle() + " (" + courseCode + ") - Taught by: " + instructor.getName());
    }
}

// --- MAIN CLASS ---

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Univeristy Department Info System ===");
        System.out.println();
        
        // Creating objects
        Professor prof1 = new Professor("Dr. Alan Turing", "P001", "Computer Science", 95000);
        Student s1 = new Student("Alice M.", "S1002", 3.8, "Software Engineering");
        Student s2 = new Student("Bob J.", "S1003", 2.9, "Data Science");
        
        Course c1 = new Course("Object Oriented Programming", "CS202", prof1);
        
        // Calling methods and printing output to console
        System.out.println(prof1.getDetails());
        prof1.performRole();
        prof1.evaluatePerformance();
        System.out.println(); 
        
        System.out.println(s1.getDetails());
        s1.performRole();
        s1.evaluatePerformance();
        System.out.println();
        
        System.out.println(s2.getDetails());
        s2.performRole();
        s2.evaluatePerformance();
        System.out.println();
        
        // System.out.println("test course part"); // left over debug comment
        c1.displayItem();
        
        // Demonstrating inheritance / Polymorphism 
        System.out.println("\n--- Testing Polymorphism with Person Array ---");
        Person[] universityPeople = {prof1, s1, s2};
        
        for(int i = 0; i < universityPeople.length; i++) {
            // All objects are treated as 'Person' but execute their specific overridden methods
            System.out.println("- " + universityPeople[i].getName() + " (ID: " + universityPeople[i].getId() + ")");
        }
    }
}
