import java.util.Scanner;

public class fact{
    static int facto(int n){
        if(n==1 || n==0)
            return 1;
        return n*facto(n-1);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println("The factorial is : "+facto(n));
        sc.close();
    }
}