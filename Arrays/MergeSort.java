import java.util.*;

public class MergeSort {

  public static void mergeSort(int arr[], int left, int right) {
    // Correct base condition
    if (left >= right) {
      return;
    }

    int mid = (left + right) / 2;

    mergeSort(arr, left, mid);
    mergeSort(arr, mid + 1, right);
    merge(arr, left, mid, right);
  }

  public static void merge(int arr[], int low, int mid, int high) {

    List<Integer> temp = new ArrayList<>();

    int left = low;
    int right = mid + 1;

    while (left <= mid && right <= high) {
      if (arr[left] <= arr[right]) {
        temp.add(arr[left]);
        left++;
      } else {
        temp.add(arr[right]);
        right++;
      }
    }

    while (left <= mid) {
      temp.add(arr[left]);
      left++;
    }

    while (right <= high) {
      temp.add(arr[right]);
      right++;
    }
    int i1 = 0;
    System.out.print((i1 + 1) + " -> " + low + " " + high + "\n");
    i1++;

    for (int i = low; i <= high; i++) {
      arr[i] = temp.get(i - low);
    }
  }

  public static void main(String[] args) {
    int arr[] = { 21 ,2, 42, 32, 557, 443, 4, 5, 6 };

    mergeSort(arr, 0, arr.length - 1);

    System.out.println(Arrays.toString(arr));
  }
}
