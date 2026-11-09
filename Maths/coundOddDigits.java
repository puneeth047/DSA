import java.util.*;

public class coundOddDigits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a value:  ");
        int n = sc.nextInt();


        int ans = countoddDigit(n);
        System.out.println("\n Result(Odd Digits): "+ans);

    }
    public static int countoddDigit(int n) {
        int cnt =0;

        while(n>1){
            int ld = n % 10;
            if( ld % 2 != 0 ){
                cnt = cnt+1;
            }
            n = n/10;
        }
        if(n==1) cnt++;

        return cnt;

    }
}
