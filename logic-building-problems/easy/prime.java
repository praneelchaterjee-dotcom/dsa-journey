import java.util.Scanner;

public class prime {
    static boolean primenum(int num){
        if(num==1 || num==0)
        return false;
        for(int i=2;i<num;i++){
            if(num%i==0)
                return false;
        }
        return true;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(primenum(n));
        sc.close();
    }
}
