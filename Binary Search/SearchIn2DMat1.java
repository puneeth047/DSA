import java.util.Scanner;

public class SearchIn2DMat1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter the number of columns: ");
        int columns = sc.nextInt();

        int[][] mat = new int[rows][columns];

        System.out.println("Enter the elements of the matrix: "+(rows*columns));

        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter target element to search : ");
        int target = sc.nextInt();
        if(searchMatrix(mat,target)){
            System.out.println("Element found at index : "+target);
        }else{
            System.out.println("Element not found at index : "+target);
        }
    }
    public static boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int low = 0;
        int high = m*n-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            int a = mid / n;
            int b = mid % n;
            if(matrix[a][b]==target){
                return true;
            }else if(matrix[a][b]<target){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        return false;
    }
}