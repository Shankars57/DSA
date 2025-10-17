import java.util.HashSet;
import java.util.Set;

public class Erasure {

    static int sol(int arr[]) {
        Set<Integer> set = new HashSet<>();
        int left = 0, sum = 0, max = 0;

        for (int right = 0; right < arr.length; right++) {
            while (set.contains(arr[right])) {
                set.remove(arr[left]);
                sum -= arr[left];
                left++;
            }
            set.add(arr[right]);
            sum += arr[right];
            max = Math.max(max, sum);
        }
        return max;
    }

    public static void main(String[] args) {
        int arr[] = { 4, 2, 4, 5, 6 };
        System.out.println(sol(arr));
    }
}
