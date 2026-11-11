import java.util.*;

public class PalindromeString {
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string : ");
        String s = sc.nextLine();

        System.out.println("\n Result : "+isPalindrome(s));
    }
    public static boolean isPalindrome(String s) {
        // code here
        int i = 0;
        int j = s.length()-1;
        if(s.length()==1) return true; //edge case


        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)) return false;

            i++;
            j--;
        }
        return true;
    }
}
