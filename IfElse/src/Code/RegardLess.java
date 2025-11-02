//Write a program that takes a input from the user
//        and then check if the number is greater than 10,print "I am awesome!". If the number is not greater than 10,print "I am one of a kind!".
//        Regardless of the value, print "Testing your knowledge"

package Code;
import java.util.Scanner;

public class RegardLess {
    public static void main(String[] args) {
        Scanner Obj=new Scanner(System.in);
        System.out.println("enter your number:");
        int number=Obj.nextInt();

        if(number>10){
            System.out.println("I am awaesome");
        }
        else{
            System.out.println("i am kind of");
        }
        System.out.println("testing your self:");
    }
}
