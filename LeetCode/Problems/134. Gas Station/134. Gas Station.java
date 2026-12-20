1class Solution {
2    public int canCompleteCircuit(int[] gas, int[] cost) {
3    int totalTank = 0;
4    int currTank = 0;
5    int startIndex = 0;
6    for(int i = 0; i < gas.length; i++){
7        int diff = gas[i] - cost[i];
8        totalTank += diff;
9        currTank += diff;
10        if(currTank < 0){
11            startIndex = i+1;
12            currTank = 0;
13        }
14    }
15    return totalTank >= 0 ? startIndex : -1;
16    }
17}