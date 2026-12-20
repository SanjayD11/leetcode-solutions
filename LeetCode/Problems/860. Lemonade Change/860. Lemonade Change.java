1class Solution {
2    public boolean lemonadeChange(int[] bills) {
3    int fives = 0;
4    int tens = 0;
5    for(int bill : bills){
6        if(bill == 5){
7            fives++;
8        }
9        else if(bill == 10){
10            if(fives <= 0){
11                return false;
12            }
13            fives--;
14            tens++;
15        }
16        else{
17            if(tens > 0 && fives > 0){
18                tens--;
19                fives--;
20            }
21            else if(fives >= 3){
22                fives -= 3;
23            }
24            else{
25                return false;
26            }
27        }       
28    }
29    return true; 
30}
31}