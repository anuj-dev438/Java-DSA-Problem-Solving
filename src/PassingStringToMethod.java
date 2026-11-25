public class PassingStringToMethod {
    public static void change(String x){
    x="Anuj";
    }
    public static void main(String[] args){
String x="Montu";
change(x);
        System.out.println(x);
    }
}
