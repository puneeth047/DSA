import java.util.*;

public class Smaller {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int cnt=0;
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter a element to compare: ");
        int x = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if(arr[i]<=x){
                cnt++;
            }
        }
        System.out.println("Smaller count : "+cnt);
    }
}
