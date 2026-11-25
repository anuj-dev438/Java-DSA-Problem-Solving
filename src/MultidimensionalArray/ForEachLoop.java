package MultidimensionalArray;

public class ForEachLoop {
    public static void main(String[] args){
        int[][] arr ={{0,3,2,5},{1,5,6,7},{7,50,92,12}};
for(int[] a : arr){
    for(int ele : a){
        System.out.print(ele+" ");
    }
    System.out.println();

        //        for (int i = 0; i < arr.length; i++) {
//            for(int ele : arr[i]){
//                System.out.print(ele+ " ");
//            }
//            System.out.println();
        }

    }
}
