import java.util.*;
public class AddBinary {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter two binary number to add : ");
        String a = sc.nextLine();
        String b = sc.nextLine();

        System.out.println("Result: "+addBinary(a,b));

    }
    public static String addBinary(String a, String b) {
        // backward traversal
        int i = a.length()-1;
        int j = b.length()-1;

        //StringBuilder class
        StringBuilder ans = new StringBuilder();
        int c = 0;
        while( i>=0 || j>=0 || c!=0){
            int sum = c;
            if(i>=0)  sum += a.charAt(i) - '0'; // convert string to num then add


            if(j>=0) sum += b.charAt(j) - '0';

            int x = sum % 2; // actual number
            int y = sum / 2; // carry

            ans.append(x); // append() method to add
            c = y;

            i--;
            j--;
        }
        // before submitting reverse the string
        return ans.reverse().toString(); // convert into string (String -.- to avoid overflow (int, long)cases)

    }
}
