import java.io.*;
import java.util.*;
public class MeetInTheMiddle{
    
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

    static void solve(int idx,long sum,int n,long[] arr,List<Long> nums){
        if(idx==n) {
            nums.add(sum);
            return;
        }
        solve(idx+1,sum,n,arr,nums);
        solve(idx+1,sum+arr[idx],n,arr,nums);
    }
    static void solve(FastReader sc, StringBuilder out) throws Exception {
        List<Long> left = new ArrayList<>();
        List<Long> right = new ArrayList<>();
        int n = sc.nextInt(); 
        long x = sc.nextLong();
        long[] nums = sc.nextLongArray(n);
        solve(0,0,n/2,nums,left);
        solve(n/2,0,n,nums,right);
        Collections.sort(left);
        long ans=0;
        for(long ele : right){
            long req = x - ele;
            int lb = lower_bound(req,left);
            int up = upper_bound(req,left);
            long len = (lb==-1 || left.get(lb)!=req) ? 0L : lb-up+1L;
            ans += len;
        }
        out.append(ans);
    }
    static int lower_bound(long x,List<Long> nums){
        int l=0,r = nums.size()-1;
        while(l<=r){
            int mid = (l+r)/2;
            if(nums.get(mid)<=x) l = mid+1;
            else r = mid-1;
        }
        return r;
    }
    static int upper_bound(long x,List<Long> nums){
        int l=0,r = nums.size()-1;
        while(l<=r){
            int mid = (l+r)/2;
            if(nums.get(mid)>=x) r = mid - 1;
            else l = mid + 1;
        }
        return l;
    }

}