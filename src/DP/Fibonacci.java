package DP;

import java.util.Arrays;

public class Fibonacci {
    public Fibonacci() {
    }

    public int fiboMemo(int n, int []dp){
        if(n<0) return 0;
        if(n<=1) return n;
        if(dp[n]!=-1){
            return dp[n];
        }
        return dp[n]=fiboMemo(n-1,dp)+fiboMemo(n-2,dp);
    }
    public int fiboTab(int n){
        if(n<=1) return n;
        int [] dp = new int [n+1];
        dp[0]=0;
        dp[1]=1;
        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
    public int fiboSO(int n){
        if(n<=1) return n;
        int val1=0;
        int val2=1;
        for(int i=2;i<n;i++){
            int val3 = val1+val2;
            val1=val2;
            val2=val3;
        }
        return val2;
    }
}
