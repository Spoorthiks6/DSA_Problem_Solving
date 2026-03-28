public class countingBits {
    public int[] countBits(int n) {
        int[] ans=new int[n+1];

        for(int i=0;i<=n;i++){
            ans[i]=Integer.bitCount(i);
        }
        return ans;
    }
    public int countOnes(int n){
        int count=0;
        while(n>0){
            count+=n&1;
            n>>=1;
        }
        return count;
    }
    

    public static void main(String[] args) {
        int n=5;
        int[] result=new int[n+1];
        for(int i=0;i<=n;i++){
            result[i]=Integer.bitCount(i);
        }
    }
}
