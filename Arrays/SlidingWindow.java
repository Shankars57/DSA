class SlidingWindow {

  public static int brute(int arr[], int idx) {
    int max = 0;
    for (int i = 0; i < arr.length; i++) {
      for (int j = i; j < arr.length; j++) {
        int sum = 0;
        for (int k = i; k <= j; k++) {
          sum += arr[k];
          if (sum == idx) {
            System.out.print(arr[k] + " ");
            max = Math.max(sum, max);
          }
        }
      }
    }
    return max;
  }

  public static int better(int arr[], int idx) {
    int max = 0;
    for (int i = 0; i < arr.length; i++) {
      int sum = 0;
      for (int j = i; j < arr.length; j++) {
        sum += arr[j];
        if (sum == idx) {
          System.out.print(arr[j] + " ");
          max = Math.max(sum, max);
        }

      }
    }
    return max;
  }

  public static void main(String[] args) {
    int array[] = { 1, 2, 3, 4, 5, 6, 7 };
    int sum = 11;
    System.out.println(brute(array, sum));
  }
}