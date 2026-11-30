1class Solution {
2    public int finalValueAfterOperations(String[] operations) {
3    int X = 0;
4    for(String op : operations){
5        if(op.equals(++X)){
6            ++X;
7        }
8        else if(op.equals(X++)){
9            X++;
10        }
11        else if(op.equals(--X)){
12            --X;
13        }
14        else if(op.equals(X--)){
15            X--;
16        }
17    }   
18        return X;
19    }
20}
21
22// Using Switch Case :
23// class Solution {
24//     public int finalValueAfterOperations(String[] operations) {
25//         int X = 0;
26//         for (String op : operations) {
27//             switch (op) {
28//                 case ++X:
29//                 case X++:
30//                     X++;
31//                     break;
32//                 case --X:
33//                 case X--:
34//                     X--;
35//                     break;
36//             }
37//         }
38//         return X;
39//     }
40// }