import java.util.Arrays;

public class RotateMatrix {

  public static void rotateMatrixBrute(int[][] matrix) {
    int arr[][] = new int[matrix.length][matrix[0].length];
    for (int i = 0; i < matrix.length; i++) {
      for (int j = 0; j < matrix[0].length; j++) {
        arr[j][matrix.length - 1 - i] = matrix[i][j];
      }
    }
    for (int i = 0; i < matrix.length; i++) {
      for (int j = 0; j < matrix[0].length; j++) {
        matrix[i][j] = arr[i][j];
      }
    }
  }

  static void rotateOptimal(int matrix[][]) {
    int n = matrix.length;
    for (int i = 0; i < n - 1; i++) {
      for (int j = i + 1; j < n; j++) {
        int temp = matrix[i][j];
        matrix[i][j] = matrix[j][i];
        matrix[j][i] = temp;
      }

    }
    for (int i = 0; i < n; i++) {
      reverse(matrix, i, 0, n - 1);
    }
  }

  static void reverse(int[][] arr, int i, int st, int end) {
    while (st < end) {

      int temp = arr[i][st];
      arr[i][st] = arr[i][end];
      arr[i][end] = temp;
      st++;
      end--;
    }
  }

  public static void main(String[] args) {
    int matrix[][] = { { 1, 2 }, { 3, 4 } };
    rotateMatrixBrute(matrix);
    for (int[] rows : matrix) {
      System.out.println(Arrays.toString(rows));
    }
 int matrix2[][] = { { 1, 2 }, { 3, 4 } };
    rotateOptimal(matrix2);
    for (int[] rows : matrix2) {
      System.out.println(Arrays.toString(rows));
    }
  }
}
