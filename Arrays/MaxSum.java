public class MaxSum {


  public static int maxSum(int arr[]){
    int maxVal = Integer.MIN_VALUE;
    for(int i = 0 ; i<arr.length ; i++){
      int sum = 0;
      for(int j = i ; j < arr.length ;j++){
        sum += arr[j];
        maxVal = Math.max(sum,maxVal);
      }
    }
    return maxVal;
  }

public static int maxSubArrayPrefix(int[] arr) {
    int maxSum = Integer.MIN_VALUE;
    int prefixSum = 0;
    int minPrefix = 0;

    for (int num : arr) {
        prefixSum += num;
        maxSum = Math.max(maxSum, prefixSum - minPrefix);
        minPrefix = Math.min(minPrefix, prefixSum);
    }

    return maxSum;
}







  public static void main(String[] args) {



    System.out.println(maxSum(new int[]{1,2,-3,1,4}));
    System.out.println(maxSum(new int[]{1,2,-3,1,-4}));
    System.out.println(maxSum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    System.out.println(maxSubArrayPrefix(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    
  }
  
}
