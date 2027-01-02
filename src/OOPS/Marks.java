package OOPS;

import java.util.Arrays;

public class Marks {
    public static class StudentData{
        String name;
        int rno;
        int phyMarks;
        int size;
        int[] marks;
        StudentData(int s){
        marks=new int[s];
        }

        StudentData(int[] s){
            marks= Arrays.copyOf(s,s.length);
        }

    }
    public static void main(String[] args){
           int[] arr={4,7,1,4,8};

        StudentData s1=new StudentData(4);
        s1.marks[0]=40;
        System.out.println(arr[0]);
//        StudentData s2=new StudentData(2);
//        s1.marks[0]=89;
//        s1.marks[1]=90;
//        s1.marks[2]=92;
//        s1.marks[3]=93;
//

    }
}
