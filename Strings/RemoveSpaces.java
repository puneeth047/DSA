import java.util.*;

public class RemoveSpaces {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string consist of spaces: ");
        String s = sc.nextLine();
        System.out.println("Without Spaces: "+removeSpaces(s));
    }
    public static String removeSpaces(String s) {
        // code here
        String ss ="";
        for ( char c : s.toCharArray()){
            if(c==' ') continue;

            ss+=c;
        }
        return ss;
    }
}
