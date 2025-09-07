package javaadvanced;
import java.util.Scanner;

public class WeekDays {
    public static void main(String[] args) {
        // Array of weekdays
        String[] days = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day index (0-6): ");
        
        try {
            int index = sc.nextInt();
            // Print day based on index
            System.out.println("Day is: " + days[index]);
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index! Please enter a value between 0 and 6.");
        }
        catch (Exception e) {
            System.out.println("Invalid input! Please enter a number.");
        }

        sc.close();
    }
}
