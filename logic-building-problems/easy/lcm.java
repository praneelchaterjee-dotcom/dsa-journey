import java.util.Scanner;

public class lcm{
    static int lcm1(int a, int b){
        if(a==0 || b==0)
            return 0;
        int max = a>b?a:b;
        int min = a+b-max;
        for(int i=max;i<= a*b;i+=max){
            if(i%min==0)
                return i;
        }
        return a*b;
    }

    static int gcd(int a, int b) {
        return (b == 0) ? a : gcd(b, a % b);
    }

    static int lcm2(int a, int b){
        return (a / gcd(a, b)) * b;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("The lcm using loops: "+lcm1(x, y));
        System.out.println("The lcm using gcd lcm: "+lcm2(x, y));
        sc.close();
    }
}