public class accen1 {


    public static int  ratEat(int n,int unit,int [] arr){
        int req=n*unit;
        int sum=0;
        int housecount=0;

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            housecount++;

            if(sum>=req){
                return housecount;
            }

        }
        return -1;
    }

    public static void main(String [] args){
        int n=7;
        int unit=2;
        int arr []={2,8,3,5,7,4,1,2};
        int result=ratEat(n,unit,arr);

        if(result!=-1){
            System.out.println("the min house rwq is" +" "+result);

        }

        else{
            System.out.println("not enough food is present");
        }

    }
    
}
