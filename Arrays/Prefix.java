public class Prefix {

  public static int prefixSum(int[] arr, int st, int end) {

    int prefix[] = new int[arr.length];

    prefix[0] = arr[0];

    for (int i = 1; i < arr.length; i++) {
      prefix[i] = prefix[i - 1] + arr[i];

    }

    int sum = prefix[end] - prefix[st - 1];

    return sum;
  }

  public static void main(String[] args) {

    System.out.println(prefixSum(new int[] { 2, 4, 3, 6 }, 1, 3));

  }

}
