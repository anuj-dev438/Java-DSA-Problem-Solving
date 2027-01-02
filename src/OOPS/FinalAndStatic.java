package OOPS;

class Cricketer{
     final String country="India";
    int runs;
    String name;
    double avg;

    void print(){
        System.out.println(runs+" "+name+" "+avg);
    }

    static void greet(){
        System.out.println("I only belive in jhasi bhai ");
    }
}


public class FinalAndStatic {
    public static void main(String[] args){

        Cricketer c1=new Cricketer();
        //c1.country="England"; error occur
        System.out.println(c1.country);
        Cricketer c2=new Cricketer();
      //  c1.country="India";

        System.out.println(c2.country);
fun();
    }
    private static void fun(){
        System.out.println("Hello Anuj");
    }


}
