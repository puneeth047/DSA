import java.util.*;
public class ArrayPalindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements : ");
        int n =sc.nextInt();

        System.out.println("Enter "+n+" array elements(Palindrome) :");
        int arr[] = new int[n];

        for(int i = 0 ; i < n ; i++){
            arr[i] =  sc.nextInt();
        }
        System.out.println("Palindrome - "+isPalindrome(arr));
    }
    public static boolean isPalindrome(int[] arr) {
        // code here
        // two pointer approach
        int i = 0 ;
        int j =arr.length-1;


        while(i<=j){
            if(arr[i]!=arr[j]){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

}
