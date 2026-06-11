package number_programs;

public class IsPrime {
    //Question 1 —
    //Check if a number is Prime or Not
    //Example Input — n = 7
    //Example Output — Prime
    public static boolean isPrime(int number){
        int factorCount=0;
        for(int i=1;i<=number;i++){
            if(number%i==0){
                factorCount++;
            }
        }
        if(factorCount==2){
            return true;
        }
        else {
            return false;
        }
    }
    static void main(String[] args) {
        System.out.println(IsPrime.isPrime(7));
    }
}
