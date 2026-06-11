package number_programs;

public class CountSet {
    public int hammingWeight(int n) {
        String bit=Integer.toBinaryString(n);
        int count=0;
        for(int i=0;i<bit.length();i++){
            if(bit.charAt(i)=='1'){
                count++;
            }
        }
        return count;
    }

    static void main(String[] args) {
        System.out.println(new CountSet().hammingWeight(11));
    }
}
