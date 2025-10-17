import java.util.*;

public class FourSum {

  // ✅ Brute Force: O(n^4)
  static List<List<Integer>> brute(int[] arr, int target) {
    HashSet<List<Integer>> set = new HashSet<>();

    int n = arr.length;
    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        for (int k = j + 1; k < n; k++) {
          for (int l = k + 1; l < n; l++) {
            if (arr[i] + arr[j] + arr[k] + arr[l] == target) {
              List<Integer> quad = Arrays.asList(arr[i], arr[j], arr[k], arr[l]);
              Collections.sort(quad);
              set.add(quad);
            }
          }
        }
      }
    }

    return new ArrayList<>(set);
  }

  // ✅ Better: O(n^3 * log(set size)) using HashSet and 3 loops + 1 hashmap
  static List<List<Integer>> better(int[] arr, int target) {
    int n = arr.length;
    HashSet<List<Integer>> set = new HashSet<>();

    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        HashSet<Integer> hashSet = new HashSet<>();
        for (int k = j + 1; k < n; k++) {
          int fourth = target - (arr[i] + arr[j] + arr[k]);

          if (hashSet.contains(fourth)) {
            List<Integer> quad = Arrays.asList(arr[i], arr[j], arr[k], fourth);
            Collections.sort(quad);
            set.add(quad);
          }
          hashSet.add(arr[k]);
        }
      }
    }

    return new ArrayList<>(set);
  }

  // ✅ Optimal: O(n^3) using sorting + 2 pointers
  static List<List<Integer>> optimal(int[] arr, int target) {
    Arrays.sort(arr);
    List<List<Integer>> result = new ArrayList<>();
    int n = arr.length;

    for (int i = 0; i < n; i++) {
      if (i > 0 && arr[i] == arr[i - 1])
        continue;

      for (int j = i + 1; j < n; j++) {
        if (j > i + 1 && arr[j] == arr[j - 1])
          continue;

        int left = j + 1, right = n - 1;

        while (left < right) {
          long sum = (long) arr[i] + arr[j] + arr[left] + arr[right]; // to avoid overflow

          if (sum == target) {
            result.add(Arrays.asList(arr[i], arr[j], arr[left], arr[right]));

            left++;
            right--;

            while (left < right && arr[left] == arr[left - 1])
              left++;
            while (left < right && arr[right] == arr[right + 1])
              right--;
          } else if (sum < target) {
            left++;
          } else {
            right--;
          }
        }
      }
    }

    return result;
  }

  public static void main(String[] args) {
    int[] nums = { 1, 0, -1, 0, -2, 2 };
    int target = 0;

    System.out.println("Brute Force:");
    System.out.println(brute(nums, target));

    System.out.println("\nBetter:");
    System.out.println(better(nums, target));

    System.out.println("\nOptimal:");
    System.out.println(optimal(nums, target));
  }
}
