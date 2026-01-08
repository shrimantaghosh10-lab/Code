public class leftrotatebyone {
    public static int [] arr(int [] arr){
        int temp=arr[0];
        for(int i=1;i<arr.length;i++){
            arr[i-1]=arr[i];
            
        }
        arr[arr.length-1]=temp;
        return arr;
    }
    public static void main(String [] args){
        int arr[]={1,2,3,4};
        int[] result=arr(arr);
        for(int num:result){
            System.out.print(num+" ");
        }
    }
    
}
