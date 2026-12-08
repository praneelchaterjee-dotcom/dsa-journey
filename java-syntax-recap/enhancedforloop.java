
public class enhancedforloop {
    public static void main(String[] args){
        String[] names= {"Praneel", "Koyel"};
        //this if for each loop similar to how for loop appears to work in python
        /*for (dataType variable : arrayOrCollection) 
        {code to be executed } */
        // The enhanced for loop simplifies array and collection traversal without explicitly managing an index. 
        for(String name : names){
            System.out.println("Names : "+name);
        }
    }
}
    