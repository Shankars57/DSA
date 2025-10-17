import java.util.Arrays;

public class SplitArray {
  static int helperFunction(int arr[], int paints) {

    int painter = 1;
    int units = 0;
    for (int i = 0; i < arr.length; i++) {
      if (units + arr[i] <= paints) {
        units += arr[i];
      } else {
        painter++;
        units = arr[i];

      }
    }

    return painter;
  }

  static int brute(int arr[], int k) {
    if (arr.length < k)
      return -1;
    if (k == 1 || arr.length == 1)
      return Arrays.stream(arr).sum();

    int low = Arrays.stream(arr).max().getAsInt();
    int high = Arrays.stream(arr).sum();

    for (int paints = low; paints < high; paints++) {
      int cr = helperFunction(arr, paints);
      if (cr == k) {
        return paints;
      }
    }

    return -1;
  }

  static int optimal(int arr[], int k) {
    if (arr.length < k)
      return -1;

    int low = Arrays.stream(arr).max().getAsInt();
    int high = Arrays.stream(arr).sum();
    int result = -1;

    while (low <= high) {
      int mid = (low + high) / 2;
      int painter = helperFunction(arr, mid);

      if (painter <= k) {
        result = mid;
        high = mid - 1;
      } else {
        low = mid + 1;
      }
    }
    return result;
  }

  public static void main(String[] args) {
    int arr[] = { 10,20,30,40 };
    int k = 2;
    System.out.println(brute(arr, k));
    System.out.println(optimal(arr, k));

  }

}
