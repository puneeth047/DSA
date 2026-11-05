package Arrays;

import java.util.Scanner;

public class MoveAllZerostoEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array:");

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("\nArray:");
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
        pushZerosToEnd(arr);

        System.out.println("\nAfter function call: \n");
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }

    }
    public static void pushZerosToEnd(int[] arr) {
        // code here
        int j=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                j=i;
                break;
            }
        }
        if(j==-1) return;
        for(int i=j+1;i<arr.length;i++){
            if(arr[j]==0 && arr[i]!=0){
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                j++;
            }else if(arr[i]==0 && arr[j]==0){
                continue;
            }
        }
    }
}
