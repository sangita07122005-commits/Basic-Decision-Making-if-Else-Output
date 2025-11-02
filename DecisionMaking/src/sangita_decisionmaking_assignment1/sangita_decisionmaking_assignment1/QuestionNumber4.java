/*Take 3 names of anime from the user and store them in anime1, anime2, anime3.
 If the length of anime1 and anime2 is equal to anime3, then,
 print “Ajger practice amake kalke help korbe.”
 If the length of anime3 is greater than anime1,
 print “Kichu anime’r background music ato cool hoy j nijeke main character bhabte lege jai”.
 Regardless of the inputs, print “Amar barir pechone kota chele ra beshi
 ‘ashiki / mohabbat’ er gaan bajai 😑. Poket e nijer kamano duto taka nei aar
 choleche bhalo-bashar khela khelte 😒 ”.
 */
package sangita_decisionmaking_assignment1;
import java.util.Scanner;

public class QuestionNumber4 {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        System.out.println("enter the 1st name :");
        String anime1 = Sc.next();
        System.out.println("enter the 2nd name :");
        String anime2 = Sc.next();
        System.out.println("enter the 3rd name :");
        String anime3 = Sc.next();

        if((anime1.length() + anime2.length()) == anime3.length()){
            System.out.println("Ajger practice amake kalke help korbe");
        }
        else if (anime3.length() > anime1.length()) {
            System.out.println("Kichu anime’r background music ato cool hoy j nijeke main character bhabte lege jai");

        }
        System.out.println("Amar barir pechone kota chele ra beshi ‘ashiki / mohabbat’ er gaan bajai 😐. Poket e nijer kamano duto taka nei aar choleche bhalo-bashar khela khelte 😒😒");

    }
}
