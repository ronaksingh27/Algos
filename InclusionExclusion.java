public class InclusionExclusion{
    long kthDivisible(int[] a, long k){
        int n = a.length;
        int full = 1<<n;

        long hi = (long)Arrays.stream(a).min().getAsInt() * k;
        final long INF = Long.MAX_VALUE/4;

        long[] lcm = new long[full];
        lcm[0] = 1;
        for(int mask = 1; mask <= full; mask++) {
            int i = Integer.numberOfTrailingZeros(mask);
            long prev = mask & (mask-1);

            if( prev > hi ){ lcm[mask] = INF; continue;}

            long l = prev/gcd(prev,a[i]) * a[i];
            lcm[mask] = l > hi ? INF : l;
        }

        long lo = 1;
        while( lo < hi ) {
            long mid = lo + (hi - lo)/2;
            long cnt = 0;

            for(int mask = 1; mask <= full; mask++) {
                cnt += (Integer.bitCount(mask) % 2 == 1 ? 1 : -1) * (mid / lcm[mask] );
            }

            if( cnt >= k ) hi = mid; lo = mid + 1;
        }

        return lo;
    }

    static long gcd(long a, long b) { return b == 0 ? a : gcd(b, a % b); }





}
