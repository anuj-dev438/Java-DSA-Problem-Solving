public class Ques1{
    public static void main(String[] args){
        int[] arr={8,4,5,6,7,2};
        print(arr);
        for (int i = 0; i < arr.length; i++) {
            if(i%2==1) arr[i] *=2;

            else arr[i]*=10;
        }
        print(arr);
    }
    public static void print(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+ " ");

        }
        System.out.println();
    }
}


