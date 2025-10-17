import java.util.ArrayList;
import java.util.Arrays;

class MergeSolver {

  public void mergeSort(int arr[], int left, int right) {
    if (left >= right)
      return;
    int mid = (left + right) / 2;
    mergeSort(arr, left, mid);
    mergeSort(arr, mid + 1, right);
    merge(arr, left, mid, right);
  }

  public void merge(int arr[], int left, int mid, int right) {
    int low = left;
    int high = mid + 1;
    ArrayList<Integer> temp = new ArrayList<>();

    while (low <= mid && high <= right) {
      if (arr[low] <= arr[high]) {
        temp.add(arr[low++]);
      } else {
        temp.add(arr[high++]);
      }
    }

    while (low <= mid) {
      temp.add(arr[low++]);
    }

    while (high <= right) {
      temp.add(arr[high++]);
    }

    for (int i = 0; i < temp.size(); i++) {
      arr[left + i] = temp.get(i);
    }
  }

  void display(int arr[]) {
    System.out.println(Arrays.toString(arr));
  }
}

class InnerZeroesOnesTwos {

  InnerZeroesOnesTwos(int arr[]) {

    int c0 = 0, c1 = 0, c2 = 0;
    for (int i = 0; i < arr.length; i++) {

      if (arr[i] == 0)
        c0 += 1;
      else if (arr[i] == 1)
        c1++;
      else
        c2++;
    }

    for (int i = 0; i < c0; i++)
      arr[i] = 0;
    for (int i = c0; i < c0 + c1; i++)
      arr[i] = 1;
    for (int i = c0 + c1; i < arr.length; i++)
      arr[i] = 2;

    System.out.println(Arrays.toString(arr));

  }

}

class DutchAlgorithm {

  DutchAlgorithm(int arr[]) {
    int low = 0, mid = 0, high = arr.length - 1;

    while (mid <= high) {

      if (arr[mid] == 0) {
        int temp = arr[low];
        arr[low] = arr[mid];
        arr[mid] = temp;
        low++;
        mid++;

      }

      else if (arr[mid] == 1)
        mid++;

      else if (arr[mid] == 2) {
        int temp = arr[high];
        arr[high] = arr[mid];
        arr[mid] = temp;
        high--;
      }

    }

    System.out.println(Arrays.toString(arr));

  }

}

public class ZeroesOnesTwos {

  public static void main(String[] args) {
    int arr[] = { 1, 2, 1, 0, 2, 1, 0, 0 };
    MergeSolver m1 = new MergeSolver();

    m1.mergeSort(arr, 0, arr.length - 1);
    m1.display(arr);

    InnerZeroesOnesTwos z = new InnerZeroesOnesTwos(arr);
    DutchAlgorithm D = new DutchAlgorithm(arr);

    System.out.println(z + " " + D);
  }
}
