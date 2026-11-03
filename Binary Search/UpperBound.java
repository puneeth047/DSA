import java.util.Scanner;
public class UpperBound {
    public static  void main(String[] args){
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

        int num = upperBound(ar,target);
        System.out.println("Result: "+num);

    }
    public static int upperBound(int[] arr, int target) {
        // code here
        int n = arr.length;

        if(arr[n-1]<=target){
            return n;
        }

        int low = 0;
        int high = n-1;
        int ans = 0;

        while(low<=high){

            int mid = (low + high )/2;

            if( arr[mid]>target ){
                ans = mid;
                high = mid - 1 ;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
}

