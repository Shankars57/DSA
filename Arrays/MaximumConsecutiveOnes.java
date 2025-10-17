public class MaximumConsecutiveOnes {

  public static void maxOnesBrute(int arr[]) {

    int maxValue = 0;

    for (int i = 0; i < arr.length; i++) {
      int count = 0;
      if (arr[i] == 1) {
        for (int j = i + 1; j < arr.length; j++) {
          if (arr[j] == 1) {
            count++;
          } else {
            maxValue = Math.max(count, maxValue);
            break;
          }

        }
        maxValue = Math.max(count + 1, maxValue);
      }

    }

    System.out.println(maxValue);
  }

  public static void optimal(int arr[]) {
    int maxVal = 0;
    int count = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == 1) {

        count++;

      } else {
        maxVal = Math.max(count, maxVal);
        count = 0;
      }
    }
    maxVal = Math.max(count, maxVal);
    System.out.println(maxVal);
  }

  public static void main(String[] args) {

    maxOnesBrute(new int[] { 1, 1, 0, 1, 1, 1, 0, 1, 1 });
    maxOnesBrute(new int[] { 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 0, 1, 1 });
    maxOnesBrute(new int[] { 1, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 1 });

    optimal(new int[] { 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 0, 1, 1 });

  }

}
