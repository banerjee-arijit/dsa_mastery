package number_programs;

public class GCD {
    public  static int findGCD(int a,int b) {
    while (b!=0){
        int temp=b;
        b=a%b;
        a=temp;
    }
    return a;
    }
    static void main(String[] args) {
        System.out.println(GCD.findGCD(12,18));
    }
}
