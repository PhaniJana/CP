import java.io.*;
import java.util.*;
public class FixedLengthPathsI{
    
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
    static int NAX = 200001;
    static int[] subtree = new int[NAX];
    static boolean[] removed = new boolean[NAX]; 
    static List<List<Integer>> tree = new ArrayList<>();
    static long ans = 0;
    static int k;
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
        k = sc.nextInt();
        for(int i=0;i<=n;i++) tree.add(new ArrayList<>());
        for(int i=0;i<n-1;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            tree.get(u).add(v);
            tree.get(v).add(u);
        }
        solve(1);
        out.append(ans);
    }

    private static void dfs(int node,int par){
        subtree[node] = 1;
        for(int v : tree.get(node)){
            if(par == v || removed[v]) continue;
            dfs(v,node);
            subtree[node] += subtree[v];
        }
    }
    private static void dfs_depths(int node,int par,int d,List<Integer> depths){
        depths.add(d);
        for(int v : tree.get(node)){
            if(v == par || removed[v]) continue;
            dfs_depths(v,node,d+1,depths);
        }
    }
    static void solve(int node){
        dfs(node,-1);
        int size = subtree[node];
        int centroid = node;
        while (true) {
            boolean down = false;
        
            for (int v : tree.get(centroid)) {
                if(!removed[v] && subtree[v] < subtree[centroid] && subtree[v] > size){
                    centroid = v;
                    down = true;
                    break;
                }    
            }
            if (!down) break;
        }

        int[] freq = new int[size+1];
        freq[0] = 1;
        for(int v : tree.get(centroid)){
            if(removed[v]) continue;
            List<Integer> depths = new ArrayList<>();
            dfs_depths(v,centroid,1,depths);
            for(int d : depths) if(k >= d && k-d <= size) ans += 1L*freq[k-d];
            for(int d : depths) freq[d]++;
        }

        removed[centroid] = true;
        for(int v : tree.get(centroid)){
            if(removed[v]) continue;
            solve(v);
        }
    }

}