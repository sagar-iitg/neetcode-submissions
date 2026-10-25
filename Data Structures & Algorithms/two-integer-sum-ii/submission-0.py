class Solution:
    def twoSum(self, numbers: List[int], target: int) -> List[int]:
        start, end = 0, len(numbers) - 1
        ans = [-1, -1]

        while start < end:
            total = numbers[start] + numbers[end]
            if total == target:
                ans[0] = start + 1   
                ans[1] = end + 1
                break
            elif total > target:
                end -= 1
            else:
                start += 1

        return ans