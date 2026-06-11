package number_programs;

public class PrimeNumberUptoN {
    public static void printPrimeNumberUptoN(int n){
        for (int i=2;i<=n;i++){
            boolean isPrime=IsPrime.isPrime(i);
            if(isPrime){
                System.out.println(i);
            }
        }
    }
    static void main(String[] args) {
        PrimeNumberUptoN.printPrimeNumberUptoN(20);
    }
}
