import java.util.Arrays;

public class ZeroOnesMatrix {

  public static void better(int arr[][], int n, int m) {

    int col[] = new int[m];
    int row[] = new int[n];
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
        if (arr[i][j] == 0) {
          row[i] = 1;
          col[j] = 1;
        }
      }
    }
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
        if (row[i] == 1 || col[j] == 1) {
          arr[i][j] = 0;
        }
      }
    }
  }

  static void helperFunctionRow(int arr[][], int i) {

    for (int k = 0; i < arr.length; i++) {
      if (arr[i][k] != 0)
        arr[i][k] = -1;
    }

  }

  static void helperFunctionCol(int arr[][], int j) {

    for (int k = 0; k < arr.length; k++) {

      if (arr[k][j] != 0)

        arr[k][j] = -1;
    }

  }

  public static void bruteForce(int arr[][], int n, int m) {

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[0].length; j++) {
        if (arr[i][j] == 0) {
          helperFunctionRow(arr, i);
          helperFunctionCol(arr, j);
        }
      }
    }

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[0].length; j++) {
        if (arr[i][j] == -1) {
          arr[i][j] = 0;
        }
      }
    }

  }

  public static void setZeroesOptimal(int[][] matrix) {
    int n = matrix.length;
    int m = matrix[0].length;
    int col0 = 1;
    for (int i = 0; i < n; i++) {
      if (matrix[i][0] == 0)
        col0 = 0;
      for (int j = 1; j < m; j++) {
        if (matrix[i][j] == 0) {
          matrix[i][0] = 0;
          matrix[0][j] = 0;
        }
      }
    }
    for (int i = 1; i < n; i++) {
      for (int j = 1; j < m; j++) {
        if (matrix[0][j] == 0 || matrix[i][0] == 0) {
          matrix[i][j] = 0;
        }
      }

    }
    if (matrix[0][0] == 0) {
      for (int j = 0; j < m; j++) {
        matrix[0][j] = 0;
      }
    }
    if (col0 == 0) {
      for (int i = 0; i < n; i++) {
        matrix[i][0] = 0;
      }

    }
  }

  public static void main(String[] args) {

    int arr[][] = { { 1, 1 }, { 1, 1 }, { 1, 1 }, { 0, 1 } };
    int n = arr.length;
    int m = arr[0].length;

    bruteForce(arr, n, m);

    for (int[] row : arr) {
      System.out.println(Arrays.toString(row));
    }

    int arr1[][] = { { 1, 1 }, { 1, 1 }, { 1, 1 }, { 0, 1 } };

    better(arr1, n, m);
    System.out.println("Better :");
    for (int[] row : arr1) {
      System.out.println(Arrays.toString(row));
    }

  }

}
