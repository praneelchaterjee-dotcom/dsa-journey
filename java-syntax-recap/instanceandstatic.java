public class instanceandstatic {
    //instance method
    int sum(int a, int b){
        return a+b;
    }

    //static method
    static int mult(int a, int b){
        return a*b;
    }

    public static void main(String[] args){
        int a = 10, b = 20;
        instanceandstatic obj = new instanceandstatic();
        
        //calling instance method
        System.out.println(obj.sum(a, b)); //syntax = objectName.methodName()

        //calling static method
        System.out.println(instanceandstatic.mult(a, b)); //syntax = className.methodName() or can be simply called methodName()

        //calling predefined method
        System.out.println(Math.max(a, b));
    }
}
