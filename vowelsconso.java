import java.util.*;
public class vowelsconso {
    public static void main(String [] args){
        Scanner str=new Scanner(System.in);
        System.out.println("enter the string");
        String ip=str.nextLine();
        ip=ip.toLowerCase();
        int vowels=0;
        int consonant=0;
        for(int i=0;i<ip.length();i++){
            char ch=ip.charAt(i);
            if(ch>='a' && ch<='z'){
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                    vowels++;
              
                }
                else{
                    consonant++;
                }
            }
        }
        System.out.println(vowels);
        System.out.println(consonant);
    }
    
}
