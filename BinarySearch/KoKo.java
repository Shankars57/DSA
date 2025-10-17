import java.util.Arrays;

public class KoKo {

  static int brute(int arr[], int k) {
    int max = arr[0];
    for (int i : arr)
      if (i > max)
        max = i;
    for (int i = 1; i <= max; i++) {
      int req = func(arr, i);
      if (req <= k)
        return i;
    }
    return max;
  }

  static int func(int arr[], int hours) {
    int totalTime = 0;
    for (int i = 0; i < arr.length; i++) {
      totalTime += (arr[i] + hours - 1) / hours;
    }
    return totalTime;
  }
 static int optimal(int arr[] , int k){
  int l = 1 , h = Arrays.stream(arr).max().getAsInt();
   while(l < h){
    int mid = (l+h)/2;
    int bananas = func2(arr,mid);
    if(bananas <= k) h = mid ;
    else l = mid+1; 
   }
  return l;
 }
   static int func2(int arr[], int hours) {
    int totalTime = 0;
    for (int i = 0; i < arr.length; i++) {
      totalTime += (arr[i] + hours - 1) / hours;
    }
    return totalTime;
  }
  public static void main(String[] args) {
    int arr[] = { 3, 6, 7, 11 };
    System.out.println(brute(arr, 8));
    System.out.println(optimal(arr, 8));

  }
}
