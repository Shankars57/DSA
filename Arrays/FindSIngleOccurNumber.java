import java.util.HashMap;

public class FindSIngleOccurNumber {

  public static void occur(int arr[]) {

    HashMap<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < arr.length; i++) {
      map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
    }
    for (int i : arr) {
      if (map.get(i) == 1) {
        System.out.println(i);
        break;
      }
    }
    System.out.println(map);
  }

  static {
    for (int i = 0; i < 100; i++) {
      singleNumber(new int[] { 0, 0, 1 });
    }
  }

  public static int singleNumber(int[] arr) {
    int i = 0;
    for (int j : arr)
      i ^= j;
    return i;
  }

  public static void main(String[] args) {

    occur(new int[] { 1, 2, 3, 1, 2, 3, 6, 7, 7, 8, 8, 8, 8, 9 });
    System.out.println(singleNumber(new int[] { 4,1,2,1,2 }));
  }
}
