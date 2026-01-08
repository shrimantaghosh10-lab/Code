public class cog6 {
    public static void main(String [] args){
        int a=2;
        int b=15;
        for(int i=a;i<=b;i++){
            int count=0;
            int div=1;
            while(div<=i){
                if(i%div==0){
                    count ++;
                }
                div++;
            }
            if(count==2){
                System.out.println(i);
            }
        }
       
    }
    
}
