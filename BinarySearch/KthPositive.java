import java.util.Arrays;

public class KthPositive {

  static int brute(int arr[], int k) {

    int i = 0;

    for (i = 0; i < arr.length; i++) {
      if (arr[i] <= k) {
        k++;
      } else {
        break;
      }

    }

    return k;
  }


  static int optimal(int arr[] , int k){
    int high = arr.length - 1;
    int left = arr[0];
    while(left <= high){
      int mid = (high - left)/2+left;
      int missing = arr[mid] - (mid+1);
      if(missing < k) {
        left = mid + 1;
      }
      else {
        high = mid - 1;
      }
    }

    // return (high+1+k);
    return left + k;
  }

  public static void main(String[] args) {
    int arr[] = { 2, 3, 4, 7, 11 };
    int k = 5;
    System.err.println(brute(arr, k));
    System.err.println(optimal(arr, k));

  }

}
