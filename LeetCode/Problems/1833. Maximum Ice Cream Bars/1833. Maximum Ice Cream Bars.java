1// class Solution {
2//     public int maxIceCream(int[] costs, int coins) {
3//     Arrays.sort(costs);
4//     int ans = 0;
5//     for(int c : costs){
6//         if(c <= coins){
7//             coins -= c;
8//             ans++;
9//         }
10//         else{
11//             break;
12//         }
13//     }   
14//     return ans;
15//     }
16// }
17class Solution {
18    public int maxIceCream(int[] costs, int coins) {;
19    int ans = 0;
20    int max = costs[0];
21    for(int i = 0; i < costs.length; i++){
22        max = Math.max(max, costs[i]);
23    }
24    int freq[] = new int[max+1];
25    for(int i = 0; i < costs.length; i++){
26        freq[costs[i]]++;
27    }
28    for(int price = 1; price <= max; price++){
29        if(coins < price){
30            break;
31        }
32        int canBuy = Math.min(freq[price], coins/price);
33        ans += canBuy;
34        coins -= canBuy*price;
35    }
36    return ans;
37    }
38}