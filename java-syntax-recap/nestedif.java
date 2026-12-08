public class nestedif {
    public static void main(String[] args){
        int i = 12;
        if(i%2==0){
            System.out.println("Number is even");
            if(i%3==0){
                System.out.println("Number is divisible by 3");
            }
        }
    }
}
