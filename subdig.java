public class subdig {
    public static int substring(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
            if(Character.isDigit(str.charAt(i))){
                int start=i;
                 while(i<str.length()&&Character.isDigit(str.charAt(i))){
                i++;
            }
            int end=i-1;

            boolean left=start>0 && !Character.isDigit(str.charAt(start-1));
            boolean right=end<str.length()-1 && !Character.isDigit(str.charAt(end+1));

            if(left&&right){
                System.out.println(str.substring(start, end+1));
                count++;
            }
            }
           
        }
        return count;
    }
    public static void main(String args[]){
        String str="a123b56c789d0e";
        System.out.println(substring(str));
    }
    
}
