import java.util.*;

public class LeftMostRepeatingCharacter {
  static int brute(String s){
    for(int i = 0 ; i < s.length() ; i++ ){
      for(int j = i+1 ; j < s.length() ; j++){
        if(s.charAt(i) == s.charAt(j)) return i;
      }
    }
    return -1;
  }

  static int better(String s){
    HashMap<Character,Integer> map = new HashMap<>();

     for(char i : s.toCharArray()){
      map.put(i,map.getOrDefault(i, 0)+1);
     }
  
     int j = 0 ;
     
   System.out.println(map);
     for(char i : map.keySet()){
       if(map.get(i) > 1)
          return j;
         j++;
     }
    return -1;
  }



  public static void main(String[] args) {

    System.out.println(brute("abbc"));
    System.out.println(better("abac"));
    
    
  }
}
