
import java.util.*;

class Even {
  Even(int[] nums) {
    HashMap<Integer, Integer> freq = new HashMap<>();
    int res = -1;
    int min = Integer.MAX_VALUE;
    for (int i : nums) {
      freq.put(i, freq.getOrDefault(i, 0) + 1);

    }
    for (int i : nums) {

      if (freq.get(i) % 2 == 0 && (i % 2) == 0) {
        min = Math.min(min, i);

        if (i > 0) {
          res = min;
        } else {

          res = 0;

        }

      }
    }
    System.out.println(res);
  }
}

public class EvenFreq {

  public static void main(String[] args) {
    int arr[] = { 2, 2, 1, 4, 4 };
    Even e = new Even(arr);
    e = new Even(new int[] { 0, 0, 0, 0 });
    e = new Even(new int[] { 1, 2, 3, 4 });

  }

}
