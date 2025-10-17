public class SubsequenceString {

  static boolean brute(String s1, String s2) {

    StringBuilder str = new StringBuilder();

    int l = 0, j = 0;
    int m = s1.length(), n = s2.length();
    while (l < m && j < n) {
      if (s1.charAt(l) == s2.charAt(j)) {
        str.append(s1.charAt(l));
        l++;
        j++;
      }
      l++;
    }

    return str.toString().contains(s2);
  }

  public static void main(String[] args) {

    String s1 = "abcde";
    String s2 = "ace";
    if (brute(s1, s2)) {
      System.out.println(s2 + " is a subsequence string of " + s1);
    }else {
      System.out.println(s2 + " is not a subsequence string of " + s1);
    }

  }

}
