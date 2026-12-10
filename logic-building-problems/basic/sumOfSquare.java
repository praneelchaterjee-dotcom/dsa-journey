import java.util.Scanner;

public class sumOfSquare {
    static int sumsq(int a) {
        if (a == 1) {
            return 1;
        } else
            return (a * a + sumsq(a - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        System.out.println("The square is: " + sumsq(num));
        sc.close();
    }
}