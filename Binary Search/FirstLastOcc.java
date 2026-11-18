import java.util.*;

public class FirstLastOcc {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        int[] ar = new int[n];
        System.out.println("Enter "+ n +" elements in sorted order: ");
        for(int i = 0; i < n; i++){
            ar[i] = sc.nextInt();
        }
        System.out.println("Enter target element  ");
        int target = sc.nextInt();

        int[] num = searchRange(ar,target);
        System.out.println("Result: \n" +
                "First occurance: "+num[0]+
                "\nLast occurance: "+num[1]);

    }
    public static int[] searchRange(int[] nums, int target) {
        int lb = lowerbound(nums,target);
        int ub = upperbound(nums,target);

        if(lb==nums.length || nums[lb]!=target){
            return new int[] {-1,-1};
        }
        return new int[] {lb,(ub-1)};
    }
    public static int lowerbound(int[] arr, int x){
        int ans = arr.length;
        int l = 0;
        int h = arr.length-1;
        while(l<=h){
            int m = (l+h)/2;
            if(arr[m]>=x){
                ans = m;
                h = m - 1;
            }else{
                l = m + 1;
            }
        }
        return ans;
    }

    public static int upperbound(int[] arr, int x){
        int ans = arr.length;
        int l = 0;
        int h = arr.length-1;
        while(l<=h){
            int m = (l+h)/2;
            if(arr[m]>x){
                ans = m;
                h = m - 1;
            }else{
                l = m + 1;
            }
        }
        return ans;
    }
}
