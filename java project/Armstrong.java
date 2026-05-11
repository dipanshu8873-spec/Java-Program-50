import java.util.Scanner;
class Armstrong{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n, rem, sum = 0, temp;
        System.out.print("Enter a number");
        n = sc.nextInt();

        temp = n;
        while(n>0){
            rem = n%10;
            sum = sum +(rem*rem*rem);
            n = n/10;

        }
        if(sum==temp){
            System.out.println("Armstrong Number");
        }else{
            System.out.println("not Armstrong Number");
        }
    }
}