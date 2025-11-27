package first;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PairSum {

    
    public static List<List<Integer>> findPairsWithSum(int[] arr, int s) {
       
        Arrays.sort(arr);
        
        List<List<Integer>> resultPairs = new ArrayList<>();
        int n = arr.length;
        
        // 2. Initialize pointers
        int left = 0;
        int right = n - 1;

        // 3. Iterate and Find Pairs
        while (left < right) {
            int currentSum = arr[left] + arr[right];

            if (currentSum == s) {
                // Pair found!
                // Add the pair to the results. Since the array is sorted and
                // left < right, arr[left] <= arr[right] is guaranteed.
                // We must use a list for the pair to match the required return type.
                List<Integer> pair = new ArrayList<>();
                pair.add(arr[left]);
                pair.add(arr[right]);
                resultPairs.add(pair);

                // Move both pointers to look for new pairs.
                left++;
                right--;
                
            } else if (currentSum < s) {
                // Sum is too small, need a larger first element.
                left++;
            } else { // currentSum > s
                // Sum is too large, need a smaller second element.
                right--;
            }
        }
        
        
        Collections.sort(resultPairs, new Comparator<List<Integer>>() {
            @Override
            public int compare(List<Integer> p1, List<Integer> p2) {
                // Sort by first element (p1.get(0)) in non-decreasing order
                if (!p1.get(0).equals(p2.get(0))) {
                    return p1.get(0) - p2.get(0);
                }
                // In case of a tie, sort by the second element (p1.get(1))
                return p1.get(1) - p2.get(1);
            }
        });

        return resultPairs;
    }
    
    // Helper method to format and print the output
    public static void printPairs(List<List<Integer>> pairs) {
        for (List<Integer> pair : pairs) {
            System.out.println(pair.get(0) + " " + pair.get(1));
        }
    }

    // Main method for testing the Sample Cases
    public static void main(String[] args) {
        // --- Sample Case 1 ---
        System.out.println("Sample Case 1:");
        int[] arr1 = {1, 2, 3, 4, 5};
        int s1 = 5;
        List<List<Integer>> result1 = findPairsWithSum(arr1, s1);
        printPairs(result1);
        // Expected Output:
        // 1 4
        // 2 3
        
        System.out.println("--------------------");

        // --- Explanation Example ---
        System.out.println("Explanation Example:");
        int[] arr2 = {1, 3, 5, 6, 4, 2, 7, 8, -1, 0, 9, 10, -2, 11, 12};
        int s2 = 7;
        List<List<Integer>> result2 = findPairsWithSum(arr2, s2);
        printPairs(result2);
        // Expected Output:
        // -2 9
        // -1 8
        // 0 7
        // 1 6
        // 2 5
        // 3 4
    }
}

