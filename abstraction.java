 abstract class animal{
    abstract void sound();

    void sleep(){
        System.out.println("sleeping");
    }

}

class dog extends animal{

    void sound(){
        System.out.println("barking");
    }

}
public class abstraction {

    public static void main(String [] args){
        dog a =new dog();
        a.sleep();
        a.sound();

    }
    
}
