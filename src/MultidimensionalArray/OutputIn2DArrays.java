package MultidimensionalArray;

import java.util.Scanner;

public class OutputIn2DArrays {
    public static void main(String[] args) {
//        int[][] arr =new int[3][4];
//        Scanner sc =new Scanner(System.in);
//        int[][] arr ={{0,3,2,5},{1,5,6,7},{7,50,92,12}};
//        for (int i = 0; i < 3; i++) {
//            for (int j = 0; j < 4; j++) {
//                arr[i][j]=sc.nextInt();
//
//            }
//            System.out.println();
//
//        }
//
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j<arr[0].length; j++) {
//                System.out.println(arr[i][j]+ "");
//            }
//
//        }

        //SUm of the element ka of 2D Array

        int[][] arr ={{0,3,2,5},{1,5,6,7},{7,50,92,12}};
        int sum =0;
      for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j<arr[0].length; j++) {
               System.out.println(arr[i][j]+ "");
               sum += arr[i][j];
            }

       }
        System.out.print(sum);
        }
}
//Homewrok find the maximum element od 2D array like 1D arr