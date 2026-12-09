import java.util.Scanner;
public class naturalSum {
    static void sum(int num){
        int sum = (num*(num+1))/2;
        System.out.println(sum);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of a natural digits: ");
        int n = sc.nextInt();
        sum(n);
        sc.close();
    }
}
