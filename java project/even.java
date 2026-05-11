import java.util.Scanner;
class Even{
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter the numer");
        int num = sc.nextInt();

        for(int i=0; i<=num; i++){
            if(num%2==0){
                System.out.println(i+"");
            }
        }
    }
}