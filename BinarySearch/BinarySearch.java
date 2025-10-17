package BinarySearch;

public class BinarySearch {

  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
    int val = 4;
    int left = 0;
    int right = arr.length - 1;
    while (left <= right) {
      int mid = (left + right) / 2;
      if (arr[mid] == val) {
        System.out.println(mid + " ");
        break;
      } else if (arr[mid] > val)
        right = mid - 1;
      else
        left = mid + 1;
    }
  }

}
