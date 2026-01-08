import java.util.*;
public class isomorphic {
    public static boolean isomorphic(String s1,String s2){
        HashMap<Character,Character> map=new HashMap<>();
        HashMap<Character,Character> map1=new HashMap<>();
        if(s1.length()!=s2.length()){
            return false;

        }
        for(int i=0;i<s1.length();i++){
            char ch1=s1.charAt(i);
            char ch2=s2.charAt(i);
            if(map.containsKey(ch1)){
                if(map.get(ch1)!=ch2){
                    return false;
                }
                else{
                    map.put(ch1,ch2);
                }
            }

            if(map1.containsKey(ch2)){
                if(map.get(ch2)!=ch1){
                    return false;
                }
                else{
                    map1.put(ch2,ch1);
                }
            }
        }
        return true;

    }
    public static void main(String [] args){
        String s1="aab";
        String s2="xxo";
        isomorphic(s1, s2);
    }
    
}
