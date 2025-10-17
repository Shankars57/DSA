import java.util.*;

public class MinimizeAndMaximumDistGas {

  static double brute(int arr[], int k) {
    int n = arr.length;
    int[] howMany = new int[n - 1];
    while (k-- > 0) {
      double maxGap = -1;
      int idx = -1;
      for (int i = 0; i < n - 1; i++) {
        double diff = arr[i + 1] - arr[i];
        double sectionLength = diff / (howMany[i] + 1);
        if (sectionLength > maxGap) {
          maxGap = sectionLength;
          idx = i;
        }
      }

      howMany[idx]++;
    }

    double answer = 0;
    for (int i = 0; i < n - 1; i++) {
      double diff = arr[i + 1] - arr[i];
      double sectionLength = diff / (howMany[i] + 1);
      answer = Math.max(answer, sectionLength);
    }

    return answer;
  }
  static class Gap {
        double length;
        int count;

        Gap(double length) {
            this.length = length;
            this.count = 0;
        }

        double getMaxSection() {
            return length / (count + 1);
        }
    }

    static double optimal(int arr[], int k) {
        int n = arr.length;

        // Max heap (largest section first)
        PriorityQueue<Gap> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b.getMaxSection(), a.getMaxSection())
        );

       
        for (int i = 0; i < n - 1; i++) {
            pq.add(new Gap(arr[i+1] - arr[i]));
        }

        
        while (k-- > 0) {
            Gap g = pq.poll();   
            g.count++;           
            pq.add(g);          
        }

        
        return pq.peek().getMaxSection();
    }


  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 7 };
    int k = 2;
    System.out.println(brute(arr, k)); 
    System.out.println(optimal(arr, k)); 

    int[] arr2 = new int[5];

    for(int i = 0 ; i <=2 ; i++){
      arr2[i]++;
    }

    System.out.println(Arrays.toString(arr2));


    PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());

    for(int i : arr){
      q.add(i);
      if(i == 7){
        q.poll();
      }
    }

    System.out.println(q.peek());



   
    
}

   


}
