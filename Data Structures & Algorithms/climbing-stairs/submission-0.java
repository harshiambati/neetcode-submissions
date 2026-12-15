class Solution {
    public int climbStairs(int n) {
        // fibonacci sequence
        double sqrt = Math.sqrt(5);
        double phi = (1 + sqrt) / 2;
        double psi = (1 - sqrt) / 2;

        n++;
        return (int)Math.round((Math.pow(phi, n) - Math.pow(psi, n)) / sqrt);
    }
}
