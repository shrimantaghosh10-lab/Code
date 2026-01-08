import java.util.*;
public class cog7 {
    public static void  salary(float r,int s){
        if(s<=0){
            System.out.print("invalid input");

        }
        else if(r>5){
            System.out.print("Invaled input");
        }
        else {
            if(r >= 1 && r <= 3){
                s=s+((s*10)/100);
            }
            else if(r >= 3.1 && r <= 4){
                s=s+((s*25)/100);


            }
            else if(r >= 4.1 && r <= 5){
                s=s+((s*30)/100);
            }
            System.out.println(s);
        }


    }
    
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int s=sc.nextInt();
        float r=sc.nextFloat();
        salary(r,s);
    }
}
