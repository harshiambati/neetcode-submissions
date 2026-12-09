class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        # make a dict with key being letter and count being value
        anagramDict = dict()
        count = 0

        if len(s) != len(t):
            return False
        
        for char in s:
            anagramDict[char] = anagramDict.get(char, 0) + 1

        for char in t:
            if anagramDict.get(char, 0) == 0:
                return False
            anagramDict[char] -= 1
        return True


            