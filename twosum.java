import java.util.*;
public class twosum {
    public static int[] twosum(int arr[],int target){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int need=target-arr[i];
            if(map.containsKey(need)){
                return new int[] {map.get(need),i};
            }
            else{
                map.put(arr[i],i);
            }

        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args){
        int arr[]={2,7,8,9};
        int target=9;
       int result[]=twosum(arr,target);
       System.err.println(result[0]+" "+result[1]);
    }
    
}
