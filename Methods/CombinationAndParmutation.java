package Methods;

import java.util.Scanner;

public class CombinationAndParmutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int r = sc.nextInt();

// combination        
        System.out.println("The NCR is "+combination(n,r));

// parmutation
        System.out.println("The NPR is "+parmutation(n,r));

// Method 2
        int nXFact = fact(n);
        int rXFact = fact(r);
        int n_rXFact = fact(n-r);

// combination        
        System.out.println("The NCR is "+nXFact/(rXFact*n_rXFact));

// parmutation
        System.out.println("The NPR is "+nXFact/n_rXFact);

        sc.close();
    }
    public static int combination(int n,int r){
      
        int nfact = 1;
        for(int i=1;i<=n;i++){
            nfact = nfact*i;
        }

        int rfact = 1;
        for(int i=1;i<=r;i++){
            rfact = rfact*i;
        }

        int n_rfact = 1;
        for(int i=1;i<=n-r;i++){
            n_rfact = n_rfact*i;
        }

       return nfact/(rfact*n_rfact);

    }
    public static int parmutation(int n , int r){

        int nfact = 1;
        for(int i=1;i<=n;i++){
            nfact = nfact * i;
        }

        int n_rfact = 1;
        for(int i=1;i<=n-r;i++){
            n_rfact = n_rfact * i;
        }

        return nfact/n_rfact;
    }
    // Function 2 for methord 2 
    public static int fact (int x){
        int xFact = 1;
        for(int i=1;i<=x;i++){
            xFact = xFact*i;
        }
        return xFact;
    }
}
