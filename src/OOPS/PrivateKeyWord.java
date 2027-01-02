package OOPS;

//data hideing is called incapsulation
 class Students{
    String name;
    private int rno;
    double cgpa;
    void print(){//getter

        System.out.println(name+" "+cgpa+" "+rno);
    }


    int getRno(){
        return rno;
    }

    void setRno(int x){
        rno=x;

    }

//    public void p(){
//       print();
//    }
}
public class PrivateKeyWord {

    public static void main(String[] args){
  Students s1=new Students();
  //s1.rno=12;
        s1.print();
        s1.cgpa=8.02;
        s1.name="ANUJ BHAI";
        s1.setRno(14);
        //s1.p();
        System.out.println(s1.getRno());
    }
}
