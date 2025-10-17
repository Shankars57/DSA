import java.util.Arrays;

public class Cows {

  static boolean canWePlace(int arr[], int dist, int cows) {
    int count = 1, last = arr[0];
    for (int i = 1; i < arr.length; i++) {
      if (arr[i] - last >= dist) {
        count++;
        last = arr[i];

      }
    }

    return count >= cows;
  }

  static int brute(int arr[], int cows) {
    Arrays.sort(arr);
    if (arr.length < 2)
      return 0;
    int max = arr[arr.length - 1];
    int min = arr[0];
    for (int i = 1; i <= (max - min); i++) {
      if (canWePlace(arr, i, cows) == true) {
        continue;
      } else {
        return (i - 1);
      }
    }

    return 0;
  }

  static int optimal(int arr[], int cows) {
    Arrays.sort(arr);
    int max = arr[arr.length - 1];
    int min = arr[0];
    int low = 0, high = max - min;
    while (low <= high) {
      int mid = (high - low) / 2 + low;

      if (canWePlace(arr, mid, cows)) {
        low = mid + 1;

      } else {
        high = mid - 1;
      }
    }
    return high;
  }

  public static void main(String[] args) {

    int arr[] = { 0, 3, 4, 5, 7, 10, 9 };
    int cows = 4;
    System.out.println(brute(arr, cows));
    System.out.println(optimal(arr, cows));

  }

}