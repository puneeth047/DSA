import java.util.*;

public class Alternates {
    public static void main(String[] args){
        // alternate sum
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum=0;
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();


        }
        for (int i = 0; i < n; i+=2) {

            sum+=arr[i];

        }
        System.out.println("Alternate sum : "+sum);
    }
}
