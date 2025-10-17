import java.util.Arrays;
import java.util.HashMap;

public class AnagramsOfAStrings {

  static {
    for (int i = 0; i < 500; i++) {
      isAnagramOptimal("", "a");
    }
  }

  public static boolean isAnagramOptimal(String s, String t) {
    s = s.toLowerCase().replaceAll("[^a-z]", "");
    t = t.toLowerCase().replaceAll("[^a-z]", "");

    if (s.length() != t.length())
      return false;

    int ch[] = new int[26];

    for (char i : s.toCharArray()) {

      ch[i - 'a']++;

    }
    for (char i : t.toCharArray()) {

      ch[i - 'a']--;

      if (ch[i - 'a'] < 0)
        return false;

    }

    return true;

  }

  public static boolean isAnagramBetter(String s, String t) {

    s = s.toLowerCase().replaceAll("[^a-z]", "");
    t = t.toLowerCase().replaceAll("[^a-z]", "");

    if (s.length() != t.length())
      return false;

    char[] sArr = s.toCharArray();
    char[] tArr = t.toCharArray();

    Arrays.sort(sArr);
    Arrays.sort(tArr);

    return Arrays.equals(sArr, tArr);
  }

  public static boolean isAnagramHashing(String s, String t) {
    s = s.toLowerCase().replaceAll("[^a-z]", "");
    t = t.toLowerCase().replaceAll("[^a-z]", "");

    if (s.length() != t.length())
      return false;

    HashMap<Character, Integer> fq = new HashMap<>();

    for (char i : s.toCharArray()) {
      fq.put(i, fq.getOrDefault(i, 0) + 1);
    }

    for (char i : t.toCharArray()) {
      if (!fq.containsKey(i))
        return false;

      fq.put(i, fq.get(i) - 1);

      if (fq.get(i) == 0)
        fq.remove(i);

    }

    return fq.isEmpty();

  }

  public static void main(String[] args) {

    System.out.println(isAnagramBetter("bat", "table"));
    System.out.println(isAnagramOptimal("bat", "tab"));
    System.out.println(isAnagramHashing("bat", "tab"));

    String s = "name";
    int ch[] = new int[26];

    for (int i : s.toCharArray()) {
      ch[i - 'a']++;

    }
    // Move zeroes to corner or edge.

    int j = -1;

    for (int i = 0; i < ch.length; i++) {
      if (ch[i] == 0) {
        j = i;
        break;
      }
    }
    for (int i = j; i < ch.length; i++) {
      if (ch[i] != 0) {
        int temp = ch[j];
        ch[j] = ch[i];
        ch[i] = temp;
        j++;
      }
    }

    System.out.println(Arrays.toString(ch));

  }

}
