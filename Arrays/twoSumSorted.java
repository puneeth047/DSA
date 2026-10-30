import java.util.ArrayList;


public class twoSumSorted {
    public static void main(String[] args){
        int[] arr = {2, 7, 11, 15};
        System.out.println(twoSum(arr,9));
    }
    public static ArrayList<Integer> twoSum(int[] arr, int target) {
        // code here
        int i=0;
        int sum=0;
        int j = arr.length-1;
        ArrayList<Integer> ans = new ArrayList<>();
        while(i<=j){
            sum = arr[i]+arr[j];
            if(sum==target){
                ans.add(arr[i]);
                ans.add(arr[j]);
                i++;
                j--;
            }else if(sum>target){
                j--;
            }else{
                i++;
            }
        }
        return ans;
    }
}
