class Node{
    char lc, rc;//aaabbbccc : lc = a, rc = c
    int pre;//aaabbbbccc => aaa
    int suf;///aaabbbbccc => ccc
    int len;// /aaabbbbccc + aaabbbbccc
    int best;//L.best or R.best or L.suff + R.pre if join is true

    Node(char lc, char rc, int pre, int suf, int len, int best){
        this.lc = lc;
        this.rc = rc;
        this.pre = pre;
        this.suf = suf;
        this.len = len;
        this.best = best;
    }

    static Node leaf(char c){
        return new Node(c,c,1,1,1,1);
    }
}

public class CustomMergeSegTree{
    int n;
    Node[] tree;

    CustomMergeSegTree(char[] s){
        this.n = s.length;
        this.tree = new Node[4*n];// 1 indexed node
        build(1,0,n-1,s);
    }

    public Node merge(Node L, Node R){
        boolean join = L.rc == R.lc;

        int pre = (join && L.pre == L.len) ? L.len + R.pre : L.pre;
        int suf = (join && R.suf == R.len) ? L.suf + R.len : R.suf;

        int best = Math.max(Math.max(L.best,R.best), join ? L.suf + R.pre : 0);

        return new Node(L.lc,R.rc,pre,suf,L.len + R.len,best);
    }

    public void build(int node, int start, int end, char[] s){
        if( start == end ) {
            tree[node] = Node.leaf(s[start]);
            return;
        }

        int m = start + (end - start)/2;

        build(2*node,start,m,s);
        build(2*node+1,m+1,end,s);

        tree[node] = merge(tree[node*2],tree[node*2 + 1]);
    }

    public void update(int i, char c){
        update(1,0,n-1,i,c);
    }
    private void update(int node, int start, int end, int i, char c){
        if( start == end ){
            tree[node] = Node.leaf(c);
            return;
        }
        int m = start + (end - start)/2;

        if( i <= m )update(2*node,start,m,i,c);
        else update(2*node+1,m+1,end,i,c);

        tree[node] = merge(tree[2*node],tree[2*node+1]);
    }


}