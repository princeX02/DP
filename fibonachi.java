import java.util.Arrays;
public class fibonachi{
    static int memo[];
    public static int fib_memoization(int n){
        if(n<=1)
            return n;
        
        if(memo[n]!=-1)
            return memo[n];
        return memo[n]=fib_memoization(n-1)+fib_memoization(n-2);
    }

    static int table[];
    public static int fib_tabulization(int n){
        
        if(n>=0) table[0]=0;
        if(n>=1) table[1]=1;

        for(int i=2;i<=n;i++){
            table[i]=table[i-1]+table[i-2];
        }

        return table[n];
    }

    static int dp[];
    public static int moreOptimal(int n){
        int pre2=0;
        int pre=1;

        for(int i=2;i<=n;i++){
            int curri=pre2+pre;
            pre2=pre;
            pre=curri;
        }
        return pre;
    }
    public static void main(String args[]){
        int n=6;
        memo=new int[n+1];
         Arrays.fill(memo,-1);
        System.out.println(fib_memoization(n));
       
        table=new int[n+1];
        System.out.println(fib_tabulization(n));
       

        dp=new int[n+1];
        System.out.println(moreOptimal(n));
    }
}