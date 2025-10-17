package BinarySearch;

public class UpperBound {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5, 6, 6, 7, 8, 9 };
    int n = 6;
    int ans = arr.length;
    int left = 0;
    int right = arr.length - 1;
    while (left <= right) {
      int mid = (left + right) / 2;
      if (arr[mid] > n) {
        ans = mid;
        right = mid - 1;

      } else {
        left = mid + 1;
      }

    }
    System.out.println(ans);
  }

}
