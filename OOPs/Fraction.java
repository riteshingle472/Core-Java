package OOPs;

public class Fraction {
    public static void main(String[] args) {

        fraction f = new fraction(5 , 7);

        System.out.println(f.num+" / "+f.den);

        
    }

    public static int gcd(int den,int num){
        int min = Math.min(den, num);

        for(int i=min;i>=1;i++){
            if(num%i==0 && den%i==0){
                return i;
            }
        }


        return min;
    }

    public static class fraction{
        int num;
        int den;

        public fraction (int num ,int den){
            this.num = num;
            this.den = den;
             simplify();
        }
        public void simplify(){
                int hcf = gcd(num,den);

                num /= hcf;
                den /= hcf;
            }
    }
}
