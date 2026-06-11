package number_programs;

public class PowerOf2 {
    public boolean isPowerOfTwo(int number){
        while (number>2){
            int rem=number/2;
            if(number%2==0){
                number=rem;
            }
            else {
                return false;
            }
        }
        return true;

    }
    static void main(String[] args) {
        System.out.println(new PowerOf2().isPowerOfTwo(13));
    }
}

