package number_programs;

public class NthPrime {
    public static int findNthPrime(int number){
        int count=0;
        int i=2;
        while(true){
        boolean isPrime=IsPrime.isPrime(i);
        if(isPrime){
            count++;
        }
        if(count==number){
            return i;
        }
        i++;
        }
    }
    static void main(String[] args) {
        System.out.println(NthPrime.findNthPrime(5));
    }
}
