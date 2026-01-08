import java.util.*;
public class decimaltobinary {


    public static void main(String [] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter the no");

        int number=scanner.nextInt();
        String result="";
        while(number>0){
            int rem=number%2;
        
            number=number/2;
            result=rem+result;
           
        }
        System.out.println(result);
              

    }
    
}
