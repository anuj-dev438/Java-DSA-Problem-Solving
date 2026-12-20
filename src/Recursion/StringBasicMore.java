package Recursion;

import java.util.ArrayList;

public class StringBasicMore {
    public static void main(String[] args){
        String s="Rambabu";
        change(s);

        System.out.println(s);

        String[] arr={"Santosh","Krish","Hemant","Preet"};
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i]+" ");
//        }




        ArrayList<String> al=new ArrayList<>();
        al.add("Shravani");
        al.add("Umang");
        al.add("Ayan");
        al.add("Shelly");
        al.add("Riya");
        System.out.println(al);

        change2(al);
        System.out.println(al);
    }
    private static void change2(ArrayList<String> al){
        al.add("Bhaiyo ke bhai anuj bhai ");
    }




    private static void change(String s){
        s="kambabu";
    }
}
