package javaadvanced;

//User-defined Exception for Age
class AgeNotWithinRangeException extends Exception {
 public AgeNotWithinRangeException(String message) {
     super(message);
 }
}

//User-defined Exception for Name
class NameNotValidException extends Exception {
 public NameNotValidException(String message) {
     super(message);
 }
}

//Student Class
class Student {
 private int rollNo;
 private String name;
 private int age;
 private String course;

 // Parameterized Constructor
 public Student(int rollNo, String name, int age, String course) 
         throws AgeNotWithinRangeException, NameNotValidException {
     this.rollNo = rollNo;
     this.course = course;

     // Validate Age
     if (age < 15 || age > 21) {
         throw new AgeNotWithinRangeException("Age must be between 15 and 21.");
     } else {
         this.age = age;
     }

     // Validate Name (no digits or special symbols)
     if (!name.matches("[a-zA-Z ]+")) {
         throw new NameNotValidException("Name must not contain numbers or special characters.");
     } else {
         this.name = name;
     }
 }

 // Display Student Details
 public void display() {
     System.out.println("Roll No: " + rollNo);
     System.out.println("Name: " + name);
     System.out.println("Age: " + age);
     System.out.println("Course: " + course);
 }
}

//Main Class to Test
public class StudentManagement {
 public static void main(String[] args) {
     try {
         Student s1 = new Student(101, "Ramesh", 20, "B.Tech");
         s1.display();
     } catch (AgeNotWithinRangeException | NameNotValidException e) {
         System.out.println("Exception: " + e.getMessage());
     }

     try {
         Student s2 = new Student(102, "Ram123", 19, "BCA");
         s2.display();
     } catch (AgeNotWithinRangeException | NameNotValidException e) {
         System.out.println("Exception: " + e.getMessage());
     }

     try {
         Student s3 = new Student(103, "Suresh", 25, "MBA");
         s3.display();
     } catch (AgeNotWithinRangeException | NameNotValidException e) {
         System.out.println("Exception: " + e.getMessage());
     }
 }
}

