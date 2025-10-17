import java.util.ArrayList;
import java.util.List;

public class PascalTriangle {

  static long type1(int n, int r) {
    long res = 1;
    for (int i = 0; i < r; i++) {
      res = res * (n - i);
      res /= (i + 1);
    }
    return res;
  }

  static void type2(int n) {

    for (int c = 1; c <= n; c++) {
      System.out.print(type1(n - 1, c - 1) + " ");
    }

    System.out.println();
  }

  static void type2Optimal(int n) {
    int ans = 1;
    System.out.print(ans + " ");
    ;
    for (int i = 1; i < n; i++) {
      ans = ans * (n - i);
      ans = ans / (i);
      System.out.print(ans + " ");
    }
    System.out.println();
  }

  static List<List<Long>> type3Brute(int n) {
    List<List<Long>> ans = new ArrayList<>();

    for (int row = 1; row <= n; row++) {

      List<Long> temp = new ArrayList<>();

      for (int col = 1; col <= row; col++) {
        temp.add(type1(row - 1, col - 1));
      }

      ans.add(temp);

    }

    return ans;
  }

  private static List<Integer> generateRow(int n) {
    List<Integer> res = new ArrayList<>();

    int ans = 1;
    res.add(ans);
    for (int i = 1; i < n; i++) {
      ans = ans * (n - i);
      ans = ans / (i);
      res.add(ans);
    }
    return res;
  }

  public static List<List<Integer>> generate(int num) {

    List<List<Integer>> res = new ArrayList<>();

    for (int i = 1; i <= num; i++) {
      res.add(generateRow(i));
    }

    return res;
  }

  public static void main(String[] args) {

    System.out.println(type1(5 - 1, 3 - 1));

    type2(6);
    type2Optimal(6);
    System.out.println(type3Brute(6));

  }

}
