package number_programs;

public class SumOfDigit {
    public static  int sumOfDigits(int number){
        int sum=0;
        while (number>0){
            int digit=number%10;
            sum+=digit;
            number/=10;
        }
        return sum;
    }
    static void main(String[] args) {
        System.out.println(SumOfDigit.sumOfDigits(121));
    }
}
