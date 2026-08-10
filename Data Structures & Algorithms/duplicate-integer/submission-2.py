class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        already_seen = {}

        for num in nums:
            if already_seen.get(num) != None:
                return True
            else:
                already_seen.update({num: 1})
        
        return False