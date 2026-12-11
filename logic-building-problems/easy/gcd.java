import java.util.Scanner;

public class gcd {
    static int gcd1(int a, int b){
        int min = (a<b)?a:b;
        int gcd = 0;
        for(int i=1;i<min;i++){
            if(a%i==0 && b%i==0){
                if(i>gcd)
                    gcd = i;
            }
        }
        return gcd;
    }

    static int gcd2(int a, int b){
        if(a==0)
            return b;
        if(b==0)
            return a;

        if(a==b)
            return a;
        if(a>b)
            return gcd2(a-b,b);
        return gcd2(a, b-a);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("The gcd using loops: "+gcd1(x, y));
        System.out.println("The gcd using Euclidean Algorithm using Subtraction: "+gcd2(x, y));
        sc.close();
    }
    
}
