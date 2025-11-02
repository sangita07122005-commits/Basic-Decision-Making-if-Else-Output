
//WAP to get input for sides of a triangle and
//check whether triangle is valid or not using if else.

package Code;
import java.util.Scanner;

public class TriangleCheck {
    public static void main(String[] args) {
        Scanner Triangle=new Scanner(System.in);

        System.out.println("enter a 1st number :");
        int num1=Triangle.nextInt();
        System.out.println("enter a 2nd number :");
        int num2=Triangle.nextInt();
        System.out.println("enter a 3rd number :");
        int num3=Triangle.nextInt();

        if(num2+num2>num3 && num2+num3>num1 && num1+num3>num2){
            System.out.println("valid");
        }
        else{
            System.out.println("not valid");
        }

    }
}
