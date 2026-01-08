import java.util.*;
public class nonrepeating {
    public static int repeat(String str){
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }
            else{
                map.put(ch,1);
            }
        }
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(map.get(ch)==1){
                return ch;
            }
        }
        return  -1;
        
    }
    public static void main(String [] args){
        String str="sswaaj";
        int result=repeat(str);
        System.out.println((char)result);
    }
    
}
