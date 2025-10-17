package BinarySearch;


public class LowerBounds {

  public static void main(String[] args) {
    int arr[] = { 1, 5, 8, 12, 14 };
    int n = 17;
    int left = 0;
    int right = arr.length - 1;
    int ans = arr.length-1;
    while (left <= right) {
      int mid = left + (right - left) / 2;
      if (arr[mid] >= n) {
        ans = mid;
        right = mid - 1;
      } else {
        left = mid + 1;
      }
    }

    System.out.println(ans);
  }

}
