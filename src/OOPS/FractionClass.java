package OOPS;

class Fraction{

    int num;
    int dem;
    Fraction(int num,int dem){
       this.num=num;
       this.dem=dem;
       simplify();
    }
    void print() {
        System.out.println(num + "/" + dem);
        simplify();
    }
    void add(Fraction f){
        num=num*f.dem+dem*f.num;
        dem*=f.dem;
        simplify();
    }

    void simplify(){
    int gcd=hcf(num,dem);
        num= num/gcd;
        dem=dem/gcd;


    }
    int hcf(int a,int b){
        if(a==0) return b;
        return hcf(b%a,a);
    }

}

public class FractionClass {
    public static void main(String[] args) {
        Fraction f1 = new Fraction(3, -7);
        f1.print();
        Fraction f2 = new Fraction(2, 5);
        f2.add(f1);
        f1.print(); f2.print();
        Fraction f3=new Fraction(50,100);
        f3.print();
    }
}
