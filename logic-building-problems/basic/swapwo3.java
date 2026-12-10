import java.util.Scanner;

public class swapwo3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int a = sc.nextInt();
        int b =  sc.nextInt();
        System.out.println("a = "+a+" b = "+b);
        a+=b;
        b=a-b;
        a-=b;
        System.out.println("a = "+a+" b = "+b);
        sc.close();
    }
}
