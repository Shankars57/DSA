public class Palindrome {

   static boolean brute(String s){
    StringBuilder str = new StringBuilder();
    int i = 0 , j = s.length()-1;
    char[] arr = s.toCharArray();
    while(i <= j){
      char temp = arr[i];
      arr[i] = arr[j];
      arr[j] = temp;
         i++;
        j--;
    }
    str.append(arr);
   
    return  str.toString().equals(s);
   }

   static boolean better(String s){
    int i = 0 ,  r = s.length()-1;
    while(i <= r){
      if(s.charAt(i++) != s.charAt(r--)){
        return false;
      }
    }
    return true;
   }

  static boolean optimal(String s){
    for(int i = 0 ; i < s.length()/2;i++){
        if(s.charAt(i) != s.charAt(s.length()-1-i)){
           return false;
        }
    }
    return true;
  }

  public static void main(String[] args) {
    String s = "abcfcba";
    if(brute(s) && optimal(s) && better(s)){
      System.out.println(s+" is a palindrome");
    }
    else{

       System.out.println(s+" is not a palindrome");

    }
    
  }
  
}
