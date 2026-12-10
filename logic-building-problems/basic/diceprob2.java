import java.util.Scanner;
public class diceprob2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter face(1-6): ");
        int n = sc.nextInt();
        if(n>=1 && n<=6)
        System.out.println("The opposite face is: "+(7-n));
        else
        System.out.println("Invalid input!");
        sc.close();
    }
}
