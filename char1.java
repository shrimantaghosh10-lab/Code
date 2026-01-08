public class char1 {
    public static int a(String [] arr){
        StringBuilder sb=new StringBuilder();
        int max=0;
        for(int i=0;i<arr.length;i++){
            String words=arr[i];
            int j=0;
            while(j<words.length()){
                
                char ch=words.charAt(j);
                if(ch!='a'||ch!='e'||ch!='i'||ch!='o'||ch!='u'){
                    sb.append(ch);
                }
                
            }
          
           int len=sb.length();
           if(len>0){
            int val=fact(len);
            max=Math.max(val,max);
           }
          
        }
        return max;
    }

    public static int fact(int n){
        int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;
        }
        return f;
    }
    public static void main(String [] args){
        String arr[]={"ball","apple","road","queue"};
        System.out.println(a(arr));
    }
    
}
