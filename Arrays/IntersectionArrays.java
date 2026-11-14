import java.util.*;

public class IntersectionArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array-1: ");
        int n = sc.nextInt();
        int[] ar = new int[n];

        System.out.println("Enter the elements of the array-1: ");
        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        System.out.println("Enter the size of the array-2: ");
        int m = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array-2: ");
        for (int i = 0; i < m; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(("Intersection elements: "+findIntersection(ar,arr)));


    }

    public static ArrayList<Integer> findIntersection(int[] a, int[] b) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for(int num : b){
            set.add(num);
        }

        for( int n : a){
            if(set.contains(n)){
                ans.add(n);
            }
        }

        return ans;
    }
}
