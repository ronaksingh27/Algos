class BITwithCC{
    int n;
    int[] t;

    BIT(int n){
        this.n = n;
        t = new int[n+1];//1 indexed
    }

    public void add(int i, int v)
    {
        for(i++; i <= n; i += i&(-i) ) {
            t[i] += v;
        }
    }

    public long sum(int i){
        long sum = 0;
        for(i++; i > 0; i -= i&(-i) ) {
            sum += t[i];
        }
        return sum;
    }
}

class Main{
    public static void main(int[] nums){

        int n = nums.length;
        int[] sorted = Arrays.stream(nums).distinct().sorted().toArray();

        BIT bit = new BIT(n);

        for(int i = 0; i < n; i++){
            int r = Arrays.binarySearch(sorted,nums[i]);

            bit.add(r,1);
            int s = bit.sum(r-1);
        }
    }
}
