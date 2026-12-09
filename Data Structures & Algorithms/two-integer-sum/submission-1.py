class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        seen = dict()

        for i, val in enumerate(nums):
            difference = target - val
            if difference in seen:
                return [seen[difference], i]
            seen[val] = i