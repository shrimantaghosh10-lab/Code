public class equalarr {
    public static boolean el(int a[],int b[]){
       
        for(int i=0;i<a.length;i++){
            if(a[i]!=b[i]){
                return false;
            }
            
        }
        return true;
    }
    public static void main(String [] args){
        int a[]={1,2,3};
        int b[]={1,2,4};
        if(el(a,b)){
            System.out.println("eqal");
        }
        else{
        System.out.println("not");
        }
    }
    
}
