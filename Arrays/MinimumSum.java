import java.util.Arrays;

public class MinimumSum {

  public static String minSumBrute(int arr[]) {
    String sum1 = "";
    String sum2 = "";

    Arrays.sort(arr);

    for (int i = 0; i < arr.length; i++) {
      if (i % 2 == 0) {
        sum1 += arr[i];
      } else
        sum2 += arr[i];
    }

    int s1 = Integer.parseInt(sum1);
    int s2 = Integer.parseInt(sum2);

    int res = s1 + s2;
    return "" + res;
  }

  public static String minSumOptimal(int[] arr) {
    Arrays.sort(arr);

    StringBuilder num1 = new StringBuilder();
    StringBuilder num2 = new StringBuilder();

    for (int i = 0; i < arr.length; i++) {
      if (i % 2 == 0) {
        num1.append(arr[i]);
      } else {
        num2.append(arr[i]);
      }
    }

    return addStrings(num1.toString(), num2.toString());
  }
  public static String addStrings(String num1, String num2) {
    StringBuilder result = new StringBuilder();
    int i = num1.length() - 1, j = num2.length() - 1, carry = 0;

    while (i >= 0 || j >= 0 || carry > 0) {
      int digit1 = (i >= 0) ? num1.charAt(i--) - '0' : 0;
      int digit2 = (j >= 0) ? num2.charAt(j--) - '0' : 0;
      int sum = digit1 + digit2 + carry;
      result.append(sum % 10);
      carry = sum / 10;
    }

    return result.reverse().toString().replaceFirst("^0+(?!$)", "");
  }

  public static void main(String[] args) {

    System.out.println(minSumOptimal(new int[] { 2, 3, 5, 4, 8, 6 }));
    System.out.println(minSumBrute(new int[] { 0, 3, 4, 5, 7 }));

  }

}
