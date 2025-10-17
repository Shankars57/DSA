import java.util.Arrays;

public class SquareAndSort{


  public static void main(String[] args) {

    int arr[]  = {3,0,1,6,10};

   int n = arr.length;
        int[] result = new int[n];
        int left = 0, right = n - 1;
        int pos = n - 1;
        while (left <= right) {
            int leftSq = arr[left] * arr[left];
            int rightSq = arr[right] * arr[right];

            if (leftSq > rightSq) {
                result[pos] = leftSq;
                left++;
            } else {
                result[pos] = rightSq;
                right--;
            }
            pos--;
        }
        System.out.println(Arrays.toString(result));
  }
  
}