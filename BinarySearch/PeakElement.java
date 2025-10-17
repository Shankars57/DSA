public class PeakElement {

  static int brute(int arr[]) {
    int ans = -1;
    for (int i = 0; i < arr.length; i++) {
      if ((i == 0 || arr[i] > arr[i - 1]) &&
          (i == arr.length - 1 || arr[i] > arr[i + 1])) {
        return arr[i];
      }
    }
    return ans;
  }

  static int optimal(int arr[]) {

    if (arr.length == 1)
      return 0;
    if (arr[0] > arr[1])
      return arr[0];
    if (arr[arr.length - 1] > arr[arr.length - 2])
      return arr[arr.length - 1];
    int l = 1, r = arr.length - 2;
    while (l <= r) { 
      int m = (l + r) / 2;
      if (arr[m - 1] < arr[m]
       && arr[m] > arr[m + 1]) {
        return m;
      }
      if (arr[m] > arr[m + 1]) {
        r = m - 1;
      } else {
        l = m + 1;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    int arr[] = { 1, 2, 1, 3, 4, 5 ,1 };
    System.out.println(brute(arr));
    System.out.println(optimal(arr));
  }
}
