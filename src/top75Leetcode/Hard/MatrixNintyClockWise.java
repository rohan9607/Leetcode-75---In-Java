package top75Leetcode.Hard;

public class MatrixNintyClockWise {
    public static int[][] rotate90(int[][] matrix){
        int[][] newMat = new int[matrix.length][matrix[0].length];
        int k = newMat.length - 1;
        for (int i = 0; i < newMat.length; i++) {
            for (int j = 0; j < newMat[0].length; j++) {
                newMat[j][i] = matrix[k][j];
            }
            k--;
        }

        return newMat;
    }
    static void main() {
        int[][] matrix = new int[][] {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int[] arr : rotate90(matrix)){
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }
}
