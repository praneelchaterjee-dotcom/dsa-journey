import java.util.Scanner;

public class pairCubeCount {
    static int find1(int n){
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=1+1;j<n;j++){
                if((i*i*i)+(j*j*j)==n)
                    count+=2;
            }
        }
        return count;
    }
    
    static int find2(int n){
        int count =0;
        for(int i=1; i<Math.cbrt(n);i++){
            int cb = i*i*i;
            int diff=n-cb;
            int cbdiff = (int) Math.cbrt(diff);
            if(cbdiff*cbdiff*cbdiff==diff)
                count++;
        }
        return count;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println("Number of cubed pairs are:(from nested loop) "+find1(n));
        System.out.println("Number of cubed pairs are:(from different pairs) "+find2(n));
        sc.close();
    }
}
