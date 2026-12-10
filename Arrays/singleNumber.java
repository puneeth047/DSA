import java.util.*;
public class singleNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements : ");
        int n =sc.nextInt();

        System.out.println("Enter a number that appears once and others twice: " + n + " + :");
        int arr[] = new int[n];

        for(int i = 0 ; i < n ; i++){
            arr[i] =  sc.nextInt();
        }
        System.out.println("Number that appears once : "+singleNumber(arr));
    }
    public static  int singleNumber(int[] nums) {
        int xor=0;
        if(nums.length==1) return nums[0];
        for( int n : nums){
            xor = xor^n;
        }
        return xor;
    }
}
