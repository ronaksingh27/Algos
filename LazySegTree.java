public class LazySegTree{
    int n;
    long[] tree;
    long[] lazy;

    LazySegTree(int n){
        this.n = n;
        this.tree = new long[4*n];// 1 indexed node
        this.lazy = new long[4*n];
    }

    //VARIABLE ITEMS PER PROBLEM
    static final long IDENTITY = 0;
    public long merge(long a, long b){
        return a + b;
    }

    public void apply(int node, int start, int end, long v){
        tree[node] += (v) * (end - start + 1);
        lazy[node] += v;
    }

    public void push(int node, int start, int end){
        if( lazy[node] != 0 ) {
            int m = start + (end - start)/2;

            apply(2*node,start,m,lazy[node]);
            apply(2*node+1,m+1,end,lazy[node]);

            lazy[node] = 0;
        }
    }

    public void update(int l, int r, long v){
        update(1,0,n-1,l,r,v);
    }
    private void update(int node, int start, int end, int l, int r, long v){
        if( r < start ||  end < l ) return ;
        if( l <= start && r >= end ){
            apply(node,start,end,v);
            return;
        }
        push(node,start,end);

        int m = start + (end - start)/2;

        update(2*node,start,m,l,r,v);
        update(2*node+1,m+1,end,l,r,v);

        tree[node] = merge(tree[2*node],tree[2*node+1]);
    }

    public long query(int l, int r){
        return query(1,0,n-1,l,r);
    }
    private long query(int node, int start, int end, int l, int r){
        if( r < start ||  end < l ) return IDENTITY;
        if( l <= start && r >= end ) return tree[node];
        push(node,start,end);

        int m = start + (end-start)/2;

        return merge(query(2*node,start,m,l,r),query(2*node+1,m+1,end,l,r));
    }
}