public class SearchElement2 {
  static int optimal(int arr[], int k) {

    int low = 0;
    int high = arr.length - 1;
    while (low <= high) {

      int mid = (low + high) / 2;
      if (arr[mid] == k)
        return mid;

      if (arr[mid] == arr[low] && arr[mid] == arr[high]) {
        low += 1;
        high -= 1;
        continue;
      }
      if (arr[low] <= arr[mid]) {
        if (arr[low] <= k && k <= arr[mid]) {
          high = mid - 1;
        } else {
          low = mid + 1;
        }

      } else {

        if (arr[mid] <= k && k <= arr[high]) {

          low = mid + 1;

        } else {
          high = mid - 1;
        }

      }

    }

    return -1;

  }

  public static void main(String[] args) {

    System.out.println(optimal(new int[] { 7, 8, 9, 1, 2, 3, 4, 5, 6 }, 1));
    System.out.println(optimal(new int[] { 3, 3, 3, 1, 2, 3, 3, 3, 3 }, 1));

  }
}
