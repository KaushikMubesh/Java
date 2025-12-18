// LeetCode 198

import java.util.*;
class Robber{
    public static void main(String [] args){
        List<Integer> m = Arrays.asList(6, 7, 1, 3, 8, 2, 4);
        int out = robber(m);
        System.out.println(out);
    }
    public static int robber(List<Integer> n){
        int [] ans = new int[n.size()];
        for (int i = 0 ; i < n.size();i++){
            if (i==0){
                ans[i] = n.get(i);
            }
            else if (i==1){
                ans[i] = Math.max(ans[0],n.get(1));
            }
            else{
                ans[i] = Math.max(ans[i-1],(n.get(i)+ans[i-2]));
            }
            System.out.println(Arrays.toString(ans));
        }
        return ans[n.size()-1];
    }
}
