1class Solution {
2    public int leastInterval(char[] tasks, int n) {
3    int freq[] = new int[26];
4    int nextAvailable[] = new int[26];
5    for(int i = 0; i < tasks.length; i++){
6        freq[tasks[i]-'A']++;
7    }
8    int intervals = 0;
9    int completed = 0;
10    while(completed < tasks.length){
11        int index = -1;
12        for(int i = 0; i < 26; i++){
13            if(freq[i] > 0 && intervals >= nextAvailable[i]){
14            if(index == -1 || freq[i] > freq[index]){
15                index = i;
16            }
17            }
18        }
19        if(index != -1){
20            freq[index]--;
21            completed++;
22            nextAvailable[index] = intervals+n+1;
23        }
24    intervals++;
25    }
26    return intervals;
27    }
28}