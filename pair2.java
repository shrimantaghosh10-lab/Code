import java.util.ArrayList;
public class pair2 {
    public static void pair(int [] arr,int k){
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int need=k-arr[i];
            if(list.contains(need)){
                System.out.println(need+" "+arr[i]);
            }
            else{
                list.add(arr[i]);
            }

        }
    }
    public static void main(String [] args){
        int arr[]={2,3,7,8,4,6};
        int k=10;
        pair(arr,k);

    }
    
}
