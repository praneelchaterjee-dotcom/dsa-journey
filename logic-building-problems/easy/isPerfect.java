import java.util.Scanner;

public class isPerfect {
    static boolean isPer(int a){
        int check=0;
        for(int i=1; i<a;i++){
            if(a%i==0)
                check+=i;
        }
        return (check==a)? true: false;
    }

    static void  isPer2(int a){
        int sum = 1;
        for(int i=2;i<=Math.sqrt(a);i++){
            if(a%i==0){
                sum=sum+i+(a/i);
            }
        }
        if(sum==a)
            System.out.println("The number is perfect!");
        else
            System.out.println("The number is not perfect!");  
    }   

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        if(isPer(n))
            System.out.println("The number is perfect!");
        else
            System.out.println("The number is not perfect!");
        isPer2(n);
        sc.close();
    }
}
