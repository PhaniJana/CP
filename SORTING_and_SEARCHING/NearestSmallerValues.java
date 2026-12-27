import java.io.*;
import java.util.*;
public class NearestSmallerValues{
    static class CoordinateCompression{
        int[] nums;
        List<Integer> unq;
        CoordinateCompression(int[] _nums){
            nums = _nums.clone();
            build();
            getArray(_nums);
        }
        private void build(){
            Arrays.sort(nums);
            unq = new ArrayList<>();
            for(int num : nums){
                if(unq.isEmpty() || unq.get(unq.size()-1)!=num) unq.add(num);
            }
        }
        public int getSize(){
            return unq.size();
        }
        public void getArray(int[] arr){
            int n = arr.length;
            for(int i=0;i<n;i++){
                arr[i] = search(arr[i]);
            }
        }
        public int search(int num){
            int idx = Collections.binarySearch(unq,num);
            if(idx<0) idx = - idx - 1;
            return idx;
        }
    } 


    static class SegmentTree {
        long[] tree;
        int n;
        SegmentTree(int n){
            this.n = n;
            tree = new long[4*n];
        }
        private long query(int idx,int l,int r,int p,int q){
            if(r<p || l>q) return 0L;
            if(l>=p && r<=q) return tree[idx];
            int mid = (l+r)/2;
            return Math.max(query(2*idx+1,l,mid,p,q),query(2*idx+2,mid+1,r,p,q));
        }

        private void update(int idx,int l,int r,int id,long val){
            if(l==r){
                tree[idx] = val;
                return;
            }
            int mid = (l+r)/2;
            if(id<=mid) update(2*idx+1,l,mid,id,val);
            else update(2*idx+2,mid+1,r,id,val);
            tree[idx] = Math.max(tree[2*idx+1],tree[2*idx+2]);
        }
        public void update(int idx,long val){
            update(0,0,n-1,idx,val);
        }
        public long query(int l,int r){
            return query(0,0,n-1,l,r);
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
    static int[][] dirs = {{1,0},{0,1},{-1,0},{0,-1}};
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
        int n = sc.nextInt();
        
        int[] nums = sc.nextIntArray(n);
        CoordinateCompression cc = new CoordinateCompression(nums);
        SegmentTree sg = new SegmentTree(cc.getSize() + 1);
        for(int i=0;i<n;i++){
            out.append(sg.query(0,nums[i]-1)+" ");
            sg.update(nums[i],i+1);
        }
        
    }
}