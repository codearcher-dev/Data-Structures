package Array;

import java.util.Arrays;

public class SpiralPrint {

    public int[] spiral(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;
        int[] result = new int[m * n];
        int i = 0;
        int j = 0;
        int k = 0;
        int top = 0;
        int left = 0;
        int bottom = m - 1;
        int right = n - 1;
        while (k < result.length) {
            while (k < result.length && j < right) {
                result[k] = arr[i][j];
                j++;
                k++;
            }
            right--;
            while (k < result.length && i < bottom) {
                result[k] = arr[i][j];
                i++;
                k++;
            }
            bottom--;
            while (k < result.length && j > left) {
                result[k] = arr[i][j];
                j--;
                k++;
            }
            left++;
            while (k < result.length && i > top) {
                result[k] = arr[i][j];
                i--;
                k++;
            }
            top++;
            i++;
            j++;
            if (top == right && left == right && left == bottom) {
                result[k] = arr[top][bottom];
                break;
            }
        }
        return result;
    }


    public static void main(String[] args) {
        SpiralPrint obj = new SpiralPrint();
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] a = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        int[][] b = {
                {1, 2, 3, 4, 5, 6, 7},
                {8, 9, 10, 11, 12, 13, 14},
                {15, 16, 17, 18, 19, 20, 21},
                {22, 23, 24, 25, 26, 27, 28},
                {29, 30, 31, 32, 33, 34, 35},
                {36, 37, 38, 39, 40, 41, 42},
                {43, 44, 45, 46, 47, 48, 49}
        };
        int[][] c = {
                {1, 2, 3, 4, 5, 6, 7, 70},
                {8, 9, 10, 11, 12, 13, 14, 80},
                {15, 16, 17, 18, 19, 20, 21, 90},
                {22, 23, 24, 25, 26, 27, 28, 100},
                {29, 30, 31, 32, 33, 34, 35, 105},
                {36, 37, 38, 39, 40, 41, 42, 110},
                {43, 44, 45, 46, 47, 48, 49, 115},
                {50, 51, 52, 53, 54, 55, 56, 120}
        };
        int[][] d = {
                {1, 2, 3, 4, 5, 6, 7, 70},
                {8, 9, 10, 11, 12, 13, 14, 80},
                {15, 16, 17, 18, 19, 20, 21, 90},
                {22, 23, 24, 25, 26, 27, 28, 100}
        };

        System.out.println(Arrays.toString(obj.spiral(d)));
    }
}
