1class Solution {
2    public int jump(int[] nums) {
3    int n = nums.length;
4    int jumps = 0;
5    int currEnd = 0;
6    int farthest = 0;
7    for(int i = 0; i < n-1; i++){
8        farthest = Math.max(farthest, i+nums[i]);
9        if(i == currEnd){
10            jumps++;
11            currEnd = farthest;
12        }
13    }    
14    return jumps;
15    }
16}