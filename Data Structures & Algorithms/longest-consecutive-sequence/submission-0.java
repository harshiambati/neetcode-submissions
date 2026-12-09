class Solution {
    public int longestConsecutive(int[] nums) {
        // hashset bc it would eliminate duplicates
        // can't use sort bc more than O(n)
        // if statement

        // create a new hashset structure
        Set<Integer> seen = new HashSet<>();

        // iterate through the given array and add into hashset
        // eliminating duplicates
        for(int num : nums){
            seen.add(num);
        }

        // variable to store the counter for the sequence
        int sequence = 0;

        // iterate through hashset
        for(int num : seen){
            // make sure the number you are starting at is the start
            if(!seen.contains(num - 1)){
                int length = 1;
                while(seen.contains(num + length)){
                    length++;
                }
                sequence = Math.max(sequence, length);
            }
        }
        return sequence;
    }
}
