import java.util.Scanner;

public class checkKithBitSET {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        System.out.println("\n Enter k value: ");
        int k = sc.nextInt();
        System.out.println("\n Result: " + checkKthBit(n,k));
    }
    public static boolean checkKthBit(int n, int k) {
        // code here
        if( (1 & (n>>k))==1){
            return true;
        }
        return false;
    }
}
