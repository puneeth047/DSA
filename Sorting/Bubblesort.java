import java.util.*;


public class Bubblesort {

        public static  void main(String[] args){
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter n : ");
            int n = sc.nextInt();

            System.out.println("\n Enter "+n+" arr elements: ");
            int arr[] = new int[n];

            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            bubbleSort(arr);

            System.out.println("Sorted array: ");
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");
            }

        }
    public static void bubbleSort(int[] arr) {
        // code here

        for( int i=0; i<arr.length ; i++){

            for( int j=0; j<arr.length-i-1 ; j++){

                if( arr[j] > arr[j+1] ){

                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

    }
}
