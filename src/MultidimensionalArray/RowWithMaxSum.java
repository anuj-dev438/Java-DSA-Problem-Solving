package MultidimensionalArray;

public class RowWithMaxSum {
    public static void main(String[] args) {
        int[][] arr ={{0,3,2,5},{1,5,6,7},{7,50,92,12}};
        int maxSum=Integer.MIN_VALUE;
      int row = -1;
        for(int j=0;j<arr.length;j++){
            int sum =0;
            for (int i = 0; i <arr[0].length ; i++) {
                sum+=arr[j][i];

            }
//           maxSum=Math.max(MaxSum,sum);
          if(sum>maxSum){
              maxSum = sum;
              row = j;
          }
        }
        System.out.println(maxSum);

        //Homework
        // Find the minimum element out of all the maximum elements of each row

    }
}
