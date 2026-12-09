public class methodcallstack {
    static void A(){
        System.out.println("in method A");
    }
    static void B(){
        A();
        System.out.println("in method B");
    }
    static void C(){
        B();
        System.out.println("in method C");
    }

    public static void main(String[] args){
        C();
    }
}
