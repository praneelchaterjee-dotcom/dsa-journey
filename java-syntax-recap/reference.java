import java.io.*;

class Demo{
    int x=10;
    int display(){
        System.out.println("x = "+x);
        return 0;
    }
}

class Main{
    public static void main(String[] args){
        Demo d1 = new Demo();   /* When we create an object of demo class new DEMO();, the default constructor is called and returns a reference of the object, and simply this reference will be stored to the reference variable D1 (As we know that associativity is Right-hand side to left-hand side).prints  Demo@7344699f*/
        System.out.println(d1); /* The value of a reference variable is a reference. When we attempt to print the value of a reference variable, the output contains the name of the class which has been instantiated concatenated by @ and the hash code created for it by Java: the string Demo@214c265e tells us that the given variable is of type Name and its hexadecimal format of hash code is 214c265e. */


        System.out.println(d1.display()); /* At this point we will access the methods display() of the class demo using our custom reference variable that we created. prints x = 10 and 0*/
    }
}