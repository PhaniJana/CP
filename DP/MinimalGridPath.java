import java.io.*;
import java.util.*;
public class MinimalGridPath{
    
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
    static final int INF = (int)1e5;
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
    static void coordinatecompress(List<Integer> q,int[][] rank,int d,int n){
        Collections.sort(q);
        List<Integer> nums = new ArrayList<>();
        for(int i=0;i<q.size();i++){
            if(nums.isEmpty() || !nums.get(nums.size()-1).equals(q.get(i))){
                nums.add(q.get(i));
            }
        }
        for (int i = Math.max(0, d - n + 1);i <= Math.min(d, n - 1); i++) {
            int j = d - i;
            rank[i][j] = Collections.binarySearch(nums,rank[i][j]);
            rank[i][j]++;
        }
    }


    static void solve(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        char[][] arr = new char[n][n];
        for(int i=0;i<n;i++){
            arr[i] = sc.next().toCharArray();
        }
        int[][] rank = new int[n][n];


        
        for (int d = 2* n - 2; d >= 0; d--) {
            List<Integer> list = new ArrayList<>();
            for (int i = Math.max(0, d - n + 1);i <= Math.min(d, n - 1); i++) {
                int j = d - i;
                int down = i+1 < n ? rank[i+1][j] : INF;
                int l = j+1<n ? rank[i][j+1] : INF;
                rank[i][j] = (arr[i][j] - 'A')*10000 + Math.min(down,l);
                list.add(rank[i][j]);
            }
            coordinatecompress(list,rank,d,n);
        }

        StringBuilder ans = new StringBuilder();
        int i = 0, j = 0;
    
        while (true) {
            ans.append(arr[i][j]);
    
            if (i == n - 1 && j == n - 1) break;
    
            if (i == n - 1) {
                j++;
            } else if (j == n - 1) {
                i++;
            } else if (rank[i + 1][j] <= rank[i][j + 1]) {
                i++;
            } else {
                j++;
            }
        }
    
        out.append(ans).append('\n');
    }

}