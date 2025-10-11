package Hamburguesas;

import static java.lang.Math.*;

/**
 *
 * @author ICA
 */
public class HamburRecursivoSinM {
    
    public static void recursivoSin(int m, int n, int t) {
        int result, i;
        result=recursivoSin_T(m, n, t);
        if(result>=0)
            System.out.printf("%d\n", result);
        else{
            i=t-1;
            result=recursivoSin_T(m, n, i);
            while(result==-1){
                i--;
                result=recursivoSin_T(m, n, i);
            }
            System.out.printf("%d  %d\n", result, t-i);
        }
    }
    
    public static int recursivoSin_T(int m, int n, int t) {
        int first, second;
        if(t==0)
            return 0;
        if(t>=m)
            first=recursivoSin_T(m, n, t-m);
        else
            first=-1;
        if(t>=n)
            second=recursivoSin_T(m, n, t-n);
        else
            second=-1;
        if(first==-1 && second==-1)
            return -1;
        else
            return(max(first, second)+1);
    }
    
    public static void iterativo(int m, int n, int t) {
        int resultado, i, first, second;
        final int MAX=10*t;
        int dp[]=new int[MAX];       
        dp[0]=0;
        for(i=1; i<=t; i++) {
            if(i>=m)
                first=dp[i-m];
            else
                first=-1;
            if(i>=n)
                second=dp[i-n];
            else
                second=-1;
            if(first==-1 && second==-1)
                dp[i]=-1;
            else
                dp[i]=Math.max(first, second);
        }
        resultado=dp[t];
        if(resultado>=0)
            System.out.printf("%d\n", resultado);
        else{
            i=t-1;
            resultado=dp[i];
            while(resultado==-1){
                i--;
                resultado=dp[i];
            }
            System.out.printf("%d  %d\n", resultado, t-i);
        }
        
        
    }
    
    public static void main(String[] args) {
        recursivoSin(4, 9, 100);
        iterativo(4, 9, 100);
    }
    
}
