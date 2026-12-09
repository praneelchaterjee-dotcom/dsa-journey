public class method{
    //user defined instance method
    public void printMessage(){
        System.out.println("Hello World");
    }

    public static void main(String[] args){
        method obj = new method();
        //creating an object

        obj.printMessage();
        //calling the method
    }
}