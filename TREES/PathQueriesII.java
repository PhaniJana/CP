import java.io.*;
import java.util.*;
public class PathQueriesII{
    
    static class FastReader {
        private final InputStream in = System.in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0;
        private int len = 0;
    
        FastReader() {
        }
    
        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
    
                if (len <= 0) {
                    return -1;
                }
            }
    
            return buffer[ptr++];
        }
    
        String next() throws IOException {
            int c;
    
            do {
                c = read();
            } while (c <= ' ' && c != -1);
    
            if (c == -1) {
                return null;
            }
    
            StringBuilder sb = new StringBuilder();
    
            while (c > ' ') {
                sb.append((char) c);
                c = read();
            }
    
            return sb.toString();
        }
    
        int nextInt() throws IOException {
            return (int) nextLong();
        }
    
        long nextLong() throws IOException {
            int c;
    
            do {
                c = read();
            } while (c <= ' ' && c != -1);
    
            if (c == -1) {
                throw new EOFException("Unexpected end of input");
            }
    
            long sign = 1;
    
            if (c == '-') {
                sign = -1;
                c = read();
            }
    
            long value = 0;
    
            while (c > ' ') {
                value = value * 10 + c - '0';
                c = read();
            }
    
            return value * sign;
        }
    
        double nextDouble() throws IOException {
            return Double.parseDouble(next());
        }
    
        String nextLine() throws IOException {
            StringBuilder sb = new StringBuilder();
            int c = read();
    
            if (c == -1) {
                return null;
            }
    
            while (c != '\n' && c != -1) {
                if (c != '\r') {
                    sb.append((char) c);
                }
                c = read();
            }
    
            return sb.toString();
        }
    
        char nextChar() throws IOException {
            return next().charAt(0);
        }
    
        int[] nextIntArray(int n) throws IOException {
            int[] arr = new int[n];
    
            for (int i = 0; i < n; i++) {
                arr[i] = nextInt();
            }
    
            return arr;
        }
    
        long[] nextLongArray(int n) throws IOException {
            long[] arr = new long[n];
    
            for (int i = 0; i < n; i++) {
                arr[i] = nextLong();
            }
    
            return arr;
        }
    
        double[] nextDoubleArray(int n) throws IOException {
            double[] arr = new double[n];
    
            for (int i = 0; i < n; i++) {
                arr[i] = nextDouble();
            }
    
            return arr;
        }
    
        String[] nextStringArray(int n) throws IOException {
            String[] arr = new String[n];
    
            for (int i = 0; i < n; i++) {
                arr[i] = next();
            }
    
            return arr;
        }
    
        char[] nextCharArray() throws IOException {
            return next().toCharArray();
        }
    }

     static class SegmentTree{
        long[] tree;
        int n; 
        long[] nums;
        SegmentTree(long[] nums){
            n = nums.length;
            this.nums = nums;
            tree = new long[4*n];
            build(0,0,n-1);
        }
        private void build(int idx,int l,int r){
            if(l==r) {
                tree[idx] = nums[l];
                return;
            }
            int mid = l+((r-l)>>1);
            build(2*idx+1,l,mid);
            build(2*idx+2,mid+1,r);
            tree[idx]=Math.max(tree[2*idx+1],tree[2*idx+2]);
        }
        public void update(int idx,long val){
            update(0,0,n-1,idx,val);
        }
        public long query(int l,int r){
            return query(0,0,n-1,l,r);
        }
        private long query(int idx,int l,int r,int p,int q){
            if(r<p || q<l) return Long.MIN_VALUE;
            if(p<=l && r<=q) return tree[idx];
            int mid = (l+r)/2;
            return Math.max(query(2*idx+1,l,mid,p,q),query(2*idx+2,mid+1,r,p,q));
        }
        private void update(int idx,int l,int r,int index,long val){
            if(l==r) {
                tree[idx] =  val;
                return;
            }
            int mid = (l+r)/2;
            if(index<=mid){
                update(2*idx+1,l,mid,index,val);
            }else update(2*idx+2,mid+1,r,index,val);
            tree[idx] = Math.max(tree[2*idx+1] , tree[2*idx+2]);
        }
    }

    static final long M = 1_000_000_007L;
    static final long INF = Long.MAX_VALUE;
    static final long NEG = Long.MIN_VALUE;
    static List<List<Integer>> tree;
    static int[] heavy,head,sub,parent,pos,depth;
    static int curr;
    public static void main(String[] args) throws Exception {
        FastReader fs = new FastReader();
        StringBuilder out = new StringBuilder();

        int T = 1;
        //T = fs.nextInt();

        while (T-- > 0) {
            solve(fs, out);
        }

        System.out.print(out);
    }

    private static void subtree(int u){
        int currMax = 0;
        sub[u]++;
        for(int v : tree.get(u)){
            if(v==parent[u]) continue;
            parent[v] = u;
            depth[v] = 1 + depth[u];
            subtree(v);
            sub[u] += sub[v];
            if(sub[v] > currMax){
                currMax = sub[v];
                heavy[u] = v;
            }
        }
    }
    private static void decompose(int u,int h){
        head[u] = h;
        pos[u] = curr++;
        if(heavy[u]!=-1) decompose(heavy[u],h);
        for(int v : tree.get(u)){
            if(v==parent[u] || v == heavy[u]) continue;
            decompose(v,v);
        }
    }
    static long findMax(int u,int v,SegmentTree sg){
        long ans = Long.MIN_VALUE;
        while(head[u]!=head[v]){
            if(depth[head[u]] < depth[head[v]]){
                int t = u;u=v;v=t;
            }
            ans = Math.max(ans,sg.query(pos[head[u]],pos[u]));
            u = parent[head[u]];
        }
        if(depth[u] < depth[v]) {
            int t = u;u=v;v=t;
        }
        ans = Math.max(ans,sg.query(pos[v],pos[u]));
        return ans;
    }
    static void solve(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        int q = sc.nextInt();
        long[] val = new long[n+1];
        for(int i=1;i<=n;i++) val[i] = sc.nextLong();
        tree = new ArrayList<>();
        for(int i=0;i<=n;i++) tree.add(new ArrayList<>());
        for(int i=0;i<n-1;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            tree.get(u).add(v);
            tree.get(v).add(u);
        }
        heavy = new int[n+1];
        Arrays.fill(heavy,-1);
        head = new int[n+1];
        sub = new int[n+1];
        parent = new int[n+1];
        pos = new int[n+1];
        depth = new int[n+1];
        curr = 0;
        subtree(1);
        decompose(1,1);
        long[] arr = new long[n+1];
        for(int i=1;i<=n;i++) arr[pos[i]] = val[i];
        SegmentTree sg = new SegmentTree(arr);
        while(q-- > 0){
            int type = sc.nextInt();
            int u = sc.nextInt();
            if(type==1){
                long x = sc.nextLong();
                sg.update(pos[u],x);
            }else{
                int v = sc.nextInt();
                long max = findMax(u,v,sg);
                out.append(max).append(" ");
            }
        }
    }

}