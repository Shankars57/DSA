import java.util.*;

public class VowelSpellCheck {
    static String deVowel(String word) {
        StringBuilder str = new StringBuilder();
        for (char i : word.toCharArray()) {
            str.append(isVowel(i) ? "*" : i);
        }
        return str.toString();
    }
    static boolean isVowel(char i) {
        char c = Character.toLowerCase(i);
        return (c == 'a' || c == 'i' || c == 'e' || c == 'o' || c == 'u');
    }
    static String[] sol(String words[], String queries[]) {
        HashSet<String> set = new HashSet<>();
        HashMap<String, String> consonant = new HashMap<>();
        HashMap<String, String> isCaseSensitive = new HashMap<>();
        List<String> res = new ArrayList<>();
        for (String word : words) {
            set.add(word);
            isCaseSensitive.putIfAbsent(word.toLowerCase(), word);
            consonant.putIfAbsent(deVowel(word.toLowerCase()), word);
        }
        for (String query : queries) {
            if (set.contains(query)) {
                res.add(query);
            } else if (isCaseSensitive.containsKey(query.toLowerCase())) {
                res.add(isCaseSensitive.get(query.toLowerCase()));
            } else if (consonant.containsKey(deVowel(query.toLowerCase()))) {
                res.add(consonant.get(deVowel(query.toLowerCase())));
            } else {
                res.add("");
            }
        }
        return res.toArray(new String[0]);
    }
    public static void main(String[] args) {
        String wordsList[]  = {"KiTe","kite","hare","Hare"};
        String queries[] ={"kite","Kite","KiTe","Hare","HARE","Hear","hear","keti","keet","keto"};

        System.out.println(Arrays.toString(sol(wordsList, queries)));
    }
}
