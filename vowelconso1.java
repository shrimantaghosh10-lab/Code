public class vowelconso1 {
      public static void main(String [] args){
        String s="Shrimanta";
        int vowelc=0;
        int consonantc=0;
        s=s.toLowerCase();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowelc++;
            }
        else if(ch>='a'&& ch<='z'){
                consonantc++;

            }
             
        }
        System.out.println(vowelc);
          System.out.println(consonantc);


    
        
          


    }
   
      }











