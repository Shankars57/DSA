import java.util.Arrays;

public class SingleElement {

  static int brute(int arr[]) {
    for (int i = 0; i < arr.length - 1; i += 2) {
      for (int j = i; j <= i + 1; j++) {

        if (arr[i] != arr[j]) {
          return arr[i];
        }
      }
    }
    return -1;
  }

  static int better(int arr[]) {
    for (int i = 0; i < arr.length - 1; i += 2) {
      if (arr[i] != arr[i + 1]) {
        return arr[i];
      }
    }
    return -1;
  }

  public int singleNonDuplicate(int[] arr) {
    int n = arr.length;
    if (n == 1)
      return arr[0];
    if (arr[0] != arr[1])
      return arr[0];
    if (arr[n - 1] != arr[n - 2])
      return arr[n - 1];
    int l = 1, r = n - 2;
    while (l <= r) {
      int mid = (l + r) / 2;
      if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1]) {
        return arr[mid];
      }
      if ((mid % 2 == 1 && arr[mid] == arr[mid - 1]) || mid % 2 == 0 && arr[mid] == arr[mid + 1]) {
        l = mid + 1;
      } else {
        r = mid - 1;
      }
    }

    return -1;
  }

  public static void main(String[] args) {

    int arr[] = { 1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6 };
    int arr2[] = { 1, 1, 2, 2, 3, 3, 4, 4, 5, 6, 6 };

    System.out.println(brute(arr2));
    System.out.println(better(arr));

  }

}
