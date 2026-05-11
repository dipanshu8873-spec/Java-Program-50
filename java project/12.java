import java.util.Scanner;

class EvenSeries{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter value of n");
        n = sc.nextInt();

        for(int i=2; i<=n; i=i+2){
            System.out.print(i+"");
        }

    }
}