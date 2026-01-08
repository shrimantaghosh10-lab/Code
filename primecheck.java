public class primecheck {
    public static void main(String [] args){
        int n=17;
        int count=0;
       if(n<=1){
        System.out.println("not a prime no");
       }
       else{
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
       }
        if(count == 2){
            System.out.println("this is a prime no");
        }
        else{
            System.out.println("not a prime no");
        }
    }
    
}
