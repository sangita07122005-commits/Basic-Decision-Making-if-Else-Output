//Write a program to take the input for number of units of electricity
//consumed  and then calculate total electricity bill according to the
//given condition:
//For first 50 units Rs. 0.50/unit
//For next 100 units Rs. 0.75/unit
//For next 100 units Rs. 1.20/unit
//For unit above 250 Rs. 1.50/unit
//An additional surcharge of 20% is added to the bill

package Code;
import java.util.Scanner;

public class ElectriCity {
    public static void main(String[] args) {
        Scanner Bill = new Scanner(System.in);
        System.out.print("Enter units consumed: ");
        int units = Bill.nextInt();

        float bill=0;
        if(units < 0)
        {

        }
        if (units <= 50) {
            bill = 0.50/units;
        } else if (units <= 150) {
            bill = 0.75/units;
        } else if (units <= 250) {
            bill = 1.20/units;
        } else {
            bill = 1.50/units;
        }



    }

}
