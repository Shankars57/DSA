import java.util.*;

public class SortVowels {

  static String sol(String s){
    String vowels = "aeiouAEIOU";
        Set<Character> set = new HashSet<>();
        for (char c : vowels.toCharArray()) set.add(c);

      
        List<Character> vowelList = new ArrayList<>();
        for (char c : s.toCharArray()) {
            if (set.contains(c)) vowelList.add(c);
        }
        Collections.sort(vowelList);
        StringBuilder sb = new StringBuilder();
        int idx = 0;
        for (char c : s.toCharArray()) {
            if (set.contains(c)) {
                sb.append(vowelList.get(idx++));
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
  }
  public static void main(String[] args) {


    System.out.println(sol("leetcode"));
    
  }
  
}
