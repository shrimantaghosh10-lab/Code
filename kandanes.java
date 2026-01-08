public class kandanes {
    public static int maxsum(int arr[]){
        int sum=arr[0];
        int maxsum=arr[0];
        for(int i=1;i<arr.length;i++){
            sum=Math.max(arr[i],sum+arr[i]);
            maxsum=Math.max(sum,maxsum);

        }
        return maxsum;
    }
    public static void main(String [] args){
        int arr[]={1,2,-1,4,5};
        System.err.println(maxsum(arr));
    }
    
}
