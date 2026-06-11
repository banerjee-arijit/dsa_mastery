package number_programs;

public class LCM {
    public static int findLcm(int a,int b){
        int gcd=GCD.findGCD(a,b);
        return (a*b)/gcd;
    }
    static void main(String[] args) {
        System.out.println(LCM.findLcm(12,18));
    }
}
