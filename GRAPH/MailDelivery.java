import java.io.*;
import java.util.*;
public class MailDelivery{
    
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
    static int MAXN = 2*(int)1e5;
    static boolean[] vis = new boolean[MAXN];
    static int[] degree = new int[MAXN];
    static List<Integer> ans = new ArrayList<>();
    static List<List<int[]>> graph = new ArrayList<>();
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

    static void dfs(int u){
        List<int[]> list = graph.get(u);
        while(!list.isEmpty()){
            int[] node = list.get(list.size() - 1);
            list.remove(list.size() - 1);
            if(vis[node[1]]) continue;
            vis[node[1]] = true;
            dfs(node[0]);
        }
        ans.add(u);
    }
    static void solve(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        int m = sc.nextInt();
        for(int i=0;i<=n;i++) graph.add(new ArrayList<>());
        for(int i=0;i<m;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph.get(v).add(new int[]{u,i});
            graph.get(u).add(new int[]{v,i});
            degree[u]++;
            degree[v]++;
        }
        
        for(int i=1;i<=n;i++){
            if(degree[i]%2 == 1){
                out.append("IMPOSSIBLE");
                return;
            }
        }
        dfs(1);
        if(ans.size() != m+1){
            out.append("IMPOSSIBLE");
            return;
        }
        for(int u : ans) out.append(u+" ");
        
    }

}