class Solution {
    public int lengthOfLongestSubstring(String s) {
        // sliding window, 
        // if duplicate found, move left until no duplicate
        // store in hashset
        Set<Character> seen = new HashSet<>();

        int left = 0;
        int longestSubCount = 0;

        for(int right = 0; right < s.length(); right++){
            while(seen.contains(s.charAt(right))){
                seen.remove(s.charAt(left)); // have to remove or else will go forever
                left++;
            }
            seen.add(s.charAt(right));
            longestSubCount = Math.max(longestSubCount, right - left + 1);
        }

        return longestSubCount;
    }
}
