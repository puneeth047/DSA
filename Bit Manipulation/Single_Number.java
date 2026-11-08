import java.util.*;


public class Single_Number {
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("\n Enter array elements(other num twice and one num only once): ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Result : " + fun(arr));

    }


    public static int fun(int[] nums) {

        int ans = 1;
        int n = nums.length;

        if (n == 1 && nums[0] == 1) return ans;
        if (nums[0] == -1 && n == 1) return -1;

        ans = nums[0];
        for (int i = 1; i < n; i++) {
            ans = ans ^ nums[i];
        }


        return ans;
    }
}
