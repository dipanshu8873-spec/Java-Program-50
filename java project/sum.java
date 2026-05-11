// class Sum{
//     public static void main(String[] args){
//         int a=4;
//         int b = 5;
//          int sum=a+b;
//         System.out.println("sum" +sum);
//     }
// }


import java.util.Scanner;
class Sum{
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter first number");
    int num1 = sc.nextInt();

    System.out.print("Enter second number");
    int num2 = sc.nextInt();

    int sum = num1+num2;
    System.out.println("Sum" +sum);




}
}



