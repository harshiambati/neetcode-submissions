class Solution {
    public int findMin(int[] nums) {
        // assume all elements are unique (no need for sets)
        // brute force is remove add
        // binary search algo

        int left = 0;
        int right = nums.length - 1;

        while (left < right){
            int mid = left + (right - left) / 2;
            if(nums[mid] < nums[right]){
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return nums[left];
    }
}
