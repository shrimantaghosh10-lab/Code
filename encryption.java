public class encryption {
    public static void main(String [] args){
        String str="abc";
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            int shift=i+1;
            char encryptedchar=(char)(ch+shift);
            sb.append(encryptedchar);
        }
        System.out.println("the ans is"+" =" +sb.toString());
    }
    
}
