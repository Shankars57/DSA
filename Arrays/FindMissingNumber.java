import java.util.HashSet;

public class FindMissingNumber {

//Brute force

  public static void MissNumber(int arr[]){
    HashSet<Integer> set = new HashSet<>();
    for(int i : arr){
      set.add(i);
    }
    int val = 0;
    for(int i = 0 ; i <= arr.length;i++){
         if(!set.contains(i)){
          val = i;
          break;
         }
    }
    System.out.println(val);
  }


  public static void main(String[] args) {
    int arr[] = { 3, 0, 1, 4 };

    int sum = 0;
    for (int i : arr) {
      sum += i;
    }
    int n = arr.length;
    int numberSum = ((n + 1) * n) / 2;

    System.out.println(sum + " " + numberSum);

    MissNumber(arr);
    MissNumber(new int[]{1,2,6,5,4,7,3,0});

  }

}
