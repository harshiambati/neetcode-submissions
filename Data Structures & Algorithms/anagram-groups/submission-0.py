class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        groupA = defaultdict(list)

        for s in strs:
            key = tuple(sorted(s))
            groupA[key].append(s)

        return list(groupA.values())