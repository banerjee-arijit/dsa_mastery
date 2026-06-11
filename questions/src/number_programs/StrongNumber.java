package number_programs;

public class StrongNumber {
    public  static String isStrongNumber(int number){
        int sum=0;
        int temp=number;
        while (number>0){
            int digit=number%10;
            int fact=Factorial.findFactorial(digit);
            sum+=fact;
            number/=10;
        }
        return sum==temp?"Strong Number":"Not Strong Number";
    }
    static void main(String[] args) {
        System.out.println(StrongNumber.isStrongNumber(145));
    }
}
