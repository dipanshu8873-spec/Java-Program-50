import java.util.Scanner;
class Palindrome{
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        int n, rev=0, rem, temp;

     System.out.print("Enter a number");
     n = Sc.nextInt();

     temp =n;
     while(n>0){
        rem = n % 10;
        rev = rev*10+rem;
        n = n/10;
     }
     if(temp==rev){
        System.out.println("Palindrome Number");

     }else{
        System.out.println("Not palindrome number");
     }
    }
}