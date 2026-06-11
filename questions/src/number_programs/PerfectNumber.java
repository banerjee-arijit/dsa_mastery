package number_programs;

public class PerfectNumber {
    public static String perfectNumber(int number){
        int num=0;
        for(int i=1;i<number;i++){
            if(number%i==0){
                num+=i;
            }
        }
        return num==number?"Perfect Number":"Not Perfect Number";
    }
    static void main(String[] args) {
        System.out.println(PerfectNumber.perfectNumber(6));
    }
}
