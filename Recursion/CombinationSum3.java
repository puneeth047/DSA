package Recursion;
import java.util.Scanner;
import java.util.*;
public class CombinationSum3 {
    static List<List<Integer>> result = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k,n;
        System.out.println("Enter the value of k(2-9) and n(1-60): ");
        k = sc.nextInt();
        n = sc.nextInt();
        combinationSum3(k, n);

    }

    public static void  combinationSum3(int k, int n) {
        solve(1, n, new ArrayList<>(), k);
        System.out.println("Result: "+result);
    }
    public static void solve(int start, int remaining, List<Integer> current, int k) {
        // Base case: we've picked k numbers
        if (current.size() == k) {
            if (remaining == 0) {
                result.add(new ArrayList<>(current)); // save a COPY
            }
            return; // stop either way
        }

        // Try every number from start to 9
        for (int i = start; i <= 9; i++) {
            if (i > remaining) break;                 // pruning

            current.add(i);                           // 1. choose
            solve(i + 1, remaining - i, current, k);  // 2. explore
            current.remove(current.size() - 1);       // 3. undo
        }
    }
}
