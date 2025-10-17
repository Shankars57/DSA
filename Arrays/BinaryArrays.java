import java.util.HashMap;

public class BinaryArrays {

  public static int ones(int arr[]) {

    int maxVal = 1;

    for (int i = 0; i < arr.length; i++) {
      int count = 0;
      if (arr[i] == 1) {
        for (int j = i + 1; j < arr.length; j++) {
          if (arr[j] == 1) {
            count++;
          } else {
            break;
          }
          maxVal = Math.max(maxVal, count + 1);
        }

      }
    }
    return maxVal;

  }

  public static int hashMap(int arr[]) {

    HashMap<Integer, Integer> map = new HashMap<>();

    for (int num : arr) {
      if (num == 1) {
        map.put(num, map.getOrDefault(num, 0) + 1);
      }
    }
    return map.get(1);
  }


  public static int max1_s(int arr[]){
    int maxVal = 0;
    int count = 0 ;
    for(int i : arr){
      if(i == 1){
        count++;
        maxVal= Math.max(maxVal, count);
      }
      else {
        count=0;
      }
    }
    return maxVal;
  }

  public static void main(String[] args) {

    System.out.println(ones(new int[] { 1, 1, 0, 1, 1, 1 }));
    System.out.println(ones(new int[] { 1, 0, 1, 1, 0, 1 }));
    System.out.println(ones(new int[] {
        1,
        0,
        1, 1, 1,
        0,
        1, 1, 1, 1, 1, 1 }));

    System.out.println(hashMap(new int[] {
        1,
        0,
        1, 1, 1,
        0,
        1, 1, 1, 1, 1, 1 }));

        System.out.println(max1_s(new int[] {
        1,
        0,
        1, 1, 1,
        0,
        1, 1, 1, 1, 1, 1 }));

  }

}