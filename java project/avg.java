//  class avg {
//     public static void main(String[] args){
//         int num1 = 4;
//         int num2 = 5;
//         int num3 = 6;
//         int avg = (num1+num2+num3)/3;

//         System.out.println("Avg" +avg);
//     }
    
// }

import java.util.Scanner;
class avg{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number");
        int num1 = sc.nextInt();

        System.out.print("Enter second number");
        int num2 = sc.nextInt();

        System.out.print("Enter third number");
        int num3 = sc.nextInt();

        double avg = (num1+num2+num3)/3;

        System.out.println("Avg" +avg);
    }
}

