import java.util.*;
public class accen2 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
         System.out.println("enter the no of vehicles");
        int v=sc.nextInt();
       
 System.out.println("enter the no of wheels");
        int w=sc.nextInt();
        if(2<=w||w%2==0||v<w){
            System.out.println("Invalid String");
        }
else{
        int tw=(((v*4)-w)/2);

        int fw=v-tw;
        System.out.println(tw);
        System.out.println(fw);
}


    }
    
}
