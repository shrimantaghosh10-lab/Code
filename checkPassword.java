public class checkPassword {

     public static int checkPassword(char str[],int n){
        if(n<4){
            return 0;
        }
        if(Character.isDigit(str[0])){
            return 0;
        }

        boolean hasDigit=false;
        boolean hasCapital=false;
        for(int i=0;i<str.length;i++){
            char ch=str[i];
            if(ch==' '||ch=='/'){
                return 0;
            }
            if(Character.isDigit(ch))hasDigit=true;
            if(Character.isUpperCase(ch))hasCapital=true;

        }
        if(hasDigit&&hasCapital){
            return 1;
        }
        return 0;
     }
    public static void main(String [] args){
        String password="A1bc";
        int result=checkPassword(password.toCharArray(),password.length());
        System.out.println(result);

    }
    
}
