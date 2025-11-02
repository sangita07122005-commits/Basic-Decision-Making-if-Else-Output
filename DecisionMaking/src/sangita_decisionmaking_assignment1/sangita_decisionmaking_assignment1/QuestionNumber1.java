//Take a number from the user and store it in a variable named “userInput”.
//Print “ <userInput> apples are sweeter than oranges” if the number is odd.
//Finally print “Any fruit is good for health 😊” on the same line.

package sangita_decisionmaking_assignment1;
import java.util.Scanner;

public class QuestionNumber1 {
    public static void main(String[] args) {
        Scanner Number = new Scanner(System.in);

        System.out.println("enter a number :");
        int userInput = Number.nextInt(); // variable name declared


        if(userInput % 2 != 0){ //odd condition
            System.out.println(userInput + " apples are sweeter than oranges.");
        }
//        else{
//            System.out.println("Any fruit is good for health 😊."); // false part print
//        }

        System.out.println("Any fruit is good for health 😊."); // duto line print hoga means regardless

    }
}
