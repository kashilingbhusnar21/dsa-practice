package ARRAY;

import java.util.Arrays;

public class ProductOfArrayExceptSelf {

    /**
     * Computes product of all elements except nums[i] without using division.
     * Uses prefix products in the result array and a running suffix product.
     * Time Complexity: O(N)
     * Space Complexity: O(1) auxiliary space (excluding output array)
     */
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        // Step 1: Store prefix products in result[i]
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        // Step 2: Multiply by running suffix product from right to left
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4};
        System.out.println("Product Except Self (Test 1): " + Arrays.toString(productExceptSelf(nums1)));
        // Expected: [24, 12, 8, 6]

        int[] nums2 = {-1, 1, 0, -3, 3};
        System.out.println("Product Except Self (Test 2): " + Arrays.toString(productExceptSelf(nums2)));
        // Expected: [0, 0, 9, 0, 0]
    }
}
