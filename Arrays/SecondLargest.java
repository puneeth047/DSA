import java.util.*;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("\n Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Second largest : "+getSecondLargest(arr));
    }
    public static int getSecondLargest(int[] arr) {
        // code here
        int l = arr[0];
        int sl = -1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > l) {
                sl = l;
                l = arr[i];

            } else if (arr[i] != l && arr[i] > sl) {
                sl = arr[i];
            }


        }
        return sl;
    }
}
