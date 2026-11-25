public class StringOperator{
    public static boolean euals(String s1,String s2){
        if(s1.length()!=s2.length()) return false;
        for (int i = 0; i < s1.length(); i++) {
            if(s1.charAt(i)!=s2.charAt(i)) return false;
            
        }
        return true;
    }
public static void main (String[] args){
//    String s1="ANUJ";
//    String s2 = "ANUJ";
//    System.out.println(s1==s2);//true
    String s1=new String("ANUJ");
    String s2 =new String("Anuj");
    System.out.println(s1.equals(s2) );
}
}
