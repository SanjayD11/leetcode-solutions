1class Solution {
2    public boolean canPartition(int[] nums) {
3        int n = nums.length;
4        int total = 0;
5        for(int num : nums){
6            total += num;
7        }
8        int target = total/2;
9        boolean dp[] = new boolean[target+1];
10        dp[0] = true;
11        if(total%2 != 0){
12            return false;
13        }
14        for(int num : nums){
15            for(int s = target; s >= num; s--){
16                dp[s] = dp[s] || dp[s-num];
17            }
18        }
19        return dp[target];
20    }
21}