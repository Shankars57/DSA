import java.util.ArrayList;
import java.util.List;

public class SubArrayList {

  static List<List<Integer>> brute(int arr[], int k) {

    List<List<Integer>> res = new ArrayList<>();

    for (int i = 0; i < arr.length; i++) {
      for (int j = i; j < arr.length; j++) {
        int sum = 0;
        List<Integer> sub = new ArrayList<>();
        for (int l = i; l <= j; l++) {
          sum += arr[l];
          sub.add(arr[l]);
        }

        if (sum == k) {
          res.add(sub);
        }

      }
    }
    return res;
  }

  static List<List<Integer>> better(int arr[], int k) {

    List<List<Integer>> res = new ArrayList<>();

    for (int i = 0; i < arr.length; i++) {
      int sum = 0;
      List<Integer> sub = new ArrayList<>();
      for (int l = i; l < arr.length; l++) {
        sum += arr[l];
        sub.add(arr[l]);

        if (sum == k) {
          res.add(new ArrayList<>(sub));
        }

      }

    }
    return res;
  }

  public static void main(String args[]) {

    int arr[] = { 1, 2, 3, -3, 1, 1, 1, 4, 2, -3 };
    System.err.println(brute(arr, 3));
    System.err.println(better(arr, 3));

  }

}
