import java.util.*;

public class DirectionOrigin {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("U-Up" +
                "\nD-Down" +
                "\nL-Left" +
                "\nR-Right" +
                "\nEnter path:");
        String s = sc.nextLine();
        System.out.println("Reaches to origin(0,0) : "+judgeCircle(s));

    }
    public static boolean judgeCircle(String moves) {
        /* Time complexity - O(N)
            we need to do traversal every character of string */

        // keep count of every letter U,L,D,R
        int cntu=0;
        int cntl=0;
        int cntr=0;
        int cntd=0;

        if(moves.length()==1) return false; // edge cases single path cannot return to origin

        for(int i =0 ;i < moves.length() ; i++){

            if( moves.charAt(i) == 'U'){
                cntu++;
            }else if( moves.charAt(i) == 'L'){
                cntl++;
            }else if( moves.charAt(i) == 'R'){
                cntr++;
            }else{
                cntd++;
            }
        }

        if(cntl==cntr && cntu==cntd) return true; // check number steps of L==R and U==D , equal = true.

        return false;

    }
}
