public class Minimum {

  public static int brute(int arr[]) {
    int min = arr[0];
    for (int i : arr) {
      if (i < min) {
        min = i;
      }
    }
    return min;
  }

  public static int better(int arr[]) {
    int left = 0;
    int right = arr.length - 1;
    int min = Integer.MAX_VALUE;
    while (left <= right) {
      int mid = (left + right) / 2;
      min = Math.min(min, arr[mid]);
      if (arr[left] <= arr[mid]) {
        min = Math.min(arr[left], min);
        left = mid + 1;
      } else {
        right = mid - 1;
      }
    }

    return min;
  }
  public static int optimal(int arr[]) {
    int left = 0, right = arr.length - 1;
    
    while (left < right) {
        int mid = (left + right) / 2;

       
        if (arr[mid] > arr[right]) {
            left = mid + 1;
        } else {
           
            right = mid;
        }
    }
    return arr[left]; 
}

  public static void main(String[] args) {

    int arr[] = { 4, 5, 6, 7, 0, 1, 2, 3 };
    int arr2[] = { 4, 5, 6, 7, 8, 1, 2, 3 };

    System.out.println(brute(arr));
    System.out.println(better(arr2));
    System.out.println(optimal(arr2)); 

  }

}
