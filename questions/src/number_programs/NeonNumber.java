package number_programs;

public class NeonNumber {
    public static String isNeonNumber(int n){
        int square=n*n;
        int temp=n;
        int sum=0;
        while (square>0){
            int digit=square%10;
            sum+=digit;
            square/=10;
        }
        return sum==n?"Neon Number":"Not Neon Number";
    }
    static void main(String[] args) {
        System.out.println(NeonNumber.isNeonNumber(9));
    }
}
