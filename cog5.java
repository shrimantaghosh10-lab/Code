import java.util.*;
public class cog5 {
   
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int cse=sc.nextInt();
         int ece=sc.nextInt();
          int mech=sc.nextInt();
          if(cse>ece && cse>mech){
            System.out.print("cse");

          }
          else if(ece>cse &&ece>mech){
            System.out.print("ece");

          }
          else if(mech>cse&&mech>ece){
            System.out.println("mech");
          }
          if(cse<0||ece<0||mech<0){
            System.out.println("Invalid input");
          }
          else if(cse==ece&&ece==mech){
            System.out.println("no dept");
          }



    }
    
}
