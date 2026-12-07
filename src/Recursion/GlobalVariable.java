package Recursion;

public class GlobalVariable {

    static  int x=11;  //global variable
    public static void main(String[] args){
        x=10; // local variable
       // fun();
        System.out.println(x);
        int x=12;
        System.out.println(x);
        //local variable preference is greater than global variable
    }
    public static void fun(){
        x=20;
    }
}
