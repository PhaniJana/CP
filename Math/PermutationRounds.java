import java.io.*;
public class PermutationRounds{
    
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
    static int MAXN = 2 * (int)1e5;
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


    static long add(long a,long b) {return (a+b)%M;}
    static long sub(long a,long b) {return (a-b+M)%M;}
    static long mul(long a,long b) {return (a*b)%M;}
    static long div(long a,long b) {return (a*pow(b,M-2))%M;}
    static long pow(long a,long b){
        if(b==0) return 1;
        long half = pow(a,b/2);
        long ans = (half*half)%M;
        if(b%2==1) ans = (ans * a)%M;
        return ans;
    }


    
    static void solve(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        int[] next = new int[n+1];
        for(int i=1;i<=n;i++){
            int u = sc.nextInt();
            next[i] = u;
        }
        boolean[] vis = new boolean[n+1];
        int[] spf = new int[MAXN + 1];
        for(int i=0;i<=MAXN;i++) spf[i] = i;
        for(int i=2;i<=MAXN;i++){
            if(spf[i]==i){
                for(int j=i;j<=MAXN;j+=i){
                    if(spf[j]==j) spf[j] = i;
                }
            }
        }
        int[] maxPow = new int[MAXN + 1];
        for(int i=1;i<=n;i++){
            if(vis[i]) continue;
            int cycle = 0;
            int j=i;
            while(!vis[j]){
                vis[j] = true;
                j = next[j];
                cycle++;
            }
            while(cycle != 1){
                int exp = 0;
                int p = spf[cycle];
                while(cycle%p==0){
                    exp++;
                    cycle /= p;
                }
                maxPow[p] = Math.max(exp,maxPow[p]);
            }
        }
        long ans = 1;
        for(int i=2;i<=MAXN;i++){
            long curr = pow(i,maxPow[i]);
            ans = mul(ans,curr);
        }
        out.append(ans);
    }

}