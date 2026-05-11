import java.util.Scanner;
class SumSeries{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n, sum = 0;

        System.out.print("Enter the value of n");
        n = sc.nextInt();

        for(int i =0; i<=n; i++){
            sum = sum+i;

        }
        System.out.println("Sum"+sum);
    }
}