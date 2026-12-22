1class Solution {
2    public List<Integer> findPeaks(int[] mountain) {
3    List<Integer> ans = new ArrayList<>();
4    for(int i = 0; i < mountain.length-1; i++){
5        if(i > 0 && mountain[i-1] < mountain[i] && mountain[i] > mountain[i+1]){
6            ans.add(i);
7        }
8    }   
9    return ans;
10    }
11}