import java.util.Scanner;

public class Single_Number2 {
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("\n Enter array elements(other num thrice and one num only once): ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Result : " + singleNumber(arr));

    }
    public static int singleNumber(int[] nums) {
        int res = 0;

        for(int i = 0; i < 32 ; i++){
            int sum = 0;


            for(int num : nums){
                if(  ( (num >> i) & 1 ) == 1){
                    sum++;
                }
            }

            if( sum % 3 !=0){
                res = res | ( 1<<i);
            }
        }
        return res;
    }

}
