class Solution {
    public int maxArea(int[] heights) {
        // have to find max height and max distance
        // brute force: go through each combo
        // use 2 pointers and store and compare max each time
            // if new value is less than the stored value, move shorter wall
            // if new value is greater than stored value, new value is new max
                // still move shorter wall
        int left = 0;
        int right = heights.length - 1;
        int maxArea = 0;

        while(left < right){
            int width = right - left;
            int height = Math.min(heights[left], heights[right]);
            maxArea = Math.max(width * height, maxArea);

            if(heights[left] < heights[right]){
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}
