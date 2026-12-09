class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // hashmap, create a alphabetical key and place each word into the bucket
        Map<String, List<String>> bucketSort = new HashMap<>();
        
        // loop through strs
        for(String word : strs){

            // need to convert to chararray to sort then back to string to store as a key
            char[] chars = word.toCharArray();
            Arrays.sort(chars);

            String key = new String(chars); // convert the chararray back to string

            bucketSort.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        
        // return groups per key at the end
        return new ArrayList<>(bucketSort.values());
    }
}
