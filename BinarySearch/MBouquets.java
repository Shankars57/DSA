import java.util.Arrays;

public class MBouquets {

  static boolean possible(int arr[], int day, int m, int k) {
    int count = 0, bouquets = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] <= day) {
        count++;
      } else {
        bouquets += (count / k);
        count = 0;
      }
    }
    bouquets += (count / k);
    return bouquets >= m;
  }

  static int brute(int arr[], int m, int k) {
    int min = Arrays.stream(arr).min().getAsInt();
    int max = Arrays.stream(arr).max().getAsInt();
    if (arr.length < m * k) return -1;

    for (int i = min; i <= max; i++) {
      if (possible(arr, i, m, k)) {
        return i;
      }
    }

    return -1;
  }

  static int optimal(int arr[], int m, int k) {
    int min = Arrays.stream(arr).min().getAsInt();
    int max = Arrays.stream(arr).max().getAsInt();
    if (arr.length < m * k) return -1;

    int ans = -1;
    while (min <= max) {
      int mid = (min + max) / 2;
      if (possible(arr, mid, m, k)) {
        ans = mid;
        max = mid - 1;
      } else {
        min = mid + 1;
      }
    }

    return ans;
  }

  public static void main(String[] args) {
    int arr[] = { 7, 7, 7, 7, 13, 11, 12, 7 };
    System.out.println("Brute: " + brute(arr, 2, 3));
    System.out.println("Optimal: " + optimal(arr, 2, 3));
  }
}
