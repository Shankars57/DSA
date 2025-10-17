import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;

public class MajorityNBy3 {

  public static void brute(int arr[]) {
    HashSet<Integer> printed = new HashSet<>();

    for (int i = 0; i < arr.length; i++) {
      if (printed.contains(arr[i]))
        continue;

      int count = 0;
      for (int j = i; j < arr.length; j++) {
        if (arr[i] == arr[j])
          count++;
      }

      if (count > (arr.length / 3)) {
        System.out.print(arr[i] + " ");
        printed.add(arr[i]);
      }
      if (printed.size() == 2)
        break;
    }
    System.out.println();
  }

  static void better(int arr[]) {
    HashMap<Integer, Integer> map = new HashMap<>();
    HashSet<Integer> set = new HashSet<>();
    for (int i : arr) {
      map.put(i, map.getOrDefault(i, 0) + 1);
    }
    for (int i : arr) {
      if (set.contains(i))
        continue;
      if (map.get(i) > arr.length / 3) {
        System.out.print(i + " ");
        set.add(i);
      }
      if (set.size() == 2)
        break;
    }
    System.out.println();
    // Another way for this , And This is better than previous loop.
    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

      if (entry.getValue() > arr.length / 3) {
        System.out.print(entry.getKey() + " ");
      }

    }
    System.out.println();
  }

  static void optimal(int arr[]) {
    Integer el1 = null, el2 = null;
    int c1 = 0, c2 = 0;
    for (int i : arr) {
      if (el1 != null && i == el1) {
        c1++;
      } else if (el2 != null && i == el2)
        c2++;
      else if (c1 == 0) {
        c1 = 1;
        el1 = i;
      } else if (c2 == 0) {
        c2 = 1;
        el2 = i;
      } else {
        c1--;
        c2--;
      }
    }
    c1 = 0;
    c2 = 0;

    for (int i : arr) {
      if (i == el1) {
        c1++;
      } else if (i == el2) {
        c2++;
      }
    }
    boolean found = false;
    if (c1 > arr.length / 3) {
      System.out.print(el1 + " ");
      found = true;
    }
    if (c2 > arr.length / 3) {
      System.out.print(el2 + " ");
      found = true;
    }
    if (!found) {
      System.out.print("No elements > n/3");
    }
    System.out.println();
  }

  public static void main(String[] args) {
    int arr[] = { 1, 1, 1, 3, 3, 3, 2, 2 };

    brute(arr);
    brute(new int[] { 1, 1, 1, 3, 3, 3, 3, 2, 2, 2 });
    System.out.println("Hashing");
    better(arr);
    better(new int[] { 1, 1, 1, 3, 3, 3, 3, 2, 2, 2 });
    System.out.println("Moore's voting algo");
    optimal(arr);
    optimal(new int[] { 1, 1, 1, 3, 3, 3, 3, 2, 2, 2 });

  }

}
