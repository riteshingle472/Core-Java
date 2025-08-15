package PatternPrinting;

import java.util.Scanner;

public class ZeroAndOneTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number : ");
        int n  = sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if(i%2!=0){
                    if(j%2!=0){
                        System.out.print("1"+" ");
                    }
                    else{
                        System.out.print("0"+" ");
                    }
                }else{
                    if(i%2==0){
                        if(j%2==0){
                            System.out.print("1"+" ");
                        }
                        else{
                            System.out.print("0"+" ");
                        }
                    }
                }
            }
            System.out.println();
        }

        //Methord 2

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print(1+" ");
                }else{
                    System.out.print(0+" ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
