public class count {
    public static int greater(int [] arr){
        int count=0;
        for(int i=1;i<arr.length-1;i++){
            boolean leftgreater=false;
            boolean rightgreater=false;
            for(int j=0;j<i;j++){
                if(arr[j]>arr[i]){
                    leftgreater=true;
                }
            }

            for(int k=i+1;k<arr.length;k++){
                if(arr[k]>arr[i]){
                    rightgreater=true;
                }

            }
            if(leftgreater&&rightgreater){
                count++;
            
        }
            
        }
        return count;
        
    }
    public static void main(String [] args){
        int arr[]={5,3,8,6,2,7};
        System.out.println(greater(arr));
    }
}
