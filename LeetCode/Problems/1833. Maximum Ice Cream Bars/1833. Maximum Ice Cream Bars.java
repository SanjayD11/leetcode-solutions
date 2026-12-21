1class Solution {
2    public int maxIceCream(int[] costs, int coins) {
3    Arrays.sort(costs);
4    int ans = 0;
5    for(int c : costs){
6        if(c <= coins){
7            coins -= c;
8            ans++;
9        }
10        else{
11            break;
12        }
13    }   
14    return ans;
15    }
16}