import java.util.Arrays;

public class Merge {

  static void solution(int nums1[], int m, int nums2[], int n) {

    int j = 0;

    for (int i = m; i < m + n; i++) {

      nums1[i] = nums2[j++];

    }

    Arrays.sort(nums1);

    System.out.println(Arrays.toString(nums1));

  }

  public static void main(String[] args) {

    int num1[] = { 1, 2, 3, 0, 0, 0 };
    int m = 3;
    int num2[] = { 2, 3, 6 };

    int n = 3;

    System.out.println(m + " " + n);
    solution(num1, m, num2, n);

  }

}
