package OOPS;

public class Constructure {
    public static class Car{
        int seats;
        String name;
        double length;
        Car(){//it is default constructure constructure name depend on the function name

        }
Car(int x,String s,double d){
seats =x;
name=s;
length=d;

}
void print(){
    System.out.println(seats+" "+name+" "+length);
}

    }
    public static void main(String[] args){
Car c1=new Car(5,"Anuj ji",8.02);
        System.out.println(c1.name);
Car c2=new Car(6,"Montu bhai",8.2);
c1.print();

    }
}
