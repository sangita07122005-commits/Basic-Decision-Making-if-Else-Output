/*Take 3 numbers from the user and store them. Take the number of years you
have spent at college from the user. If the sum of any 2 numbers is greater
than the 3rd number, then print “college a bhaloi chuna lagiyeche goto
<years_at_college> bochhor.” If the value of <years_at_college> is lesser
than the addition of 3 numbers, print “bhai, mahenat korte hobe.”
Else, print “😫 instagram a amar onek time waste hoye jai”.*/

package sangita_decisionmaking_assignment1;
import java.util.Scanner;

public class QuestionNmuber3 {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        System.out.println("enter the 1st number :");
        int num1 = Sc.nextInt();
        System.out.println("enter the 2nd number :");
        int num2 = Sc.nextInt();
        System.out.println("enter the 3rd number :");
        int num3 = Sc.nextInt();

        System.out.println("the number of years you have spent at college :") ;
        int years_at_college = Sc.nextInt();

        if((num1 + num2) > num3){
            System.out.println("college a bhaloi chuna lagiyeche goto "  + years_at_college + " bochhor");
        } else if (years_at_college < (num1 + num2 + num3)) {
            System.out.println("bhai, mahenat korte hobe");
            
        }
        else{
            System.out.println("😥 instagram a amar onek time waste hoye jai");
        }

    }
}
