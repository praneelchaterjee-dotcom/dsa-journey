import java.util.Scanner;

public class revDigits {
    static int rev(int num){
        int rev=0;
        while(num>0){
            rev = (rev*10)+(num%10);
            num/=10;
        }
        return rev;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value: ");
        int n = sc.nextInt();
        System.out.println("The reverse of the number is: "+rev(n));
        sc.close();
    }
}
