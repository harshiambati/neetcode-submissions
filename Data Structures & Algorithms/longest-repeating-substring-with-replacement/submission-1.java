class Solution {
    public int characterReplacement(String s, int k) {
        // brute force: consider all possibilities
        // hashmap frequency
        Map<Character, Integer> count = new HashMap<>();
        int replacements = 0;

        int left = 0, maxFreq = 0;
        for(int right = 0; right < s.length(); right++){
            // put the character at right at key and frequency associated with key
            //count.put(s.charAt(right), count.getOrDefault(s.charAt(right), 0) + 1);           
            char c = s.charAt(right);
            count.merge(c, 1, Integer::sum);

            // continuously compare maximum between new and old values
            maxFreq = Math.max(maxFreq, count.get(s.charAt(right)));

            // 
            while((right - left + 1) - maxFreq > k){
                char cL = s.charAt(left);
                count.merge(cL, -1, Integer::sum);
                left++;
            }
            replacements = Math.max(replacements, right - left + 1);
        }

        return replacements;
    }
}
