import java.io.*;
import java.util.*;
public class WordCombinations{
            static class Pair{
                        String s;
                        long h;
                        Pair(String s,long h){
                                    this.s = s;
                                    this.h=h;
                        }
            }
    static class DoubleRollingHash {
                private static final long MOD1 = 1_000_000_007L;
                private static final long MOD2 = 1_000_000_009L;
            
                private static final long BASE1 = 911382323L;
                private static final long BASE2 = 972663749L;
            
                private final long[] hash1, hash2;
                private final long[] pow1, pow2;
            
                public DoubleRollingHash(char[] arr) {
                    int n = arr.length;
            
                    hash1 = new long[n + 1];
                    hash2 = new long[n + 1];
                    pow1 = new long[n + 1];
                    pow2 = new long[n + 1];
            
                    pow1[0] = pow2[0] = 1;
            
                    for (int i = 0; i < n; i++) {
                        pow1[i + 1] = (pow1[i] * BASE1) % MOD1;
                        pow2[i + 1] = (pow2[i] * BASE2) % MOD2;
            
                        // +1 so that 0 values also contribute
                        long val = arr[i] + 1L;
            
                        hash1[i + 1] = (hash1[i] * BASE1 + val) % MOD1;
                        hash2[i + 1] = (hash2[i] * BASE2 + val) % MOD2;
                    }
                }
            
                // Returns hash of subarray [l, r] (inclusive)
                public long getHash(int l, int r) {
                    long x1 = (hash1[r + 1] - hash1[l] * pow1[r - l + 1]) % MOD1;
                    if (x1 < 0) x1 += MOD1;
            
                    long x2 = (hash2[r + 1] - hash2[l] * pow2[r - l + 1]) % MOD2;
                    if (x2 < 0) x2 += MOD2;
            
                    
                    return ((x1<<32) | x2);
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
        String s = sc.next();
                int m = s.length();
        int n = sc.nextInt();
        Pair[] dict = new Pair[n];
            DoubleRollingHash d = new DoubleRollingHash(s.toCharArray());
                
            for(int i=0;i<n;i++){
                        String k = sc.next();
                        DoubleRollingHash dl=new DoubleRollingHash(k.toCharArray());
                        long h = dl.getHash(0,k.length()-1);
                        dict[i] = new Pair(k,h);
            }
            Arrays.sort(dict,(a,b)->{
                return a.s.length() - b.s.length();
            });
            List<List<Integer>> valid = new ArrayList<>();
                for(int i=0;i<m;i++) valid.add(new ArrayList<>());
                for(int i=0;i<m;i++){
                            for(int j=0;j<n;j++){
                                        int len = dict[j].s.length();
                                        if(len > m-i) break;
                                        if(dict[j].h == d.getHash(i,i+len-1)) valid.get(i).add(j);
                            }
                }
                long[] dp = new long[m+1];
                dp[m] = 1;
                for(int idx=m-1;idx>=0;idx--){
                            long ways = 0;
                             for(int j : valid.get(idx)){
                                         int len = dict[j].s.length();
                                         ways = (ways + dp[idx+len]) % M;
                             }
                             dp[idx] = ways;
                }
                out.append(dp[0]);
                
                
                
    }

}


















