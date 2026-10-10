import java.util.Scanner;
public class MaxNestedDepthParentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String consist of nested parentheses():\t");
        String s = sc.next();
        int ans = maxDepth(s);
        System.out.println("Max nested parentheses: "+ans);
    }
    public static int maxDepth(String s) {
        int max = Integer.MIN_VALUE;
        int cnt=0;

        for( char ch : s.toCharArray() ){

            if( ch == '(' ){
                cnt++;
            }else if( ch == ')' ){
                cnt--;
            }

            max = Math.max(max,cnt);

        }

        return max;
    }
}