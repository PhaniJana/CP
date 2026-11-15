import java.io.*;
import java.util.*;
public class StaticRangeMinimumQueries{
    static class Query{
        int i;
        int l;
        int r;
        Query(int _i,int _l,int _r){
            i = _i;
            l = _l;
            r = _r;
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
    static final long NEG = Long.MIN_VALUE;
    static final int NAX = 200000;
    static final int LOG = 21;
    static int[][] table = new int[LOG][NAX];
    static int n;
    static int[] nums;
    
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

    static void solve(int l,int r,int d){
        if(l>=r) return;

        int mid = (l+r)/2;
        table[d][mid] = nums[mid];
        table[d][mid+1] = nums[mid+1];
        for(int i=mid-1;i>=l;i--){
            table[d][i] = Math.min(table[d][i+1],nums[i]);
        }
        for(int i=mid+2;i<=r;i++){
            table[d][i] = Math.min(table[d][i-1],nums[i]);
        }
        solve(l,mid,d+1);
        solve(mid+1,r,d+1);
    }
    static int find(int p,int q){
        if(p==q) return nums[p];
        int l=0,r = n-1;
        int d=0;
        while(true){
            int mid = (l+r)/2;
            if(q <= mid) r = mid;
            else if(p >= mid+1) l = mid+1;
            else{
                return Math.min(table[d][p],table[d][q]);
            }
            d++;
        }
    }
    static void solve(FastReader sc, StringBuilder out) throws Exception {
        n = sc.nextInt();
        int q = sc.nextInt();
        nums = sc.nextIntArray(n);
        solve(0,n-1,0);
        for(int i=0;i<q;i++){
            int l = sc.nextInt() - 1;
            int r = sc.nextInt() - 1;
            out.append(find(l,r)+"\n");
        }
    }

}