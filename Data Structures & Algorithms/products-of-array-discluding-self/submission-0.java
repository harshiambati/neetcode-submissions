class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n = nums.length; // length of existing array

        int[] output = new int[n]; // need to create a new output array that is n length

        // first pass of multiplication of everything to left of i
        output[0] = 1; // set first value to 1
        for(int i = 1; i < n; i++){
            output[i] = output[i - 1] * nums[ i - 1];
        }

        // goes back through array to multiply of everything to right
        int rightMult = 1;
        for(int i = n - 1; i >= 0; i--){
            output[i] *= rightMult;
            rightMult *= nums[i];
        }

        return output;   
    }
}  
