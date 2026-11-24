import java.util.*;

public class Missingnum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        int[] ar = new int[n];
        System.out.println("Enter "+ n +" elements to find missing element in that array: ");
        for(int i = 0; i < n; i++){
            ar[i] = sc.nextInt();
        }
        System.out.println("Missing num : "+missingNum(ar));

    }
    public static int missingNum(int arr[]) {
        // code here
        int xor1 = 0; // xor for actual array
        int xor2 = 0; // xor for range
        for( int i = 0; i < arr.length ; i ++){
            xor1 = xor1 ^ arr[i];
            xor2 = xor2 ^ (i+1);
        }
        xor2 = xor2 ^ arr.length+1;


        return xor1 ^ xor2;
    }
}
