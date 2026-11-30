1// Better Approach :
2class Solution {
3    public int maximumWealth(int[][] accounts) {
4        int max = 0;
5        for (int[] customer : accounts) {
6            int sum = 0;
7            for (int bank : customer) {
8                sum += bank;
9            }
10            if (sum > max) {
11                max = sum;
12            }
13        }
14        return max;
15    }
16}
17
18// class Solution {
19//     public int maximumWealth(int[][] accounts) {
20//         int max = 0;
21//         for(int i = 0; i < accounts.length; i++){
22//             int sum = 0;
23//             for(int j = 0; j < accounts[i].length; j++){
24//                 sum += accounts[i][j];
25//             }
26//             max = Math.max(max, sum);
27//         }
28//         return max;
29//     }
30// }