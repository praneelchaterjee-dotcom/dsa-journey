import java.util.Scanner;

public class power {
    static boolean findPower(int x, int y){
        int count =1;
        if(x==1)
            if(y!=1)
                return false;
        if(y==1)
            return true;
        while(count<=y){
            count*=x;
            if(count==y)
                return true;
        }
        return false;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println(findPower(x, y));
        sc.close();
    }
}
