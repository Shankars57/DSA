import java.util.*;

public class InsertElementInKThPlace {

  public static int[] insertElement(int[] arr, int pos, int val) {
    int temp[] = new int[arr.length + 1];
    if (pos == arr.length) {
      for (int i = 0; i < arr.length; i++)
        temp[i] = arr[i];
      temp[arr.length] = val;
      return temp;
    }
    if (pos == 0) {
      temp[0] = val;
      for (int i = 0; i < arr.length; i++) {
        temp[i + 1] = arr[i];
      }
      return temp;
    }
    for (int i = 0; i < pos; i++) {
      temp[i] = arr[i];
    }
    temp[pos] = val;
    for (int i = pos; i < arr.length - 1; i++) {
      temp[i + 1] = arr[i];
    }
    temp[arr.length] = arr[arr.length - 1];
    return temp;
  }

  public static int[] insert(int arr[], int idx, int ele) {
    for (int i = arr.length - 1; i > idx; i--) {
      arr[i] = arr[i - 1];
    }
    arr[idx] = ele;
    return arr;
  }

  public static void main(String[] args) {

    int arr[] = { 1, 2, 3, 4, 5, 6 };
    int pos = 3;
    int val = 90;

    System.out.println(Arrays.toString(insertElement(arr, pos, val)));
    System.out.println(Arrays.toString(insertElement(new int[] { 1, 2, 3, 4, 5, 6 }, 4, 100)));
    System.out.println(Arrays.toString(insert(new int[] { 1, 2, 3, 4, 5, 6, 0, }, 4, 100)));
    System.out.println(Arrays.toString(insertElement(new int[] { 1, 2, 3, 4, 5, 6, 0 }, 6, 100)));
    System.out.println(Arrays.toString(insertElement(new int[] { 1, 2, 3, 4, 5, 6, 0 }, 0, 100)));

  }
}