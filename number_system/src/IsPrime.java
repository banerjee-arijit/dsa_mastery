public class IsPrime {
    //Question 1 —
    //Check if a number is Prime or Not
    //Example Input — n = 7
    //Example Output — Prime
    public boolean isPrime(int number){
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
        IsPrime isPrime=new IsPrime();
        System.out.println(isPrime.isPrime(7));
    }
}
