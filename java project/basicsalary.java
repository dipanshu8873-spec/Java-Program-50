import java.util.Scanner;
class Salary{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        double basic , hra, da, ta, pf, total;

        System.out.print("Enter basic salary");
        basic = sc.nextDouble();

        System.out.print("Enter hra");
         hra = sc.nextDouble();

        System.out.print("Enter da");
         da = sc.nextDouble();

        System.out.print("Enter ta");
         ta = sc.nextDouble();

        System.out.print("Enter pf (Deduction):");
        pf = sc.nextDouble();

        total = basic+hra+da+ta-pf;
        System.out.println("Total Salary"+total);





        
    }
}