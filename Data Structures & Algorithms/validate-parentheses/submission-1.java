class Solution {
    public boolean isValid(String s) {
        // stack: LIFO, so the end should be on top
        // add all closing brackets to stack and compare with opening bracket

        Deque<Character> bracketStack = new ArrayDeque<>(); // stack is outdated
        Map<Character, Character> match = Map.of(')', '(', ']', '[', '}', '{');
        
        for(char c : s.toCharArray()){
            if(match.containsKey(c)){
                if(bracketStack.isEmpty() || bracketStack.pop() != match.get(c)){
                    return false;
                } 
            } else {
                bracketStack.push(c);
            }
        }
        return bracketStack.isEmpty();
    }
}