import java.io.*;
public class KnuthDivision{
    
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
    static int NAX = (int)1e5;
    static int ans = 0;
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
        long[] nums = new long[n];
        for(int i=0;i<n;i++) {
            nums[i] = sc.nextLong();
        }
        long[] prefix = new long[n+1];
        for(int i=0;i<n;i++) prefix[i+1] = prefix[i] + nums[i];
        long[] dp = new long[n*n];
        char[] opt = new char[n*n];
        for(int i=0;i<n;i++) opt[n * i + i] = (char)i;
        for(int len=2;len<=n;len++){
            for(int st=0;st<=n-len;st++){
                int end = st + len - 1;
                dp[n * st + end] = INF;
                int l = opt[n * st + (end-1)];
                int r = Math.min(end-1,opt[n*(st+1) + end]);
                opt[st*n + end] = (char)l;
                for(int k=l;k<=r;k++){
                    if(dp[st*n + end] > dp[st*n + k] + dp[(k+1)*n + end]){
                        dp[st*n + end] = dp[st*n + k] + dp[(k+1)*n + end];
                        opt[st*n + end] = (char)k;
                    }
                }
                dp[st*n + end] += prefix[end+1] - prefix[st];
            }
        }
        out.append(dp[n-1]);
        
    }

}