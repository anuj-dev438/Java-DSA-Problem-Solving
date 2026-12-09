package Recursion;

import java.util.Scanner;

public class FunctionCalling {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n =sc.nextInt();

ajay(5);
    }
//Oton
//    public static void ajay(int n){
//        if(n==0) return;
//
//        ajay(n-1);
//        System.out.print(n+" ");
//    }


    //decreasing then increasing
    public static void ajay(int n){
        if(n==0) return;
        System.out.print(n+" ");
        ajay(n-1);
        if(n==1) return;
        System.out.print(n+" ");
    }

    //Nto 0
//    public static void ajay(int n){
//        if(n==2) return;
//        System.out.println(n);
//        ajay(n-1);
//    }

}
