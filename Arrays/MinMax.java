import java.util.*;
public class MinMax {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements : ");
        int n =sc.nextInt();

        System.out.println("Enter "+n+" array elements :");
        int arr[] = new int[n];

        for(int i = 0 ; i < n ; i++){
            arr[i] =  sc.nextInt();
        }
        System.out.println("Min and Max value :  "+getMinMax(arr));
    }
    public static ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        ArrayList<Integer> ans = new ArrayList<>();

        for( int num : arr){

            if( num > max) max = num;

            if( num < min) min = num;


        }
        ans.add(min);
        ans.add(max);

        return ans;
    }
}
