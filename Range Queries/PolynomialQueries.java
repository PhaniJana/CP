import java.io.*;
public class PolynomialQueries{
    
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
        int n;
        long[] tree;
        long[] lazy;
        long[] d;
        SegmentTree(int n,long[] nums){
            this.n = n;
            tree = new long[4*n];
            lazy = new long[4*n];
            d = new long[4*n];
            build(0,0,n-1,nums);
        }
        private void build(int idx,int l,int r,long[] nums){
            if(l==r){
                tree[idx] = nums[l];
                return;
            }
            int mid = l + (r-l)/2;
            build(2*idx+1,l,mid,nums);
            build(2*idx+2,mid+1,r,nums);
            tree[idx] = tree[2*idx+1] + tree[2*idx+2];
        }
        private void push(int idx,int l,int r){
            if(lazy[idx]!=0 || d[idx]!=0){
                int len = r - l + 1;
                // n/2 * (2a + (n-1)d)
                tree[idx] += len*(2*lazy[idx] + d[idx]*(len-1))/2L;
                if(l!=r){
                    int mid = l + (r-l)/2;
                    int left = mid - l + 1;
                    lazy[2*idx+1] += lazy[idx];
                    d[2*idx+1] += d[idx];
                    lazy[2*idx+2] +=  lazy[idx] + left*d[idx];
                    d[2*idx+2] += d[idx];
                }
                lazy[idx] = 0;
                d[idx] = 0;
            }
            
        }
        private void update(int idx,int l,int r,int p,int q){
            push(idx,l,r);
            if(r<p || l>q) return;
            
            if(l>=p && r<=q){
                lazy[idx] +=  l - p + 1L;
                d[idx]++;
                push(idx,l,r);
                return;
            }
            int mid = l + (r-l)/2;
            update(2*idx+1,l,mid,p,q);
            update(2*idx+2,mid+1,r,p,q);
            tree[idx] = tree[2*idx+1] + tree[2*idx+2];
        }
        private long query(int idx,int l,int r,int p,int q){
            push(idx,l,r);
            if(r<p || l>q) return 0L;
            
            if(l>=p && r<=q) return tree[idx];
            int mid = l + (r-l)/2;
            return query(2*idx+1,l,mid,p,q) + query(2*idx+2,mid+1,r,p,q);
        }
        public long query(int l,int r){
            return query(0,0,n-1,l,r);
        }
        public void update(int l,int r){
            update(0,0,n-1,l,r);
        }
    }
    static final long M = 1_000_000_007L;
    static final long INF = Long.MAX_VALUE;
    static final long NEG = Long.MIN_VALUE;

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
        int m = sc.nextInt();
        long[] nums = sc.nextLongArray(n);
        SegmentTree sg = new SegmentTree(n,nums);
        while(m-- > 0){
            int type = sc.nextInt();
            int l = sc.nextInt()-1;
            int r = sc.nextInt()-1;
            if(type==1){
                sg.update(l,r);
            }else{
                out.append(sg.query(l,r)).append("\n");
            }
        }
        
    }

}