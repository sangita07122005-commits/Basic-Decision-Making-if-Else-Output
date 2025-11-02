//WAP to take input for angles of a triangle. Check whether a triangle
//is valid or not
//if angles are given using if else.
//WAP means Write A Program

package Code;
import java.util.Scanner;
public class TriangleAngel {
    public static void main(String[] args) {
        Scanner Triangle=new Scanner(System.in);

        System.out.println("enter a 1st number :");
        int num1=Triangle.nextInt();
        System.out.println("enter a 2nd number :");
        int num2=Triangle.nextInt();
        System.out.println("enter a 3rd number :");
        int num3=Triangle.nextInt();

        if(num1+num2+num3==180){
            System.out.println("valid");
        }
        else{
            System.out.println("not valid");
        }


    }
}
