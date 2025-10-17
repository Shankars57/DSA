public class NthRoot {

  static int brute(int num, int root) {
    for (int i = 1; i <= num; i++) {
      long ans = 1;
      for (int j = 1; j <= root; j++) {
        ans *= i;
        if (ans > num)
          break;
      }
      if (ans == num)
        return i;
    }
    return -1;
  }

  static long helper(int base, int power, int num) {
    long ans = 1;
    for (int i = 1; i <= power; i++) {
      ans *= base;
      if (ans > num)
        return (long) num + 1;
    }

    return ans;
  }

  static int optimal(int num, int root) {
    int l = 1, h = num;
    while (l <= h) {
      int m = (l + h) / 2;
      long val = helper(m, root, num);
      if (val == num)
        return m;
      if (val > num)
        h = m - 1;
      else
        l = m + 1;
    }
    return -1;
  }

  public static void main(String[] args) {
    System.out.println(brute(27, 3));
    System.out.println(optimal(27, 3));
    System.out.println(optimal(69, 4));
    System.out.println(optimal(256, 4));
  }

}
