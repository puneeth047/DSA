import java.util.*;

public class Missing2Array {
    public static  void main(String[] args){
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

        System.out.println(("Missing Elements in second array: "+findMissing(ar,arr)));

    }
    public static ArrayList<Integer> findMissing(int[] a, int[] b) {
        // code here
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> arr=new ArrayList<>();
        for( int n : b){
            set.add(n);
        }

        for ( int num : a){
            if(!set.contains(num)){
                arr.add(num);
            }
        }
        return arr;
    }
}
