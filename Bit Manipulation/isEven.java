import java.util.Scanner;

public class isEven {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        System.out.println("\n Result: "+isEven(n));
    }
    public static boolean isEven(int n) {
        // code here
        if ((n & 1) == 0) {

            return true;
        }
        return false;
    }
}
