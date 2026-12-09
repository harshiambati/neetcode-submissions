class Solution {
    public boolean isAnagram(String s, String t) {
        //Map<Character, Integer> = new Map<>(); // more memory

        // edge case, must be the same length, will cover empty strings
        if(s.length() != t.length()){
            return false;
        }

        // since all lowercase english letters, this approach is more cost-efficient
        int[] count = new int[26];

        for(int i = 0; i < s.length(); i++){
            count[s.charAt(i) - 'a']++; // maps a-z to 0-25
            count[t.charAt(i) - 'a']--; // maps a-z to 0-25
        }

        // make sure all counts are 0
        for(int c : count){
            if(c != 0){
                return false;
            }
        }
        return true;
    }
}
