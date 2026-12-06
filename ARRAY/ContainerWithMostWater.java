package ARRAY;

public class ContainerWithMostWater {

    /**
     * Finds the maximum water a container can store using the Two Pointers approach.
     * Time Complexity: O(N)
     * Space Complexity: O(1)
     */
    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int currentWater = width * minHeight;

            maxWater = Math.max(maxWater, currentWater);

            // Move the pointer pointing to the shorter line inward
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {
        int[] height1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Max Water (Test 1): " + maxArea(height1)); // Expected: 49

        int[] height2 = {1, 1};
        System.out.println("Max Water (Test 2): " + maxArea(height2)); // Expected: 1
    }
}
