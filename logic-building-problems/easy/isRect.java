import java.util.Scanner;

public class isRect{
    static void add(int[] arr){
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<2;i++){
            arr[i] = sc.nextInt();
        }
        sc.close();
    }

    static boolean isRecta(int[] l1, int[] r1, int[] l2, int[] r2){
        if(l1[0]>r2[0] || l2[0]>r1[0])
            return false;
        if(l1[1]<r2[1] || l2[1]<r1[1])
            return false;
        return true;
    }


    public static void main(String[] args){
        System.out.println("Enter values of rectangle");
        int[] l1 = new int[2];
        add(l1);
    }
}