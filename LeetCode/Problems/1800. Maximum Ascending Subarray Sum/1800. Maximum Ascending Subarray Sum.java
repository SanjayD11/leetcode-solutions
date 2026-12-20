1class Solution {
2    public int maxAscendingSum(int[] nums) {
3    int sum = nums[0];
4    int max = nums[0];
5    int n = nums.length;
6    for(int i = 1; i < n; i++){
7     if(nums[i] > nums[i-1]){
8        sum += nums[i];
9        max = Math.max(max, sum);
10     }   
11     else{
12        sum = nums[i];
13     }
14    }
15    return max;
16    }
17}