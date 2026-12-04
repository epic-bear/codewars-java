package kata.kyu_6;

import java.util.Arrays;

public class RotateMatrixCounterClockwiseNTimes {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(rotateCounterclockwise(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, 3)));
    }

    public static int[][] rotateCounterclockwise(int[][] matrix, int times){
        times = times % 4;
        for (int i = 0; i < times; i++) {
            matrix = rotateCounterclockwiseOnce(matrix);
        }
        return matrix;
    }

    private static int[][] rotateCounterclockwiseOnce(int[][] matrix) {
        int[][] rotated = new int[matrix.length][matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                rotated[matrix.length - j - 1][i] = matrix[i][j];
            }
        }
        return rotated;
    }
}

