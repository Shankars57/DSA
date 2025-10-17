import java.util.*;

public class GroupedAnagrams {

  static List<List<String>> sol(String[] str) {

    List<List<String>> res = new ArrayList<>();
    Set<List<String>> s = new HashSet<>();
    for (int i = 0; i < str.length; i++) {
      List<String> added = new ArrayList<>();
     if(str[i] != " ") added.add(str[i]);
      for (int j = i + 1; j < str.length; j++) {
        if (isAnagrams(str[i], str[j] )  ) {
          added.add(str[j]);
        }
      }
      s.add(added);
     
    } 
   

     System.out.println(s);
     for(List<String> i : s){
      if(!res.contains(i))
            res.add(i);
     }
     System.out.println(res);
    return res;
  }

  static boolean isAnagrams(String s1, String s2) {
    int[] freq = new int[26];
    for (int i : s1.toCharArray()) {
      freq[i - 'a']++;
    }
    for (int i : s2.toCharArray()) {
      freq[i - 'a']--;

      if (freq[i - 'a'] < 0)
        return false;
    }
    return true;
  }
  static List<List<String>> sol2(String[] str) {
        Map<String, List<String>> map = new HashMap<>();
        for (String word : str) {
           
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(map.values());
    }

  public static void main(String[] args) {
    String[] str = { "eat", "tea", "tan", "ate", "nat", "bat" };
    System.out.println(sol(str));
    System.out.println(sol2(str));
  }
}
