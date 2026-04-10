import java.util.Scanner;
public class Fruit{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter fruit name");
        String fruit= in.next();
        switch (fruit) {
            case "mango":
                System.out.println("king of fruit");
                 break;
            case "Apple":
                System.out.println("Dava of fruit");
                 break;
            case "Banana":
                System.out.println("protein of fruit");
                 break;
            default:
                System.out.println("pleae Enter valid name");
                    
                    }
    }
}