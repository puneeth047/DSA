import java.util.Scanner;

public class LengthOfLastword {
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string which consist of spaces and alphabets:\t ");
        String s = sc.nextLine();
        int res = lengthOfLastWord(s);
        System.out.println("Length of last word is "+res);
        sc.close();
    }
    public static int lengthOfLastWord(String s) {
        int n = s.length() - 1, cnt = 0;
        if (s.length() == 1) return 1;

        while (s.charAt(n) == ' ' || !(s.charAt(n) == ' ')) {

            if (cnt != 0 && s.charAt(n) == ' ') break;

            if (s.charAt(n) != ' ') cnt++;

            n--;
            if (n < 0) break;
        }
        return cnt;
    }
}