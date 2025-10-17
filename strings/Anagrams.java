import java.util.*;

public class Anagrams {
  static boolean brute(String s1, String s2) {
    char[] ch1 = s1.toCharArray();
    char[] ch2 = s2.toCharArray();
    Arrays.sort(ch1);
    Arrays.sort(ch2);
    return Arrays.equals(ch1, ch2);
  }

  static boolean better(String s1, String s2) {

    HashMap<Character, Integer> freq = new HashMap<>();

    for (char i : s1.toCharArray()) {
      freq.put(i, freq.getOrDefault(i, 0) + 1);
    }

    for(char i : s2.toCharArray()){
      if(!freq.containsKey(i)) return false;
      freq.put(i,freq.get(i)-1);
      if(freq.get(i) == 0) freq.remove(i);
    }
    return freq.isEmpty();
  }
  static boolean optimal(String s1 , String s2){
     int[] freq = new int[26];
     for(int i : s1.toCharArray()){
          freq[i-'a']++;
     }
     for(int i : s2.toCharArray()){
          freq[i-'a']--;

          if(freq[i-'a'] < 0) return false;
     }
    return true;
  }

  public static void main(String[] args) {

    String s1 = "eat";
    String s2 = "ate";
    System.out.println(brute(s1, s2));
    System.out.println(better(s1, s2));
    System.out.println(optimal(s1, s2));

  }
}