class Solution {
    public int[] twoSum(int[] nums, int target) {
        // only one valid answer
        // hashmap, with stored index as value
        HashMap<Integer, Integer> seen = new HashMap<>();
        // return indices of numbers
        // find target - value in nums to num stored in map

        for(int i = 0; i < nums.length; i++){
            int complement = target - nums[i];

            if(seen.containsKey(complement)){ // is complement in hashmap
                return new int[] {seen.get(complement), i}; // return index of complement and current i
            }
            seen.put(nums[i], i); // put current number into hashmap
        }

        return new int[]{}; // if no solution

    }
}
