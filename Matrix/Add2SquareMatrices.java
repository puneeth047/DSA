package Matrix;

import java.util.Scanner;

public class Add2SquareMatrices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and columns for matrix 1: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        int mat1[][] = new int[r1][c1];

        System.out.println("Enter the number of rows and columns for matrix 2: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        int mat2[][] = new int[r2][c2];

        System.out.println("Enter " + (r1 * c1) + " matrix elements: ");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                mat1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter " + (r2 * c2) + " matrix elements: ");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                mat2[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrix 1: ");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                System.out.print(mat1[i][j] + " ");
            }
        }
        System.out.println("\nMatrix 2: ");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(mat2[i][j] + " ");
            }
        }
        System.out.println();
        addMat(mat1,mat2);
        System.out.println("Resultant Matrix 1: ");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                System.out.print(mat1[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void addMat(int[][] a, int[][] b) {
        // code here
        int n = a.length;
        for( int i=0 ; i<n ; i++){
            for( int j=0 ;j<n
                    ; j++){
                a[i][j] += b[i][j];
            }
        }
    }
}
