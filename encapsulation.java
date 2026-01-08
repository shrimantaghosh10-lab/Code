class student{
     private String name;
  

 public void  setname(String n){
      name=n;
   }

   public String getname(){
    return name;
   }
}
 public class encapsulation{

    public static void main(String [] args){
        student s=new student();
        
        s.setname("simu");
        System.out.println(s.getname());
    }

}