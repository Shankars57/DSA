public class ReverseString {

  public static void main(String[] args) {
    String s = "Shankar";
    int i = 0, r = s.length() - 1;
    char[] arr = s.toCharArray();
    while (i <= r) {
      char temp = arr[i];
      arr[i] = arr[r];
      arr[r] = temp;
      r--;
      i++;
    }
    System.out.println(new String(arr));
  }

}
