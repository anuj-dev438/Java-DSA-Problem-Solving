package Recursion;

public class TowerOfHanoi {
    public static void main(String[] args){
  hanoi(5,'A','B','C');
//key concept of the question
//        n - 1 disks from A to B via C
//
//        largest disk from A to C
//
//        n - 1 disks from B to C via A

    }
    private static void hanoi(int n,char a,char b,char c){
       if(n==0) return ;

        //n-1 disk from A To B via c
       hanoi(n-1,a,c,b);
       //largest from A to C
        System.out.println(a+"->"+c);

        //n-1 disks from B to C via A
        hanoi(n-1,b,a,c);

    }


}
