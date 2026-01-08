public class cog8 {
    public static void main(String [] args){
        int salary=8000;
        double app=3;
        if(salary<1||app<1.0||app>5.0){
            System.out.println("invalid input");
        }
       else  if(app>=1||app<=3){
            salary+=(int) salary*0.1;

        }
         else if(app>=3.1||app<=4){
            salary+=(int) salary*0.4;
         }
         else if
            (app>=4.1||app<=5){
                salary+=(int) salary*30/100;
            }
            System.out.println(salary);
         }

    }
    

