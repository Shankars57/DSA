import java.util.*;

class MeBrute {
  MeBrute(int arr[]) {
    int res = -1;
    for (int i = 0; i < arr.length; i++) {
      int count = 0;
      for (int j = 0; j < arr.length; j++) {
        if (arr[i] == arr[j]) {
          count++;
        }
      }
      if (count > (arr.length) / 2) {
        res = arr[i];
      }
    }
    System.out.println(res);
  }
}

class InnerMajorityElement {
  InnerMajorityElement(int arr[]) {
    int res = -1;
    HashMap<Integer, Integer> freq = new HashMap<>();
    for (int i : arr) {
      freq.put(i, freq.getOrDefault(i, 0) + 1);
    }

    for (int i : arr) {
      if (freq.get(i) > (arr.length) / 2) {

        res = i;

      }

    }
    System.out.println(res);
  }

}

class MooreAlgo {

  MooreAlgo(int[] arr) {
    int el = arr[0], count = 0;
    for (int i = 0; i < arr.length; i++) {
      if (count == 0) {
        count = 1;
        el = arr[i];
      } else if (arr[i] == el) {
        count = count + 1;
      } else
        count--;
    }
   int count1 = 0;
   for(int i = 0 ; i<arr.length ; i++){
       if(arr[i] == el) count1++;
   }
   if(count1 > arr.length/2) {System.out.println(el); return;}
   else System.out.println(-1);
  }

}

public class MajorityElement {

  public static void main(String[] args) {

    MeBrute m1 = new MeBrute(new int[] { 1, 1, 1, 2, 2, 2, 2, 3, 3, 2, 2, 2, 4 });
    InnerMajorityElement m2 = new InnerMajorityElement(new int[] { 1, 1, 1, 2, 2, 2, 2, 3, 3, 2, 2, 2, 4 });
    MooreAlgo m3 = new MooreAlgo(new int[] { 1, 1, 1, 2, 2, 2, 2, 3, 3, 2, 2, 2, 4 });
  }

}
