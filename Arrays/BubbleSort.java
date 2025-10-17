import java.util.Arrays;

public class BubbleSort {
  public static void bubbleSort(int arr[]) {
    for (int i = 0; i < arr.length; i++) {

      boolean swapped = false;

      for (int j = 0; j < arr.length - 1 - i; j++) {
        if (arr[j + 1] < arr[j]) {

          int temp = arr[j + 1];
          arr[j + 1] = arr[j];
          arr[j] = temp;
          swapped = true;

        }
      }
      if (!swapped) // early break point for the loop to skip the 1 - 2 passes early.
        break;
    }
  }

  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 5, 4 };
    bubbleSort(arr);
    System.out.println(Arrays.toString(arr));
  }

}
