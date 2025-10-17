import java.util.HashMap;

public class WhoHasMajority {

  public static int majority(int[] arr, int x, int y) {
    int maxValX = Integer.MIN_VALUE;
    int maxValY = Integer.MIN_VALUE;

    for (int i = 0; i < arr.length; i++) {
      int count = 1;
      for (int j = i + 1; j < arr.length; j++) {
        if ((arr[i] == x && arr[i] == arr[j])) {
          ++count;

        } else if (arr[i] == y && arr[i] == arr[j]) {
          ++count;
        }
      }
      maxValX = Math.max(maxValX, count);
      maxValY = Math.max(maxValY, count);
    }
    if (maxValX == maxValY)
      return Math.min(maxValX, maxValY);
    return Math.max(maxValX, maxValY);
  }
  public static int majorityVal(int arr[], int x, int y) {
    int countX = 1;
    int countY = 1;
    int maxValX = Integer.MIN_VALUE;
    int maxValY = Integer.MIN_VALUE;
    for (int i = 1; i < arr.length ; i++) {
      if (arr[i] == x && arr[i - 1] == arr[i]) {
        ++countX;
      } else if (arr[i] == y && arr[i - 1] == arr[i]) {
        ++countY;
      }
      maxValX = Math.max(maxValX, countX);
      maxValY = Math.max(maxValY, countY);

    }
    if (maxValX == maxValY)
      Math.max(x, y);
    return Math.max(maxValX, maxValY);
  }
 
  public static void majorityFreq(){
    int[] arr = {1,2,3,4,5,6,7,7,7,7,7,7,7,7 ,8,8,8,8,8,8};
    HashMap<Integer,Integer> map= new HashMap<>();

    // for(int i = 0 ; i<arr.length;i++){
    //   map.put(i,arr[i]);
    // }

    int x= 7 , y = 8;
    
     for(int i : arr){
      if(i==x|| i==y)
         map.put(i, map.getOrDefault(i,0 )+1);
     }
   
     System.out.println(map);
     System.out.println(Math.max(map.get(x),map.get(y)));

  }



  public static void main(String[] args) {

    int arr[] = { 1, 1, 2, 2, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5 };
    int x = 4, y = 5;

     System.out.println(majority(arr, x, y));
     System.out.println(majority(new int[] { 1, 2, 3, 4, 5, 6, 7, 8 }, 1, 7));
    System.out.println(majorityVal(new int[] { 1, 2, 3, 4, 5, 6, 7, 8 }, 1, 7));
    System.out.println(majorityVal(arr, x, y));
     System.out.println(majorityVal(new int[] { 1, 2, 3, 4, 5, 6, 7,7,7, 8 }, 1, 7));
majorityFreq();
    }
}
