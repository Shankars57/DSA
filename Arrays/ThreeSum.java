import java.util.*;

public class ThreeSum {

  static List<List<Integer>> brute(int arr[]) {

    List<List<Integer>> ans = new ArrayList<>();
    HashSet<List<Integer>> set = new HashSet<>();
    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {
        for (int k = j + 1; k < arr.length; k++) {
          if (arr[i] + arr[j] + arr[k] == 0) {
            List<Integer> temp = new ArrayList<>(Arrays.asList(arr[i], arr[j], arr[k]));

            Collections.sort(temp);
            set.add(temp);
          }
        }
      }
    }
    Iterator<List<Integer>> it = set.iterator();
    while (it.hasNext()) {
      ans.add(it.next());
    }
    return ans;
  }

  static List<List<Integer>> better(int arr[]) {
    HashSet<List<Integer>> set = new HashSet<>();
    for (int i = 0; i < arr.length; i++) {
      HashSet<Integer> hashSet = new HashSet<>();
      for (int j = i + 1; j < arr.length; j++) {
        int third = -(arr[i] + arr[j]);

        if (hashSet.contains(third)) {
          List<Integer> temp = new ArrayList<>(Arrays.asList(arr[i], arr[j], third));
          Collections.sort(temp);
          set.add(temp);
        }
        hashSet.add(arr[j]);
      }
    }
    List<List<Integer>> ans = new ArrayList<>();
    Iterator<List<Integer>> it = set.iterator();
    while (it.hasNext()) {
      ans.add(it.next());
    }
    return ans;
  }

  static List<List<Integer>> optimal(int arr[]) {
    Arrays.sort(arr);
    List<List<Integer>> ans = new ArrayList<>();
    for (int i = 0; i < arr.length; i++) {

      if (i > 0 && arr[i] == arr[i - 1])
        continue;

      int j = i + 1, k = arr.length - 1;
      while (j < k) {
        int sum = arr[i] + arr[j] + arr[k];
        if (sum == 0) {
          List<Integer> temp = new ArrayList<>(Arrays.asList(arr[i] , arr[j] ,arr[k]));
          ans.add(temp);
          j++;
          k--;

        } else if (sum > 0) {
          k--;
          while (j < k && arr[k] == arr[k - 1])
            k--;
        } else {
          j++;
          while (j < k && arr[j] == arr[j + 1])
            j++;

        }
      }

    }
    return ans;
  }

  public static void main(String[] args) {

    System.out.println(brute(new int[] { -1, 0, 1, 2, -1, -4 }));
    System.out.println(better(new int[] { -1, 0, 1, 2, -1, -4 }));
    System.out.println(optimal(new int[] { -1, 0, 1, 2, -1, -4 }));

  }

}
