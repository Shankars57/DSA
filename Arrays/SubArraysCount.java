import java.util.*;

public class SubArraysCount {

  public static int subArraysBrute(int arr[], int s) {

    int count = 0;
    for (int i = 0; i < arr.length; i++) {
      for (int j = i; j < arr.length; j++) {
        int sum = 0;
        for (int k = i; k <= j; k++) {
          sum += arr[k];
        }
        if (sum == s) {
          count++;
        }
      }

    }

    return count;

  }

  public static int subArraysBetter(int arr[], int s) {

    int count = 0;
    for (int i = 0; i < arr.length; i++) {
      int sum = 0;
      for (int j = i; j < arr.length; j++) {
        sum += arr[j];
        if (sum == s) {
          count++;

        }
      }

    }

    return count;

  }

  public static int subArraysOptimal(int arr[], int s) {

    int count = 0;
    int prefix = 0;

    HashMap<Integer, Integer> map = new HashMap<>();
    map.put(0, 1);

    for (int i = 0; i < arr.length; i++) {
      prefix += arr[i];
      int remove = prefix - s;
      count += map.getOrDefault(remove, 0);
      map.put(prefix, map.getOrDefault(prefix, 0) + 1);
    }
    return count;

  }

  public static void main(String[] args) {

    int arr[] = { 1, 2, 3, -3, 1, 1, 1, 4, 2, -3 };

    System.out.println(subArraysBrute(arr, 3));
    System.out.println(subArraysBetter(arr, 3));
    System.out.println(subArraysOptimal(arr, 3));

  }

}
