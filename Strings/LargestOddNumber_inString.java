import java.util.*;
public class LargestOddNumber_inString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter sequence of number: ");
        String s = sc.next();

        String ans = new String();
        int i=s.length()-1;
        while(i>=0){
            if( (s.charAt(i) - '0')%2 != 0 ){
                ans+=s.substring(0,i+1);
                break;
            }
            i--;
        }
        System.out.printf("Result:"+ans);
    }
}