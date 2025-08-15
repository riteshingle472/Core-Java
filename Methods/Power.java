package Methods;

import java.util.*;

public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int power = 1;
        int d = 5;
        for(int i=1;i<=b;i++){
            power*=a;
        }
        System.out.println(power);

        System.out.println(Math.pow(a,b));
        System.out.println(Math.cbrt(a));
        System.out.println(Math.sqrt(a));
        System.out.println(Math.min(a, b));
        System.out.println(Math.max(a, b));
        System.out.println(Math.abs(a));
        System.out.println(Math.max(a,Math.max(c, d)));
        
        sc.close();
    }
    
}

