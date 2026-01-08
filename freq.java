
import java.util.*;
public class freq {
    public static int freq(String str){
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }
            else{
                map.put(ch,1);
            }
        }
        int oddcount=0;
        int evencount=0;

        for(char key: map.keySet()){
            int count=map.get(key);
            if(count%2==0){
              
                evencount=Math.min(evencount,count);
            }
            else{
                
                oddcount=Math.max(oddcount,count);
            }
           

        }
        int diff=Math.abs(evencount-oddcount);
        return diff;

    }
    public static void main(String [] args){
        String str="aartfu";
        System.out.println(freq(str));
    }
    
}
