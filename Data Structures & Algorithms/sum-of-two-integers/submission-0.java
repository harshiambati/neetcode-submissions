class Solution {
    public int getSum(int a, int b) {
        // no arithmetic ops means bit manipulation

        while(b != 0){
            int carry = (a & b) << 1;
            a ^= b;
            b = carry;
        }

        return a;
    }
}
