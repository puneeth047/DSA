import java.util.*;
import java.util.Arrays;
public class ReverseString {
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements in an character array:\t");
        int n = sc.nextInt();

        char s[] = new char[n];

        System.out.println("\n Enter "+ n +" alphabets :\t");
        for(int i=0;i<n;i++){
            s[i]=sc.next().charAt(0);
        }
        System.out.println("\n Original String :\t"+new String(s));
        reverse(s);
    }
    public static void reverse(char[] s){
        int i=0,j=s.length-1;
        char temp;
        for(int k=0;k<s.length/2;k++){
            if(i<=j){
                temp = s[i];
                s[i] = s[j];
                s[j] = temp;
            }
            i++; j--;
            
        }
        System.out.println("\n Reversed String:\t"+String.valueOf(s));
    }
}
