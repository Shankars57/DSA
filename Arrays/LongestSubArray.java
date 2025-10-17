import java.util.Arrays;
import java.util.HashSet;

public class LongestSubArray {
  public static boolean ls(int arr[], int num) {
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == num) {
        return true;
      }
    }
    return false;
  }

  public static int longBruteForce(int arr[]) {
    int len = 0;
    for (int i = 0; i < arr.length; i++) {
      int current = arr[i];
      int count = 1;
      int next = current + 1;
      while (ls(arr, next)) {
        count++;
        next++;
      }
      len = Math.max(len, count);
    }
    return len;
  }

  public static int longBetter(int arr[]) {
    Arrays.sort(arr);
    int len = 1;
    int lastElement = Integer.MIN_VALUE;
    int count = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] - 1 == lastElement) {
        count++;
        lastElement = arr[i];

      } else if (arr[i] != lastElement) {
        count = 1;
        lastElement = arr[i];
      }

      len = Math.max(len, count);
    }

    return len;
  }

  public static int longOptimal(int arr[]) {
    HashSet<Integer> ele = new HashSet<>();
    for (int num : arr) {
      ele.add(num);
    }
    int len = 1;
    for (int n : arr) {

      if (!ele.contains(n - 1)) {
        int x = n;
        int count = 1;
        while (ele.contains(x + 1)) {

          x++;
          count++;
        }
        len = Math.max(count, len);

      }

    }
    return len;
  }

  public static void main(String[] args) {
    int arr[] = { 1, 1, 1, 2, 2, 2, 4, 3, 100, 101, 101, 102 };
    System.out.println(longBruteForce(arr));
    System.out.println(longBetter(arr));
    System.out.println(longOptimal(arr));

  }
}
