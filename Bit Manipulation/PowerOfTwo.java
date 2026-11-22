import java.util.Scanner;

public class PowerOfTwo {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        System.out.println("\n Result: "+isPowerOf2(n));
    }
    public static boolean isPowerOf2(int n) {
        // code here
        if( n<=0 ) return false;
        if ( (n & (n-1) )== 0) {

            return true;
        }
        return false;
    }
}
