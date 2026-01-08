import java.util.*;

public class vowelcount {
    public static int vol(String str){
        int n=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                n++;
            }
        }
        return factorial(n);
    }

    public static int  factorial(int n){
        if(n==0){
            return 0;
        }
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;

        }
        return fact;

    }

    public static void main(String [] args){
        String str="hello";
        System.out.print(vol(str));
    }
    
}
