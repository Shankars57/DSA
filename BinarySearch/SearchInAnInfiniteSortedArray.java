package BinarySearch;

public class SearchInAnInfiniteSortedArray {

  public static int searchBrute(int arr[], int x) {
    int i = 0;
    while (true) {
      if (arr[i] == x)
        return i;
      if (arr[i] > x)
        return -1;
      i++;
    }

  }

  public static int binarySearch(int[] arr, int x, int left, int right) {
    int ans = -1;
    while (left < right) {
      int mid = (left + right) / 2;
      if (arr[mid] == x) {
        return mid;
      } else if (arr[mid] > x) {
        right = mid - 1;

      } else {
        left = mid + 1;
        ans = mid;
      }
    }
    return ans - 1;
  }

  public static int searchOptimal(int arr[], int x) {
    if (arr[0] == x )
      return 0;
    if(arr[arr.length - 1] == x)return arr.length-1;
    
    int i = 1;
    while (arr[i] < x) {
      i = i*2;
      if (arr[i] == x) {
        return i;
      }
    }
    return binarySearch(arr, x, (i / 2) + 1, i - 1);
  }

  public static void main(String[] args) {

    System.out.println(searchBrute(new int[] { 10, 20, 30, 50, 50 }, 40));
    System.out.println(searchOptimal(new int[] { 10, 20, 30, 50, 50 }, 50));
    System.out.println(searchOptimal(new int[] { 10, 20, 30, 50, 50, 60 , 70 }, 60));
  }

}
