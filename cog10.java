import java.util.*;
public class cog10 {
    public static boolean valid(int n){
        Scanner sc=new Scanner(System.in);
        if(n<=0 || n>20){
            System.out.print("invlid range");

        }
        String courses[]=new String[n];
        for(int i=0;i<n;i++){
            courses[i]=sc.nextLine();
        }
        String search=sc.nextLine();
        boolean found=false;
        for(int i=0;i<n;i++){
            if(courses[i].equalsIgnoreCase(search)){
                System.out.print("available");
                found=true;
            }
            
System.out.print("not avail");
        return false;
        
            
                
        
        }

        


    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        valid(n);

    }
}
