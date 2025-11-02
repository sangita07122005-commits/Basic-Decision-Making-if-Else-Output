//WAP program to input basic salary of an employee and
//calculate gross salary according to given conditions.
//Basic Salary <= 10000 : HRA = 20%, DA = 80%.
//Basic Salary is between 10001 to 20000 : HRA = 25%, DA = 90%.
//Basic Salary >= 20001 : HRA = 30%, DA = 95%.

package Code;
import java.util.Scanner;
public class GrossSalary {
    public static void main(String[] args) {
        Scanner Salary=new Scanner(System.in);

        System.out.println("enter the basic salary :");
        int BasicSalary=Salary.nextInt();

        float GrossSalary=0.0f;


        if(BasicSalary<=10000){
          GrossSalary = BasicSalary * 0.2f + BasicSalary * 0.8f;
        }
        else if(10001<=20000){
            GrossSalary = BasicSalary * 0.25f + BasicSalary * 0.9f;

        }
        else{
            GrossSalary = BasicSalary * 0.3f + BasicSalary * 0.95f;
        }
        System.out.println("total salary :" + (BasicSalary + GrossSalary));

    }
}
