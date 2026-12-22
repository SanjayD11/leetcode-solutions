1class Solution {
2    public int[] searchRange(int[] nums, int target) {
3    int first = findBound(nums, target, true);
4    int last = findBound(nums, target, false);
5    return new int[]{first, last};
6    }
7    private int findBound(int nums[], int target, boolean findFirst){
8    int low = 0;
9    int high = nums.length-1;
10    int result = -1;
11    while(low <= high){
12        int mid = low + (high-low)/2;
13        if(nums[mid] == target){
14            result = mid;
15            if(findFirst){
16                high = mid-1;
17            }
18            else{
19                low = mid+1;
20            }
21        }
22        else if(nums[mid] < target){
23            low = mid+1;
24        }
25        else{
26            high = mid-1;
27        }
28    }
29    return result;
30    }
31}
32
33
34// Alternate Binary Search Approach :
35// class Solution {
36//     public int[] searchRange(int[] nums, int target) {
37//         int first = -1;
38//         int last = -1;
39//         int low = 0;
40//         int high = nums.length - 1;
41//         while (low <= high) {
42//             int mid = low + (high - low) / 2;
43//             if (nums[mid] == target) {
44//                 first = mid;
45//                 high = mid - 1;
46//             }
47//             else if (nums[mid] < target) {
48//                 low = mid + 1;
49//             }
50//             else {
51//                 high = mid - 1;
52//             }
53//         }
54//         low = 0;
55//         high = nums.length - 1;
56//         while (low <= high) {
57//             int mid = low + (high - low) / 2;
58//             if (nums[mid] == target) {
59//                 last = mid;
60//                 low = mid + 1;
61//             }
62//             else if (nums[mid] < target) {
63//                 low = mid + 1;
64//             }
65//             else {
66//                 high = mid - 1;
67//             }
68//         }
69//         return new int[]{first, last};
70//     }
71// }