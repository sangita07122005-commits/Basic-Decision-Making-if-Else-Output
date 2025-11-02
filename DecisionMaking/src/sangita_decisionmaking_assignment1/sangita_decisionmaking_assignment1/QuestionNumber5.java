//Take 3 values containing your short term goals and store
//them in goal1, goal2 and goal3 variables. Now, take the amount of time you are
//dedicating for each goal in hours everyday (whole numbers only). Now,
//print your name and all of your goals. If the sum of time dedicated for each goal
//is greater than 6, print “I am on the right path. Nobody can stop me from achieving
//<goal1>, <goal2>, <goal3>.”. If the total hours is less than the length of goal2,
//then print “Tu karam karta ja, phal ki chinta mat kar.”. If the total hours is more
//than 1 but less than 6 AND it is a multiple of 3,
//then, print “Chal, chal, kaaj kor akhon. Easy things won’t help you earn money.”

package sangita_decisionmaking_assignment1;
import java.util.Scanner;

public class QuestionNumber5 {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        System.out.println("enter the 1st goal :");
        String goa1 = Sc.next();
        System.out.println("enter the 2nd goal :");
        String goal2 = Sc.next();
        System.out.println("enter the 3rd goal :");
        String goal3 = Sc.next();

        System.out.println("Enter hours dedicated daily for goal :");
        int Hours = Sc.nextInt();

        System.out.println("Sangita Das");
        System.out.println("all of my goals -:");
//        System.out.println("goal1");
//        System.out.println("goal2");
//        System.out.println("goal3");

        if(Hours < 6){
            System.out.println("I am on the right path. Nobody can stop me from achieving + goal1 + goal2 + goal3 ");
        }
        else if (Hours < goal2.length()) {
            System.out.println("Tu karam karta ja, phal ki chinta mat kar");

        }
        else if (Hours > 1 && Hours < 6 && Hours % 3 == 0) {
            System.out.println("Chal, chal, kaaj kor akhon. Easy things won’t help you earn money.");
        }
    }
}
