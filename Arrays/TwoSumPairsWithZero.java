
import java.util.*;

public class TwoSumPairsWithZero {

  public static ArrayList<ArrayList<Integer>> getPairs(int arr[]) {
  Arrays.sort(arr); // Required for two-pointer approach

    ArrayList<ArrayList<Integer>> res = new ArrayList<>();
    HashSet<String> seenPairs = new HashSet<>();

    int left = 0;
    int right = arr.length - 1;

    while (left < right) {
      int sum = arr[left] + arr[right];
      if (sum == 0) {
        int a = arr[left];
        int b = arr[right];
        String key = a + "," + b;

        if (!seenPairs.contains(key)) {
          ArrayList<Integer> pair = new ArrayList<>();
          pair.add(a);
          pair.add(b);
          res.add(pair);
          seenPairs.add(key); 
        }

        left++;
        right--;
      } else if (sum < 0) {
        left++;
      } else {
        right--;
      }
    }

    return res;
  }

  public static void main(String[] agr) {
    int arr[] = { -1, 0, 1, 2, -1, -4,-1,1 };
    System.out.println(getPairs(arr));

  }

}
