package number_programs;

public class SpyNumber {
    public static  String isSpyNumber(int number){
        int sum=0;
        int product=1;
        while (number>0){
            int digit=number%10;
            sum+=digit;
            product*=digit;
            number/=10;
        }
        return sum==product?"Spy Number":"Not Spy Number";
    }
    static void main(String[] args) {
        System.out.println(SpyNumber.isSpyNumber(1124));
    }
}
