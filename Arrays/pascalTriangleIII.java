import java.util.Scanner;
import java.util.ArrayList;
import java.util.*;
public class pascalTriangleIII {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n (positive values): ");
        int n = sc.nextInt();
        System.out.println(pascalTriangle(n));

    }
    public static List<List<Integer>> pascalTriangle(int n) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> num = new ArrayList<>();
        num.add(1);
        res.add(num);
        for(int i=1;i<n;i++){
            num = eachrow(i);
            res.add(num);
        }
        return res;
    }

    public static List<Integer> eachrow(int a){
        long ans = 1;
        List<Integer> ls = new ArrayList<>();
        ls.add(1);

        for(int i=0;i<a;i++){
            ans = ans *(long) (a-i);
            ans = ans / (long)(i+1);
            ls.add( (int) ans);
        }
        return ls;
    }
}