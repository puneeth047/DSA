package Arrays;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("\n Array: \n");
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        reverseArray(arr);

        System.out.println("\n Reversed Array: \n");
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
    }
    public static void reverseArray(int arr[]) {
        // code here
        int st=0;

        int end=arr.length-1;
        if(arr.length == 1 ){
            return;
        }

        while(st<=end){
            int temp = arr[st];
            arr[st]  = arr[end];
            arr[end] = temp;
            st++;
            end--;

        }
    }
}
