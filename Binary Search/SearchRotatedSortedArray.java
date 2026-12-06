import java.util.*;

public class SearchRotatedSortedArray { // case 1 : without duplicates
    // Brute force approach : Linear search with O(N) time complexity
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        int[] ar = new int[n];
        System.out.println("Enter "+ n +" elements in  rotated sorted order: ");
        for(int i = 0; i < n; i++){
            ar[i] = sc.nextInt();
        }
        System.out.println("Enter target value to find :  ");
        int target = sc.nextInt();

        int num = search(ar,target);
        System.out.println("Result: "+num);
    }
    public static int search(int[] nums, int target) { // optimal solution Binary Search with O(logN) TC
        int l = 0;
        int r = nums.length-1;
        if( r==0 && nums[0]==target) return 0;

        while(l<=r){
            int mid = ( l + r)/2;

            if(nums[mid]==target){
                return mid;
            }else if( nums[l]<=nums[mid] ){

                if(nums[l]<=target && target<=nums[mid]){
                    r = mid -1;
                }else{
                    l = mid + 1;
                }

            }else{

                if(nums[mid]<=target && target<=nums[r]){
                    l = mid + 1;
                }else{
                    r = mid - 1;
                }


            }
        }
        return -1;
    }

}
