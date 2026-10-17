import java.io.*;
import java.util.*;
public class CountingPaths{
    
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
    static int[][] dp;
    static int[] depth;
    static final int LOG = 20;
    static int[] diff;
    static List<List<Integer>> tree;
    
    static void dfs1(int u,int p){
        dp[u][0] = p;
        for(int i=1;i<=LOG;i++){
            if(dp[u][i-1]!=-1)  dp[u][i] = dp[dp[u][i-1]][i-1];
            else break;
        }
        for(int b : tree.get(u)){
            if(b==p) continue;
            depth[b] = 1 + depth[u];
            dfs1(b,u);
        }
    }

    static void dfs2(int u,int p){
        for(int v : tree.get(u)){
            if(v==p) continue;
            dfs2(v,u);
            diff[u] += diff[v];
        }
    }
    static int lift(int u,int dis){
        for(int i=LOG;i>=0;i--){
            if(((dis>>i)&1)!=0) u = dp[u][i];
        }
        return u;
    }
    static int findLca(int u,int v){
        if(depth[u] < depth[v]){
            int temp = u;
            u = v;
            v = temp;
        }
        int dis = depth[u] - depth[v];
        u = lift(u,dis);
        if (u == v) return u;
        for(int i=LOG;i>=0;i--){
            if(dp[u][i] != dp[v][i]){
                u = dp[u][i];
                v = dp[v][i];
            }
        }
        return dp[u][0];
    }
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
        tree = new ArrayList<>();
        dp = new int[n+1][LOG+1];
        depth = new int[n+1];
        for(int[] d : dp) Arrays.fill(d,-1);
        for(int i=0;i<=n;i++) tree.add(new ArrayList<>());
        for(int i=0;i<n-1;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            tree.get(u).add(v);
            tree.get(v).add(u);
        }
        dfs1(1,-1);
        diff = new int[n+1];
        for(int i=0;i<m;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            int lca = findLca(u,v);
            diff[u]++;
            diff[v]++;
            if(lca!=-1) diff[lca]--;
            if(lca!=-1 && dp[lca][0]!=-1) diff[dp[lca][0]]--;
        }
        dfs2(1,-1);
        for(int i=1;i<=n;i++) out.append(diff[i]+" ");
        
    }

}