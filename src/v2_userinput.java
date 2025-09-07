
import java.util.Scanner;

public class v2_userinput {
    public static void main(String[] args) {
    Scanner scanner=new Scanner(System.in);
    
    System.out.println("please give inout it is requred");
    String name= scanner.nextLine();//since we can take input like this but it will not store in memory rater it will sotore in cash memory
    int age =scanner.nextInt();//so we need to store that in out memory by veriable 
        System.out.println("thank you "+name+"and the age "+age);
        // there is some problem in java which we r now discussing 
        // there s a issue it occer when frst integer or duble is taken and then string is taken 
        scanner.nextLine();
        String address=scanner.nextLine();
        System.out.println("you live  in " +address );
    
    scanner.close();    
    }
}
