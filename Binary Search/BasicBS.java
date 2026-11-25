import java.util.*;

public class BasicBS {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        int[] ar = new int[n];
        System.out.println("Enter "+ n +" elements in sorted order: ");
        for(int i = 0; i < n; i++){
            ar[i] = sc.nextInt();
        }
        System.out.println("Enter target value to search :  ");
        int x = sc.nextInt();

        System.out.println("Result : "+BinarySearch(ar,x));
    }
    public static int BinarySearch(int[] arr , int target){
        int low = 0;
        int high = arr.length -1 ;
        while( low <= high ){
            int mid  = (high + low )/2;

            if(arr[mid]==target){
                return mid;
            }else if( arr[mid] > target ){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return -1;
    }
}
