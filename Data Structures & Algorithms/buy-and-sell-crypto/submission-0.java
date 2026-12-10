class Solution {
    public int maxProfit(int[] prices) {
        
        // for there to be a profit, there must be an increase
            // if there is no increase further along, then output 0
            // store max profit, and compare to new value each time

        int minPrice = Integer.MAX_VALUE;
        int best = 0;

        for(int price : prices){
            if(price < minPrice){
                minPrice = price;
            } else {
                best = Math.max(best, price - minPrice);
            }
        }
        return best;
    }
}
