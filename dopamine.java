import java.util.*;
public class dopamine {
    public static String dopamine(int arr[],int l, int r){
        int level=0;
        int minlevel=0;
        int maxlevel=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=l && arr[i]<=r){
                level++;

            }
            else {
                level--;

            }
            if(level>maxlevel){
            maxlevel=level;

        }
        else if(minlevel>level){
            minlevel=level;

        }

        }
        return minlevel+" "+maxlevel;
        

    }
    public static void main(String [] args){
        int arr[]={1,2,3,45,67};
        int l=1;
        int r=3;
        System.out.print(dopamine(arr,l,r));
    }

    
}
