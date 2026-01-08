import java.util.*;

public class cog9 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();sc.nextLine();
        if(n<=0 && n>20){
            System.out.print("Invlaid range");

        }
        String[] courses=new String[n];
        for(int i=0;i<n;i++){
            courses[i]=sc.nextLine();

        }
        String search=sc.nextLine();
        boolean found=false;
        for(int i=0;i<n;i++){
        if(courses[i].equalsIgnoreCase(search)){
            found=true;

        }
    }
if(found){
    System.out.print("course is available");
}
else{
    System.out.print("course is not available");
}
    }
    
}
