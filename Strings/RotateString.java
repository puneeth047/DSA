import java.util.Scanner;
public class RotateString {
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter alphabetical string: \t");
        String s = sc.next();

        System.out.println("Enter rotated version(goal) of string 's' : \t");
        String goal = sc.next();
        boolean res = rotateString(s,goal);
        if(res){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
    public static boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) return false;

        String ans = new String();
        for (int i = 0; i < s.length(); i++) {
            ans = s.substring(i) + s.substring(0, i);
            if (ans.equals(goal)) return true;
        }
        return false;
    }
}
