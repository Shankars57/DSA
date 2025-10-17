import java.util.*;

public class Ship {

  static int helperFunc(int wt[], int cap) {
    int days = 1, load = 0;
    for (int i = 0; i < wt.length; i++) {
      if (load + wt[i] > cap) {
        days++;
        load = wt[i];
      } else {
        load += wt[i];
      }
    }
    return days;
  }

  static int brute(int arr[], int D) {
    int sum = Arrays.stream(arr).sum();
    int max = Arrays.stream(arr).max().getAsInt();

    for (int cap = max; cap <= sum; cap++) {
      int daysReq = helperFunc(arr, cap);

      if (daysReq <= D) {
        return cap;
      }
    }
    return -1;
  }

  static int optimal(int arr[], int D) {
    int sum = Arrays.stream(arr).sum();
    int max = Arrays.stream(arr).max().getAsInt();
    int low = max, high = sum;

    while (low <= high) {
      int mid = (low + high) / 2;
      int days = helperFunc(arr, mid);
      if (days > D) {
        low = mid + 1;

      } else {
        high = mid - 1;
      }
    }
    return low;
  }

  public static void main(String[] args) {
    int[] weights = { 1, 2, 3, 4, 5 };
    int D = 3;
    System.out.println(brute(weights, D));
    System.out.println(optimal(weights, D));
  }
}
