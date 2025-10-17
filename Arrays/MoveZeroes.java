import java.util.Arrays;

public class MoveZeroes {

  public static int[] moveZeroes1(int[] arr) {

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == 0) {
        for (int j = i + 1; j < arr.length; j++) {
          if (arr[j] != 0) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            break;
          }
        }
      }
    }
    return arr;
  }

  public static int[] moveZeroes2(int[] arr) {

    int count = 0;

    for (int i = 0; i < arr.length; i++) {

      if (arr[i] != 0) {

        int temp = arr[count];
        arr[count] = arr[i];
        arr[i] = temp;
        count++;

      }

    }

    return arr;

  }

  public static int[] moveZeroes(int arr[]) {
    int i = -1;
    for (int j = 0; j < arr.length; j++) {
      if (arr[j] == 0) {
        i = j;
        break;
      }
    }

    if (i == -1)
      return arr;

    for (int j = i + 1; j < arr.length; j++) {
      if (arr[j] != 0) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        i++;
      }
    }
    return arr;

  }

  public static void main(String[] args) {

    System.out.println(Arrays.toString(moveZeroes(new int[] { 1, 0, 2, 0, 9, 0, 8, 0, 7 })));
    System.out.println(Arrays.toString(moveZeroes1(new int[] { 1, 0, 2, 0, 9, 0, 8, 0, 7 })));
    System.out.println(Arrays.toString(moveZeroes2(new int[] { 1, 0, 2, 0, 9, 0, 8, 0, 7 })));

  }

}
