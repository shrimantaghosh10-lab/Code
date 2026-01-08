// import java.util.*;
// public class xtothepowern {

//     public static int xP(int x,int n){
//         if(n==0) return 1;
//         if(n==1)return x;
//         return x*xP(x,n-1);
//     }
//     public static void main(String [] args){
        
//         System.out.print(xP(3,3));
//     }
// }


import java.util.*;
public class xtothepowern{
public static void main(String[] args){
    int num=3;
    int power=3;
    
    int result=1;
    for(int i=1;i<=power;i++){
        result*=num;
   
}
System.out.println(result);
}
}