import java.util.*;

public class MedianOfArrays1 {

  static double brute(int arr1[], int arr2[]) {

    int m = arr1.length;
    int n = arr2.length;
    int arr3[] = new int[m + n];

    int i = 0, j = 0, k = 0;

    while (i < m && j < n) {
      if (arr1[i] <= arr2[j]) {
        arr3[k++] = arr1[i++];
      } else {
        arr3[k++] = arr2[j++];
      }
    }

    while (i < m) {
      arr3[k++] = arr1[i++];
    }
    while (j < n) {
      arr3[k++] = arr2[j++];
    }

    int ans = m + n;

    System.out.println(Arrays.toString(arr3));

    if (ans % 2 == 1) {
      return arr3[ans / 2];
    }

    return (arr3[ans / 2] + arr3[ans / 2 - 1]) / 2.0;
  }

 static double optimal(int arr1[], int arr2[]) {

    int m = arr1.length;
    int n = arr2.length;
    int count = 0;
    int e1 = -1, e2 = -1;
    int i = 0, j = 0;
    int idx1 = (m + n) / 2;     
    int idx2 = idx1 - 1;        
    while (i < m && j < n) {
        int val;
        if (arr1[i] < arr2[j]) {
            val = arr1[i++];
        } else {
            val = arr2[j++];
        }

        if (count == idx1) e1 = val;
        if (count == idx2) e2 = val;
        count++;
    }

    while (i < m) {
        int val = arr1[i++];
        if (count == idx1) e1 = val;
        if (count == idx2) e2 = val;
        count++;
    }

    while (j < n) {
        int val = arr2[j++];
        if (count == idx1) e1 = val;
        if (count == idx2) e2 = val;
        count++;
    }

  
    if ((m + n) % 2 == 1) {
        return e1;   
    } else {
        return (e1 + e2) / 2.0;  
    }
}

  public static void main(String[] args) {

    int arr1[] = { 1, 2, 3, 4 };
    int arr2[] = { 5, 6, 7 };
    System.out.println(brute(arr1, arr2)); 
    System.out.println(optimal(arr1, arr2)); 

  }
}
