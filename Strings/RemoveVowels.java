import java.util.*;
public class RemoveVowels {
    // Sentence consist of lower case letters
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence : ");
        String s = sc.nextLine();

        System.out.println("Sentence without vowels : "+removeVowels(s));
    }
    public static String removeVowels(String s) {
        // code here
        StringBuilder ans = new StringBuilder(); // class

        for( char str : s.toCharArray()) {

            if (str != 'a' && str != 'e' && str != 'i' && str != 'o' && str != 'u') { // checking char is not equal to vowels
                ans.append(str); // appending each character other than vowels
            }

        }
        return ans.toString();
    }
}
