import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class UnionArrays {

  public static void UnionBruteForce(int arr1[], int[] arr2) {
    HashSet<Integer> set = new HashSet<>();
    for (int i : arr1) {
      set.add(i);
    }
    for (int i : arr2) {
      set.add(i);
    }

    List<Integer> union = new ArrayList<>();

    for (int i : set) {

      union.add(i);

    }

    System.out.println(set + " and size will be :- " + set.size() + " " + union);
  }

  public static void unionOptimal(int[] arr1, int[] arr2) {

    int n1 = arr1.length;
    int n2 = arr2.length;
    List<Integer> union = new ArrayList<>();
    int i = 0, j = 0;

    while(i < n1 && j <n2){
    if(arr1[i] <= arr2[j]){
    if(union.contains(i)){
      arr1[i] = arr2[j];
    }
    }

    }

  }

  public static void main(String[] args) {

    UnionBruteForce(new int[] { 1, 2, 3, 4, 5, 6 }, new int[] { 1, 2, 3, 4, 5, 6, 7 });
    
    
  }

}
