package BinarySearch;

public class SearchInsertPosition {

  static int position(int arr[], int target) {
    int left = 0;
    int right = arr.length - 1;
    int ans = arr.length;
    while (left <= right) {
      int mid = (left + right) / 2;
      if (arr[mid] >= target) {
        ans = mid;
        right = mid - 1;
      } else {
        left = mid + 1;
      }
    }
    return ans;
  }

  public static void main(String[] args) {
    int arr[] = { 1, 3, 4, 6, 7 ,8, 10};
    int x = 9;
    System.out.println(position(arr, x));

  }

}
