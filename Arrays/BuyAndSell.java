public class BuyAndSell {

  public static int buy122Brute(int arr[]) {

    int profit = 0;
    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {
        if (arr[j] > arr[i]) {
          profit += arr[j] - arr[i];
        }
      }
    }
    return profit;
  } public static int buy122Optimal(int arr[]) {

    int profit = 0;
    for (int i = 1; i < arr.length; i++) {

      if(arr[i] > arr[i-1]){
        profit += arr[i] - arr[i-1];
      }
      
      
    }
    return profit;
  }



  public static void main(String[] args) {
     System.out.println(buy122Brute(new int[]{7,1,5,3,6,4}));
     System.out.println(buy122Optimal(new int[]{7,1,5,3,6,4}));
  }

}
