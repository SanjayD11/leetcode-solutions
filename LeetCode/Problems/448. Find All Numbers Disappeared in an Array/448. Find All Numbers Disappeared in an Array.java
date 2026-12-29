1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3    List<Integer> res = new ArrayList<>();
4    for(int i = 0; i < nums.length; i++){
5        int num = Math.abs(nums[i]);
6        if(nums[num-1] > 0){
7        nums[num-1] = -nums[num-1]; 
8        }     
9    }    
10    for(int i = 0; i < nums.length; i++){
11        
12        if(nums[i] > 0){
13            res.add(i+1);
14        }
15    }
16    return res;
17    }
18}