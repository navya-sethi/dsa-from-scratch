
import java.util.*;

class Solution {
    public String getPermutation(int n, int k) {

        // Step 1: Calculate factorials
        int[] fact = new int[n + 1];
        fact[0] = 1;

        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i;
        }

        // Step 2: Store available numbers
        List<Integer> nums = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            nums.add(i);
        }

        // Convert k to 0-based indexing
        k--;

        StringBuilder ans = new StringBuilder();

        // Step 3: Find each digit
        for (int i = n; i >= 1; i--) {

            int index = k / fact[i - 1];

            ans.append(nums.get(index));

            nums.remove(index);

            k = k % fact[i - 1];
        }

        return ans.toString();
    }
}
