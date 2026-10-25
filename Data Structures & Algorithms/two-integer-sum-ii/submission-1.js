class Solution {
    /**
     * @param {number[]} numbers
     * @param {number} target
     * @return {number[]}
     */
    twoSum(numbers, target) {let start = 0;
    let end = numbers.length - 1;
    let ans = [-1, -1];

    while (start < end) {
        let sum = numbers[start] + numbers[end];
        if (sum === target) {
            ans[0] = start + 1; // 1-based index
            ans[1] = end + 1;
            break;
        } else if (sum > target) {
            end--;
        } else {
            start++;
        }
    }

    return ans;}
}
