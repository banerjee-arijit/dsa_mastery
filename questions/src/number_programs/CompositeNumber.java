package number_programs;

public class CompositeNumber {
    public static boolean isCompositeNumber(int number){
        boolean isPrime=IsPrime.isPrime(number);
        return !isPrime;
    }
    static void main(String[] args) {
        System.out.println(CompositeNumber.isCompositeNumber(2));
    }
}
