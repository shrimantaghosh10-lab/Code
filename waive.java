import java.util.*;
public class waive {
    public static int waive(int arr[]){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);

            }
            else{
                map.put(arr[i],1);
            }
        }
        Integer  min=null;
        for(int key:map.keySet()){
           if(key>0&& map.get(key)==1){
            if(min==null||key<min)
             min=Math.min(key, min);
            

           }
        }
        

        
        return -1;
        
         

    }
    public static void main(String [] args){
        int arr[]={-1,1,3,1,2,3,4,3,4,5};
        System.out.println(waive(arr));
    }
    
}
