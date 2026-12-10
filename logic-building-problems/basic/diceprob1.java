import java.util.Scanner;

public class diceprob1 {
    static int find(int num){
        switch(num){
            case 1: 
                return 6;
            case 2:
                return 5;
            case 3: 
                return 4;
            case 4:
                return 3;
            case 5:
                return 2;
            case 6:
                return 1;
            default:
                System.out.println("Invalid input!");
                return -1;
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter face(1-6): ");
        int n = sc.nextInt();
        System.out.println("The opposite face is: "+find(n));
        sc.close();
    }

}
