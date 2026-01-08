import java.util.*;
public class majority {
    public static int majority(int[] arr){
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }

        for(int key:map.keySet()){
            if(map.get(key)>n/2){
                return key;
            }
        }
        return -1;
        
    }
    public static void main(String [] args){
        int arr[]={7,7,5,7,1,2,7,7};
        System.out.println(majority(arr));
    }
    
}
