1class Solution {
2    public int subtractProductAndSum(int n) {
3    int prod = 1;
4    int sum = 0;
5    while(n > 0){
6        int dig = n%10;
7        prod *= dig;
8        sum += dig;
9        n/=10;
10    }    
11    return prod - sum;
12    }
13}