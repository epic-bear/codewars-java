package kata.kyu_7;

import java.util.Arrays;

public class MatrixSquareUpB {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(matrixSquareUp(2)));
    }

    public static String[][] matrixSquareUp(int b) {
        String[][] result = new String[b][b];

        for (int i = 0; i < b; i++) {
            for (int j = 0; j < b; j++) {
                if (j >= b - 1 - i) {
                    result[i][j] = String.valueOf(b - j);
                } else {
                    result[i][j] = "x";
                }
            }
        }
        return result;
    }
}
