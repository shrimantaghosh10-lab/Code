import java.util.*;
public class longestsub {
    public static int longest(String str){
        int n=str.length();
        int left=0;
        int right=0;
        int maxlen=0;
        ArrayList<Character>list=new ArrayList<>();
        while(right<n){
            char ch=str.charAt(right);

            while(list.contains(ch)){
                list.remove((Character) str.charAt(left));
                left++;

            }

            list.add(ch);
            maxlen=Math.max(maxlen,right-left+1);
            right++;
        }
        return maxlen;
    }
    public static void main(String [] args){
        String str="abcabcbb";
        System.out.println(longest(str));
    }
    
}
