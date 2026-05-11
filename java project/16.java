import java.util.Scanner;
class Series{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.print("Enter n");
        n= sc.nextInt();

        for(int i=1; i<=n; i++){
            System.out.print(i+"/"+(i+1)+"");
        }
    }
}