import java.io.*;
import java.util.*;
public class FixedLengthPathsII{
    static class SegmentTree{
        long[] tree;
        int n; 
        SegmentTree(int _n){
            n = _n;
            tree = new long[4*n];
        }
        public void update(int idx,long val){
            update(0,0,n-1,idx,val);
        }
        public long query(int l,int r){
            return query(0,0,n-1,l,r);
        }
        private long query(int idx,int l,int r,int p,int q){
            if(r<p || q<l) return 0;
            if(p<=l && r<=q) return tree[idx];
            int mid = (l+r)/2;
            return (query(2*idx+1,l,mid,p,q) + query(2*idx+2,mid+1,r,p,q));
        }
        private void update(int idx,int l,int r,int index,long val){
            if(l==r) {
                tree[idx] = (tree[idx] + val);
                return;
            }
            int mid = (l+r)/2;
            if(index<=mid){
                update(2*idx+1,l,mid,index,val);
            }else update(2*idx+2,mid+1,r,index,val);
            tree[idx] = (tree[2*idx+1] + tree[2*idx+2]);
        }
    }

    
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


    static final long M = 1_000_000_007L;
    static final long INF = Long.MAX_VALUE;
    static int[][] dirs = {{1,0},{0,1},{-1,0},{0,-1}};
    static final long NEG = Long.MIN_VALUE;
    static int k1;
    static int k2;
    static List<List<Integer>> tree = new ArrayList<>();
    static int NAX = 200001;
    static int[] subtree = new int[NAX];
    static boolean[] removed = new boolean[NAX];
    static long ans = 0;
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

    static void solve(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        k1 = sc.nextInt();
        k2 = sc.nextInt();
        for(int i=0;i<=n;i++){
            tree.add(new ArrayList<>());
        }
        for(int i=0;i<n-1;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            tree.get(u).add(v);
            tree.get(v).add(u);
        }
        solve(1);
        out.append(ans);
    }
    
    static void solve(int node){
        subtree_dfs(node,-1);
        int centroid = node;
        int size = subtree[node];
        
        // find centroid
        while(true){
            boolean down = false;
            for(int v : tree.get(centroid)){
                if(removed[v] || subtree[v] > subtree[centroid]) continue;
                if(subtree[v] > size / 2){
                    centroid = v;
                    down = true;
                    break;
                }
            }
            if(!down) break;
        }

        SegmentTree sg = new SegmentTree(size + 1);
        sg.update(0,1);
        for(int v : tree.get(centroid)){
            if(removed[v]) continue; 
            List<Integer> depth = new ArrayList<>();
            depth_dfs(v,centroid,1,depth);
            for(int d : depth) {
                int l = Math.max(0,k1-d);
                int r = Math.min(size,k2 - d);
                if(l<=r) ans += sg.query(l,r);
                /*for(int i=k1;i<=k2;i++) 
                    if(i-d >= 0 && i-d <= size) ans += 1L*freq[i-d]; */
            }
            for(int d : depth) sg.update(d,1);
            
        }

        removed[centroid] = true;
        for(int v : tree.get(centroid)){
            if(removed[v]) continue;
            solve(v);
        }
    }

    static void subtree_dfs(int node,int par){
        subtree[node] = 1;
        for(int v : tree.get(node)){
            if(removed[v] || v == par) continue;
            subtree_dfs(v,node);
            subtree[node] += subtree[v];
        }
    }

    static void depth_dfs(int node,int par,int d,List<Integer> depth){
        depth.add(d);
        for(int v : tree.get(node)){
            if(removed[v] || v == par) continue;
            depth_dfs(v,node,d+1,depth);
        }
    }
}


















