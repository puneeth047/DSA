import java.util.*;


public class Ceil {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        int[] ar = new int[n];
        System.out.println("Enter "+ n +" elements in sorted order: ");
        for(int i = 0; i < n; i++){
            ar[i] = sc.nextInt();
        }
        System.out.println("Enter x value to findout ceil:  ");
        int x = sc.nextInt();

        System.out.println("Floor value : "+findceil(ar,x));
    }
    public static int findceil(int[] arr, int x) {
        // code here
        int low = 0;
        int high = arr.length-1;
        int ans = -1;
        while(low<=high){
            int mid = (low + high)/2 ;

            if( arr[mid] >=x ){
                ans = mid;
                high = mid - 1;

            }else{
                low = mid+1;
            }
        }
        return ans;
    }
}
