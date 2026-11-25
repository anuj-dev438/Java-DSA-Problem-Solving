public class productArray {
    public static void main(String[] args){
        int[] arr={7,8,3};
       int mul=1;
        for (int i = 0; i < arr.length; i++) {
            mul *= arr[i];
        }
        System.out.println(mul);
    }
}
