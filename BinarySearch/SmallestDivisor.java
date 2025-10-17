import java.util.Arrays;
import java.util.HashMap;
import java.util.*;

public class SmallestDivisor {

  static int brute(int arr[], int T) {
    int max = Arrays.stream(arr).max().getAsInt();
    for (int i = 1; i <= max; i++) {
      int sum = 0;
      for (int j = 0; j < arr.length; j++) {
        sum += (arr[j] + i - 1) / i;
      }
      if (sum <= T) {
        return i;
      }
    }
    return -1;
  }

  static int helper(int arr[], int val) {
    int sum = 0;
    for (int i = 0; i < arr.length; i++) {
      sum += (arr[i] + val - 1) / val;
    }
    return sum;
  }

  static int optimal(int arr[], int T) {
    int max = Arrays.stream(arr).max().getAsInt();
    int min = 1;
    while (min <= max) {
      int mid = (min + max) / 2;
      int sum = helper(arr, mid);
      if (sum <= T) {
        max = mid - 1;
      } else {
        min = mid + 1;
      }
    }

    return min;
  }

  static void testing(int arr[]) {
    HashMap<Integer, Integer> map = new HashMap<>();
    for (int i : arr) {
      map.put(i, map.getOrDefault(i, 0) + 1);
    }
    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
      System.out.print(entry.getKey());
    }
    System.out.println();
  }

  public static void main(String[] args) {

    int arr[] = { 1, 2, 5, 9 };
    System.out.println(brute(arr, 6));
    System.out.println(optimal(arr, 6));
    testing(arr);
      System.out.println(2 & 3);
  }

}
