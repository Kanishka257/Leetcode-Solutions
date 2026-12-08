class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Ensure nums1 is the smaller array to optimize binary search
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        
        int m = nums1.length;
        int n = nums2.length;
        int low = 0;
        int high = m;
        int total_half_length = (m + n + 1) / 2;
        
        while (low <= high) {
            int i = low + (high - low) / 2; // Partition for nums1
            int j = total_half_length - i;  // Partition for nums2

            // Handle edge cases for i and j to prevent index out of bounds
            int nums1_left = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int nums1_right = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int nums2_left = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int nums2_right = (j == n) ? Integer.MAX_VALUE : nums2[j];

            if (nums1_left <= nums2_right && nums2_left <= nums1_right) {
                // Partition is correct, calculate median
                if ((m + n) % 2 == 1) {
                    return Math.max(nums1_left, nums2_left);
                } else {
                    return (double) (Math.max(nums1_left, nums2_left) + Math.min(nums1_right, nums2_right)) / 2.0;
                }
            } else if (nums1_left > nums2_right) {
                // nums1's partition is too far to the right, need to move left
                high = i - 1;
            } else { // nums2_left > nums1_right
                // nums1's partition is too far to the left, need to move right
                low = i + 1;
            }
        }
        // This line should not be reached given the problem constraints
        return 0.0;
    }
}