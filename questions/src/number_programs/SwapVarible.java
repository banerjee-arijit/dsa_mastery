package number_programs;

public class SwapVarible {
    public void swapValue(int a,int b){
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println(a);
        System.out.println(b);
    }

    static void main(String[] args) {
        SwapVarible sp=new SwapVarible();
        sp.swapValue(2,3);
    }
}
