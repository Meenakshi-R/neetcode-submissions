class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int low = 0, high = n-1;

        while (low <= high) {
            int mid = low + (high-low)/2;
            
            if (nums[low] <= nums[high]) {
                return nums[low];
            }
            else if (nums[mid] <= nums[high]) {
                high = mid;
            }
            else {
                low = mid+1;
            }
        }
        return nums[low];
    }
}
