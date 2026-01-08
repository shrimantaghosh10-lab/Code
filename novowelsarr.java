import java.util.*;

public class novowelsarr {
    public static int novol(String []arr){
        
        int maxconsonant=0;
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            StringBuilder sb=new StringBuilder();
            for(int j=0;j<str.length();j++){
                char ch=str.charAt(j);
                if(ch!='a'&& ch!='e'&&ch!='i'&&ch!='o'&&ch!='u'){
                    sb.append(ch);


                }
            }
            String res=sb.toString();
            int val=res.length();
            if(val>maxconsonant){
                maxconsonant=val;
            }
        }
        return factorial(maxconsonant);
    }
    public static int factorial(int maxconsonant){
        if(maxconsonant==0){
            return 0;
        }
        
        int fact=1;
        for(int i=1;i<=maxconsonant;i++){
            fact=fact*i;
        }
        return fact;

    }
    public static void main(String [] args){
        String [] arr={"hello","aei","world"};
        System.out.println(novol(arr));

    }
    
}
