import java.util.*;


public class Compliment {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = sc.nextInt();

        System.out.println("Complement : "+findComplement(num));

    }
    public static int findComplement(int num) {
        /// remember when flip cases -> xor operation is used
        int n = num;
        int cnt = 0;
        while(num!=0){ // counting number of bits and shifting simultaneously
            num = num >>1;
            cnt++;
        }
        // to avoid overflow cases - double or long
        double x = Math.pow(2,cnt) - 1; // 2 power cnt(num of bits)

        return n ^(int) x; // xor -> to flip all bits

    }
}
