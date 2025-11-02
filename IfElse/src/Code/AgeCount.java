//Write a program in java to take 2 values from user - age and nationality of a person.
//        If the age is greater than or equal to 18, then check if the natonality is INDIAN. If it is indian, then, print "you are eligible to vote" else print "nijer desh e ja"
//        if the age is less than 18, then print "boro hoye ja"


package Code;
import java.util.Scanner;

public class AgeCount {
    public static void main(String[] args) {
        Scanner Marker = new Scanner(System.in);
        System.out.print("enter a age: ");
        int age = Marker.nextInt();
        System.out.println("enter nationality for user:");
        String nationality = Marker.next();
        if (age >= 18) {
            if (nationality.equals("Indian")) {
                System.out.print("vote grantraded");
            } else {
                System.out.println("Indian");
            }
        } else {
            System.out.println("child");


        }
    }
}
