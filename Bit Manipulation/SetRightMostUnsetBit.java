import java.util.*;

public class SetRightMostUnsetBit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("\n Result: "+setBit(n));
    }
    public static int setBit(int n) {
        // code here
        return (n | (n+1));

    }
}
