import java.util.HashMap;
public class stringman {
    public static void main(String [] args){
        String str="aabbbccccd";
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
      for(char key:map.keySet()){
    
        if(map.get(key)>1){
            System.out.println(key);
        }
      }
     


    }
    
}
