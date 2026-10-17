import java.io.*;
import java.util.*;
public class PathQueries{
    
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
        SegmentTree(long[] arr){
            n = arr.length;
            tree = new long[4*n];
            build(0,0,n-1,arr);
        }
        private void build(int idx,int l,int r,long[] arr){
            if(l==r){
                tree[idx] = arr[l];
                return;
            }
            int mid = l + (r-l)/2;
            build(2*idx+1,l,mid,arr);
            build(2*idx+2,mid+1,r,arr);
            tree[idx] = merge(tree[2*idx+1],tree[2*idx+2]);
        }
        public void update(int l,long val){
            update(0,0,n-1,l,val);
        }
        private void update(int idx,int l,int r,int index,long val){
            if(l==r){
                tree[idx]= val;
                return;
            }
            int mid = l + (r-l)/2;
            if(index<=mid) update(2*idx+1,l,mid,index,val);
            else update(2*idx+2,mid+1,r,index,val);
            tree[idx] = merge(tree[2*idx+1],tree[2*idx+2]);
        }
        private long query(int idx,int l,int r,int p,int q){
            if(r<p || l>q) return 0L;
            if(l>=p && r<=q) return tree[idx];
            int mid = l + (r-l)/2;
            return merge(query(2*idx+1,l,mid,p,q) , query(2*idx+2,mid+1,r,p,q));
        }
        public long query(int l,int r){
            return query(0,0,n-1,l,r);
        }
        private long merge(long a,long b){
            return a + b;
        }
    }
    static final long M = 1_000_000_007L;
    static final long INF = Long.MAX_VALUE;
    static final long NEG = Long.MIN_VALUE;
    static List<List<Integer>> tree;
    static long[] val;
    static int[] in;
    static int[] out;
    static long[] euler;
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
    static void tour(int u,int p,int[] time){
        euler[time[0]] = val[u];
        in[u] = time[0];
        time[0]++;
        for(int v : tree.get(u)){
            if(v==p) continue;
            tour(v,u,time);
        }
        out[u] = time[0];
        euler[time[0]] = -val[u];
        time[0]++;
    }
    static void solve(FastReader sc, StringBuilder ou) throws Exception {
        int n = sc.nextInt();
        int q = sc.nextInt();
        val = new long[n+1];
        for(int i=1;i<=n;i++) val[i] = sc.nextLong();
        tree = new ArrayList<>();
        for(int i=0;i<=n;i++) tree.add(new ArrayList<>());
        for(int i=0;i<n-1;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            tree.get(u).add(v);
            tree.get(v).add(u);
        }
        in = new int[n+1];
        out = new int[n+1];
        euler = new long[2*n + 1];
        int[] time = new int[1];
        time[0] = 1;
        tour(1,-1,time);
        SegmentTree sg = new SegmentTree(euler);
        while(q-- > 0){
            int type = sc.nextInt();
            int node = sc.nextInt();
            if(type==1){
                long x = sc.nextLong();
                sg.update(in[node],x);
                sg.update(out[node],-x);
            }else {
                long ans = sg.query(1,in[node]);
                
                ou.append(ans).append("\n");
            }
        }
    }

}