package OOPS;

import java.util.Scanner;

public class UserDefineData {
    public static class Student{//kudh ka ek data type
        String name;
        int rno;
        double cgpa;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);//it is also class
         Student s=new Student();//declaration
               s.name="ANuj";
               s.rno=14;
               s.cgpa=8.02;

        Student s1=new Student();
        s1.name="ANUJ1";
        s1.rno=sc.nextInt();
        s1.cgpa=8.13;

        Student s2=new Student();
        s2.name="ANUJ2";
        s2.rno=19;
        s2.cgpa=8.7;


        System.out.print(s1.name+" "+s1.rno+" "+s1.cgpa+" ");
        s1.name="Anuj4";
        System.out.print(s1.name+" "+s1.rno+" "+s1.cgpa);
    }

}
