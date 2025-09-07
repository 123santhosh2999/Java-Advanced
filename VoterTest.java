package javaadvanced;

//User-defined Exception for Invalid Age
class InvalidVoterAgeException extends Exception {
 public InvalidVoterAgeException(String message) {
     super(message);
 }
}

//Voter Class
class Voter {
 private int voterId;
 private String name;
 private int age;

 // Parameterized Constructor
 public Voter(int voterId, String name, int age) throws InvalidVoterAgeException {
     if (age < 18) {
         throw new InvalidVoterAgeException("invalid age for voter");
     }
     this.voterId = voterId;
     this.name = name;
     this.age = age;
 }

 // Display Voter Details
 public void display() {
     System.out.println("Voter ID: " + voterId);
     System.out.println("Name: " + name);
     System.out.println("Age: " + age);
 }
}

//Main Class to Test
public class VoterTest {
 public static void main(String[] args) {
     try {
         Voter v1 = new Voter(101, "Ramesh", 25);
         v1.display();
     } catch (InvalidVoterAgeException e) {
         System.out.println("Exception: " + e.getMessage());
     }

     try {
         Voter v2 = new Voter(102, "Suresh", 16);
         v2.display();
     } catch (InvalidVoterAgeException e) {
         System.out.println("Exception: " + e.getMessage());
     }
 }
}
