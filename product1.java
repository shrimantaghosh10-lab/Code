public class product1 {
    public static int [] product(int arr[]){
        
        int res[]=new int[arr.length];
        int left=1;
        for(int i=0;i<arr.length;i++){
            res[i]=left;
            left*=arr[i];

        }
        int right=1;
        for(int i=arr.length-1;i>=0;i--){
            res[i]=res[i]*right;
            right=right*arr[i];


        }
        return res;
    }
    public static void main(String [] args){
        int arr[]={1,2,3,4};
        int[] ans=product(arr);
        for(int num:ans){
        System.out.print(num+" ");
        }

    }
    
}
