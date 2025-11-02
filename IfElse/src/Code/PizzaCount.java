//Write a program that takes a number as input and check -
//        If the number is divisible by both 3 and 5, print "FizzBuzz".
//        If it's divisible only by 3, print "Fizz".
//        If it's divisible only by 5, print "Buzz".
//        Otherwise, print "ekta bhalo number de."

package Code;
import java.util.Scanner;

public class PizzaCount {
    public static void main(String[] args) {
        Scanner Pizza=new Scanner(System.in);
        System.out.println("enter the value divisible :");
        int number=Pizza.nextInt();

        if(number%3==0 && number%5==0){
            System.out.println("FizzaBuzz");

        }
        else if (number%3==0) {
            System.out.println("Fizza");
        }
        else if (number%5==0) {
            System.out.println("Buzza");
        }
        else {
            System.out.println("ekta bhalo number de.");
        }

    }
}
