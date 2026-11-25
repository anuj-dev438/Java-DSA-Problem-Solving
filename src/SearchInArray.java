public class SearchInArray {
    public static void main(String[] args){
        int[] arr={12,2,3,27,53,62};
        int target=28;
        boolean flag = false;//false means target array me nahi hai
        for (int i = 0; i < arr.length; i++) {
if(arr[i]==target) {
    flag = true;
    break;

}
        }
        if(flag==true) System.out.println("Target exist in array");
        else System.out.println("Target missing in array");

    }
}
