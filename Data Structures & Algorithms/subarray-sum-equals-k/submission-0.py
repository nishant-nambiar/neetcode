class Solution:
    def subarraySum(self, nums: List[int], k: int) -> int:
        count = currSum = 0
        freq = {0:1}

        for num in nums:
            currSum += num
            diff = currSum - k

            count += freq.get(diff,0)
            
            freq[currSum] = freq.get(currSum, 0) + 1

        return count