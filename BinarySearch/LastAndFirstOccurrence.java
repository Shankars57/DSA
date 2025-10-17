package BinarySearch;

import java.util.Arrays;

public class LastAndFirstOccurrence {

  static int[] brute(int arr[], int x) {
    int first = -1, last = -1;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == x) {
        if (first == -1)
          first = i;
        last = i;
      }

    }

    return new int[] { first, last };
  }

  static int lower(int arr[], int x) {
    int l = 0, r = arr.length - 1, ans = -1;
    while (l <= r) {
      int mid = (l + r) / 2;
      if (arr[mid] >= x) {
        ans = mid;
        r = mid - 1;
      } else {
        l = mid + 1;
      }
    }
    return ans;
  }

  static int upper(int arr[], int x) {
    int l = 0, r = arr.length - 1, ans = -1;
    while (l <= r) {
      int mid = (l + r) / 2;
      if (arr[mid] > x) {
        ans = mid;
        r = mid - 1;
      } else {
        l = mid + 1;
      }
    }
    return ans;
  }

  public static int[] searchRange(int[] nums, int target) {
    int lb = lower(nums, target);

    // Check if target exists
    if (lb == -1 || nums[lb] != target)
      return new int[] { -1, -1 };

    int ub = upper(nums, target);
    // If upper returns -1, it means all elements are <= target, so ub = nums.length
    if (ub == -1)
      ub = nums.length;

    return new int[] { lb, ub - 1 };
  }
  public int[] searchRangeOptimal(int[] nums, int target) {
    int first = -1, last = -1;

    int low = 0, high = nums.length - 1;
    // First Occurrence
    while (low <= high) {
        int mid = low + (high - low) / 2;
        if (nums[mid] == target) {
            first = mid;
            high = mid - 1; // keep searching left
        } else if (nums[mid] < target) {
            low = mid + 1;
        } else {
            high = mid - 1;
        }
    }

    low = 0; high = nums.length - 1;
    // Last Occurrence
    while (low <= high) {
        int mid = low + (high - low) / 2;
        if (nums[mid] == target) {
            last = mid;
            low = mid + 1; // keep searching right
        } else if (nums[mid] < target) {
            low = mid + 1;
        } else {
            high = mid - 1;
        }
    }

    return new int[]{first, last};
}

  public static void main(String[] args) {

    int arr[] = { 1, 2, 2, 3, 4, 5, 5, 5, 5, 6 };
    int x = 5;
    System.out.println(Arrays.toString(brute(arr, x)));
    System.out.println(Arrays.toString(brute(arr, 2)));
    System.out.println(Arrays.toString(searchRange(arr, 2)));

  }

}
