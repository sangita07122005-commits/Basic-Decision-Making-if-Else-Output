/*Take 2 numbers from the user and store them in variables named - input1, input2.
If input1*2 is greater than input2++,
then print “Ami corepati bonbo and mummy k world tour a niye jabo.”
Else print “Sir er porano dekhe mone hoy na j sir ekta ‘sir’ er moto porai😅”.*/

package sangita_decisionmaking_assignment1;
import java.util.Scanner;

public class QuestionNumber2 {
    public static void main(String[] args) {
      Scanner Sc = new Scanner(System.in);

        System.out.println("enter the 1st number :");
        int input1 = Sc.nextInt();
        System.out.println("enter the 2nd number :");
        int input2 = Sc.nextInt();

        if(input1 * 2 > input2++){
            System.out.println("Ami corepati bonbo and mummy k world tour a niye jabo.");
        }
        else{
            System.out.println("Sir er porano dekhe mone hoy na j sir ekta ‘sir’ er moto porai😅");
        }

    }

}
