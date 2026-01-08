public class smallest {
    public static void main(String [] args){
        int arr[]={3,1,4,5};
        int smallest=arr[0];
        for(int i=0;i<arr.length;i++){
           
            if(smallest>arr[i]){
                smallest=arr[i];
            }

        }
        System.out.println(smallest);
    }
    
}
