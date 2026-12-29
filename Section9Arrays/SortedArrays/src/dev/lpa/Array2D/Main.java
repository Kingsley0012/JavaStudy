package dev.lpa.Array2D;

import java.util.Arrays;

public class Main {
    static void main() {
        int[][] matrix = new int[3][5];
        int[][] matrix2 = {{1,2,3},
                {1,2,3}};

        for (var element : matrix) {
            for (var index : element) {
                System.out.print(index + " ");
            }
            System.out.print("\n");
        }
        System.out.println(Arrays.deepToString(matrix));
        for (int i = 0; i < matrix.length; i++) {
            System.out.println(Arrays.toString(matrix[i]));
        }
    }
}
