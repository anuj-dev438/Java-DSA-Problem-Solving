package OOPS;

public class PassingClassesTomethod {
    public static class Car{
    int seats;
    String name;
    double length;
    String type;
    void print(){
        System.out.println(seats+" "+name+" "+length+" "+type+" ");
    }


    }

    public static void main(String[] args){
  Car s=new Car();
  s.length=3855;
  s.name="Maruti suzuki";
  s.seats=5;
  s.type="SUV";

  change(s);
        System.out.println(s.seats);
        s.print();
    }
    private static void change(Car s){
      s.seats=4;
    }
}
