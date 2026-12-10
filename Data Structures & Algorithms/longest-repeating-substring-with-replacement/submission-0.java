class Solution {
    public int characterReplacement(String s, int k) {
        // brute force: consider all possibilities
        // hashmap frequency
        Map<Character, Integer> count = new HashMap<>();
        int replacements = 0;

        int left = 0, maxFreq = 0;
        for(int right = 0; right < s.length(); right++){
            count.put(s.charAt(right), count.getOrDefault(s.charAt(right), 0) + 1);
            maxFreq = Math.max(maxFreq, count.get(s.charAt(right)));

            while((right - left + 1) - maxFreq > k){
                count.put(s.charAt(left), count.get(s.charAt(left)) - 1);
                left++;
            }
            replacements = Math.max(replacements, right - left + 1);
        }

        return replacements;
    }
}
