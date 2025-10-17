import java.util.Arrays;

public class KthElement {

  static int brute(int arr1[], int arr2[], int tar) {

    int i = 0, j = 0, k = 0;
    int n = arr2.length;
    int m = arr1.length;
    int arr[] = new int[m + n];

    while (i < m && j < n) {
      if (arr1[i] <= arr2[j]) {
        arr[k++] = arr1[i++];
      } else {
        arr[k++] = arr2[j++];
      }
    }
    while (i < m) {
      arr[k++] = arr1[i++];
    }
    while (j < n) {
      arr[k++] = arr2[j++];
    }

    System.out.println(Arrays.toString(arr));

    return arr[tar - 1];
  }

  static double optimal(int arr1[], int arr2[], int tar) {
    int i = 0, j = 0, count = 0;
    int m = arr1.length, n = arr2.length;

    while (i < m && j < n) {
      int val;
      if (arr1[i] <= arr2[j]) {
        val = arr1[i++];
      } else {
        val = arr2[j++];
      }
      count++;
      if (count == tar)
        return val;
    }

    while (i < m) {
      count++;
      if (count == tar)
        return arr1[i];
      i++;
    }

    while (j < n) {
      count++;
      if (count == tar)
        return arr2[j];
      j++;
    }

    return -1;
  }

  public static void main(String[] args) {

    int arr1[] = { 1, 2, 3, 6 };
    int arr2[] = { 4, 5 , 7};

    System.out.println(brute(arr1, arr2, 3));
    System.out.println(optimal(arr1, arr2, 3));

  }

}
