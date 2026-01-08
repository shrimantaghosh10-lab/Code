import java.util.*;
public class majorityelement {
    public static int majorityele(int [] arr){
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        for(int num:map.keySet()){
            if(map.get(num)>n/2){
                return num;
            }
        }
        return -1;
        
       

    }
     public static void main(String [] args){
        int arr[]={7,7,7,1,0};
        System.out.print(majorityele(arr));
            
        }
}
