package OOPS;

class ComplexNumberclass{
    int x;
    int y;

    ComplexNumberclass(int x,int y){
        this.x=x;
        this.y=y;
    }
    void print(){
      if(y>=0)  System.out.println(x+" +"+y+"i");
      else System.out.println(x+" -"+(-y)+"i");
    }

    void add (ComplexNumberclass z){
       this.x+=z.x;
       this.y+=z.y;
    }

    void multiply (ComplexNumberclass z){
        this.x+=x*z.x-y*z.y;
        this.y=z.y+y*z.x;
        this.y+=z.y;
    }


}

public class ComplexNumber {
public static void main(String[] args){
ComplexNumberclass z1=new ComplexNumberclass(2,-5);
ComplexNumberclass z2=new ComplexNumberclass(3,4);
z1.print(); z2.print();
//addition
z1.add(z2);
    z1.print();
//multiplication

    z2.multiply(z1);

    z1.print(); z2.print();
}
}
