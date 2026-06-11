package number_programs;

public class NthFibonacci {
    public  static  int findNthFibonacci(int n){
        int count=1;
        int a=0;
        int b=1;
        int num=0;
        if(n==0)return 0;
        if(n==1)return 1;
        for(int i=2;i<=n;i++){
            num=a+b;
            a=b;
            b=num;
        }
        return num;
    }
    static void main(String[] args) {
        System.out.println(NthFibonacci.findNthFibonacci(7));
    }
}
