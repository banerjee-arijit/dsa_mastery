package number_programs;

public class ReverseANumber {
    public static int reverseNumber(int number){
        int reverse=0;
        while (number>0){
            int digit=number%10;
            reverse=reverse*10+digit;
            number/=10;
        }
        return reverse;
    }
    static void main(String[] args) {
        System.out.println(ReverseANumber.reverseNumber(121));
    }
}
