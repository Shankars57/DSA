package BinarySearch;

public class FloorAndCeil {
  static int floor(int arr[], int x) {
    int l = 0, r = arr.length - 1, ans = -1;

    while (l <= r) {
      int mid = (l + r) / 2;

      if (arr[mid] <= x) {
        ans = arr[mid];
        l = mid + 1;
      }
      else {
        r = mid - 1;
      }
    }

    return ans;
  }

  static int ceil(int arr[], int x) {

    int l = 0, r = arr.length - 1;
    int ans = -1;
    while (l <= r) {

      int mid = (l + r) / 2;

      if (arr[mid] >= x) {
        ans = arr[mid];
        r = mid - 1;
      }
      else {
        l = mid + 1;
      }
    }
    return ans;

  }

  public static void main(String[] args) {

    int arr[] = { 10, 20, 30, 40, 50 };
    int x = 25;
    System.out.println(floor(arr, x));
    System.out.println(ceil(arr, x));
  }
}
