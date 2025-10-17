//package BinarySearch;
public class Sqrt {

  public static int sqrtBrute(int x) {

    int i = 1;
    while (i * i <= x) {
      i++;
    }
    return (i - 1);
  }

  public static int sqrtNaive(int n) {
    int ans = 1;
    for (int i = 1; i * i <= n; i++) {
        ans = i;
    }
    return ans;
  }

  public static int sqrtOptimal(int x) {
    int left = 0, right = x;

    int ans = -1;

    while (left <= right) {
      int mid = (left + right) / 2;
      if (mid * mid == x) {
        return mid;
      } else if (mid * mid > x) {
        right = mid - 1;

      } else {
        left = mid + 1;
        ans = mid;
      }
    }
    return ans;
  }

  public static void main(String[] args) {

    System.out.println(sqrtBrute(25));
    System.out.println(sqrtBrute(49));
    System.out.println(sqrtOptimal(49));
    System.out.println(sqrtNaive(49));

  }

}
