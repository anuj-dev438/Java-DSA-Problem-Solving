public class ReverseStringBuilder{
    public static void main(String[] args){
        String s ="Aastha";
        StringBuilder sb =new StringBuilder(s);
        //sb.reverse
        //collection.sort(sb)
//        int i =0, j=sb.length()-1;//does not work
//        while(i<=j){
//            char temp1 = sb.charAt(i);
//            char temp2 = sb.charAt(j);
//            i++;
//            j--;


        //}
         sb.deleteCharAt(1);
            sb.insert(1,'u');
            sb.delete(3,5);
        System.out.println(sb);
    }
}