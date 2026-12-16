public class MaxSegTree{
    int n;
    long[] tree;

    MaxSegTree(int n){
        this.n = n;
        this.tree = new long[4*n];// 1 indexed node
    }

    //VARIABLE ITEMS PER PROBLEM
    static final long IDENTITY = 0;
    public long merge(long a, long b){
        return Math.max(a,b);
    }

    public void update(int i, int v){
        update(1,0,n-1,i,v);
    }
    private void update(int node, int start, int end, int i, int v){
        if( start == end ){
            tree[node] = v;
            return;
        }
        int m = start + (end - start)/2;

        if( i <= m )update(2*node,start,m,i,v);
        else update(2*node+1,m+1,end,i,v);

        tree[node] = merge(tree[2*node],tree[2*node+1]);
    }

    public long query(int l, int r){
        return query(1,0,n-1,l,r);
    }
    private long query(int node, int start, int end, int l, int r){
        if( r < start ||  end < l ) return IDENTITY;
        if( l <= start && r >= end ) return tree[node];

        int m = start + (end-start)/2;

        return merge(query(2*node,start,m,l,r),query(2*node+1,m+1,end,l,r));
    }
}