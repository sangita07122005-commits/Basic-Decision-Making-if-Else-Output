//"Write a program that takes a number from the user and check -
// if the number is greater than 30,
// print ""I am creating list""
// if the number is less than 30 but greater than 20,
// print ""just joking"". if the number is less than 20 but greater than 7,
// print
//""hello world"". If the number is less than 7 print ""arghhh, this is annoying""."

package Code;

import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        Scanner Obj=new Scanner(System.in);
        System.out.println("enter your number:");
        int number=Obj.nextInt();
        
        if(number>30){
            System.out.println("i am creating list");
        } 
        else if (number<30 && number>20) {
            System.out.println("just joking");
            
        } else if (number<20 && number>7) {
            System.out.println("hello world");
        }
        else if(number<7){
            System.out.println("arghhh, this is annoying");
        }
    }
}
