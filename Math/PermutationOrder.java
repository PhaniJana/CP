import java.io.*;
import java.util.*;
public class PermutationOrder{
    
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
        SegmentTree(int n){
            this.n = n;
            tree = new long[4*n];
            build(0,1,n-1);
        }
        private void build(int idx,int l,int r){
            if(l==r){
                tree[idx] = 1L;
                return;
            }
            int mid = l + (r-l)/2;
            build(2*idx+1,l,mid);
            build(2*idx+2,mid+1,r);
            tree[idx] = tree[2*idx+1] + tree[2*idx+2];
        }
        public int query(long key){
            return query(0,1,n-1,key);
        }
        private int query(int idx,int l,int r,long key){
            if(l==r){
                tree[idx]--;
                return l;
            }
            int mid = l + (r-l)/2;
            int ans;
            if(tree[2*idx+1] >= key) ans = query(2*idx+1,l,mid,key);
            else ans = query(2*idx+2,mid+1,r,key - tree[2*idx+1]);
            tree[idx] = tree[2*idx+1] + tree[2*idx+2];
            return ans;
        }
        public long query(int l,int r){
            return query(0,1,n-1,l,r);
        }
        private long query(int idx,int l,int r,int p,int q){
            if(r < p || l > q) return 0L;
            if(l>=p && r<=q) return tree[idx];
            int mid = l + (r-l)/2;
            return query(2*idx+1,l,mid,p,q) + query(2*idx+2,mid+1,r,p,q);
        }
        public void update(int idx){
            update(0,1,n-1,idx);
        }
        private void update(int idx,int l,int r,int id){
            if(l==r){
                tree[idx]--;
                return;
            }
            int mid = l + (r-l)/2;
            if(id<=mid) update(2*idx+1,l,mid,id);
            else update(2*idx+2,mid+1,r,id);
            tree[idx] = tree[2*idx+1] + tree[2*idx+2]; 
        }
    }
    static final long M = 1_000_000_007L;
    static final long INF = Long.MAX_VALUE;
    static final long NEG = Long.MIN_VALUE;
    static long[] fact;
    public static void main(String[] args) throws Exception {
        FastReader fs = new FastReader();
        StringBuilder out = new StringBuilder();

        fact = new long[21];
        fact[0] = 1;
        for(int i=1;i<=20;i++) fact[i] = fact[i-1] * i;
        int T = 1;
        T = fs.nextInt();
        while(T-- > 0){
            int type = fs.nextInt();
            if(type==1) solve1(fs,out);
            else solve2(fs,out);
        }
        System.out.print(out);
    }

    static void solve1(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        long k = sc.nextLong();
        SegmentTree sg = new SegmentTree(n+1);
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            int rem = n - 1 - i;
            long curr = (k + fact[rem] - 1) / fact[rem];
            ans[i] = sg.query(curr);
            k -= (curr - 1) * fact[rem];
        }
        for(int num : ans) out.append(num+" ");
        out.append("\n");
    }

    static void solve2(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        int[] arr = sc.nextIntArray(n);
        
        long ans=0;
        SegmentTree sg = new SegmentTree(n+1);
        for(int i=0;i<n;i++){
            int rem = n-1-i;
            long alive = sg.query(1,arr[i]-1);
            ans += alive * fact[rem];
            sg.update(arr[i]);
        }
        out.append(ans + 1 + "\n");
    }

}