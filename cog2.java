import java.util.*;
public class cog2 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int pizza=sc.nextInt();
        int puff=sc.nextInt();
        int cold=sc.nextInt();

        System.err.println("enter the nos");
        int pb=sc.nextInt();
        int pub=sc.nextInt();
        int cb=sc.nextInt();

        int totalprice=((pizza*pb)+(puff*pub)+(cold*cb));
System.out.println(totalprice);
    }
    
}
