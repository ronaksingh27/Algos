public class BIT{
    int n;
    long[] t;

    BIT(int n){
        this.n = n;
        t = new long[n+1];
    }

    public void add(int i, long v){
        for(i++; i <= n; i += i&(-i) ) t[i] += v;
    }

    public long sum(int i){
        long s = 0;
        for(i++; i > 0; i -= i & (-i) ) s += t[i];
        return s;
    }

    public long query(int l, int r){
        return r > l ? sum(r) - sum(l-1) : 0;
    }
}