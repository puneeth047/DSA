import java.util.*;


public class MinBitFlips {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter start value: ");
        int s = sc.nextInt();
        System.out.println("Enter goal value: ");
        int g = sc.nextInt();
        System.out.println("\nResult: "+minBitFlips(s,g));
    }
    public static int minBitFlips(int start, int goal) {
        int ans = start ^ goal ;
        int cnt=0;
        while(ans>1){
            if((ans & 1) == 1){
                cnt++;
            }
            ans = ans>>1;
        }
        if(ans==1) cnt++;

        return cnt;
    }
}
