import java.io.*;
import java.util.*;
public class SlidingWindowCost{
    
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
    static TreeSet<Integer> s1;
    static TreeSet<Integer> s2;
    static long ss1,ss2;
    static long[] nums;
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
    static void add(int idx) {
        if (s1.isEmpty() || nums[idx] <= nums[s1.last()]) {
            s1.add(idx);
            ss1 += nums[idx];
        } else {
            s2.add(idx);
            ss2 += nums[idx];
        }

        balance();
    }

    static void remove(int idx) {
        if (s1.remove(idx)) {
            ss1 -= nums[idx];
        } else {
            s2.remove(idx);
            ss2 -= nums[idx];
        }

        balance();
    }

    static void balance() {
        while (s1.size() > s2.size() + 1) {
            int p = s1.pollLast();
            ss1 -= nums[p];
            s2.add(p);
            ss2 += nums[p];
        }

        while (s1.size() < s2.size()) {
            int p = s2.pollFirst();
            ss2 -= nums[p];
            s1.add(p);
            ss1 += nums[p];
        }
    }
    static void solve(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        int k = sc.nextInt();
        nums = sc.nextLongArray(n);
        s1 = new TreeSet<>((a, b) -> {
            int cmp = Long.compare(nums[a], nums[b]);
            return cmp != 0 ? cmp : Integer.compare(a, b);
        });

        s2 = new TreeSet<>((a, b) -> {
            int cmp = Long.compare(nums[a], nums[b]);
            return cmp != 0 ? cmp : Integer.compare(a, b);
        });
        ss1 = 0;
        ss2 = 0;
        for(int i=0;i<n;i++){
            add(i);
            if(i+1>=k){
                long m = nums[s1.last()];
                long ans = m * s1.size() - ss1 + ss2 - m * s2.size();
                out.append(Math.abs(ans)+" ");
                remove(i - k + 1);
            }
        }
        
    }

}