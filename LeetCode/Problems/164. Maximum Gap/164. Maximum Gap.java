1class Solution {
2    public int maximumGap(int[] nums) {
3    int maxDiff = 0;
4    Arrays.sort(nums);
5    int prev = nums[0];
6    int diff = 0;
7    for(int i = 1; i < nums.length; i++){
8        diff = nums[i] - prev;
9        maxDiff = Math.max(maxDiff, diff);
10        prev = nums[i];
11    }   
12    return maxDiff; 
13    }
14}