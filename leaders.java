import java.util.*;

public class leaders {
    public static List<Integer> leaders(int arr[]){
        ArrayList<Integer> list=new ArrayList<>();
        int max= arr[arr.length-1];
        list.add(max);
        for(int i=arr.length-2;i>=0;i--){
        if(arr[i]>=max){
            list.add(arr[i]);
            max=arr[i];
        }
       }
       Collections.reverse(list);
       return list;
      

    }
public static void main(String [] args){
    int arr[]={16,17,4,3,5,2};System.err.println(leaders(arr));
}
    
}
