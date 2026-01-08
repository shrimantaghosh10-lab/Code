public class minsumsubarray {
    public static void main(String [] args){
        int nums[]={2,1,5,1,3,2};
        int sum=0;
        int k=3;
        for(int i=0;i<k;i++){
            sum+=nums[i];


        }
        int minsum=sum;
        for(int i=k;i<nums.length;i++){
            sum=sum+nums[i]-nums[i-k];
            minsum=Math.min(minsum,sum);
        }
        System.out.print(minsum);
    }
    
}
