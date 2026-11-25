
public class StringBuilder1 {
    public static void main(String[] args) {

        // ArrayList<Character> str = new ArrayList<>();

        StringBuilder sb = new StringBuilder();
        System.out.println(sb.length()+" "+ sb.capacity());

        sb.append("Kumar");

        System.out.println(sb.length()+" "+ sb.capacity());
        System.out.println(sb);
        sb.setCharAt(1,'B');
        System.out.println(sb);
        String t = sb.toString();
        System.out.println(t);
    }
}
