import java.util.*;
public class Solution{
    public static void main(String[] args){
        String messege=greet("sneha");
        System.out.println(messege);
        
    }
        static String greet(String name){
        String greeting="hello" +name;
        return greeting;
    }
}