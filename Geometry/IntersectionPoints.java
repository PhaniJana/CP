import java.io.*;
import java.util.*;
public class IntersectionPoints{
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
    static class SegmentTree{
        long[] tree;
        int n; 
        SegmentTree(int _n){
            n = _n;
            tree = new long[4*n];
        }
        public void update(int idx,long val){
            update(0,0,n-1,idx,val);
        }
        public long query(int l,int r){
            return query(0,0,n-1,l,r);
        }
        private long query(int idx,int l,int r,int p,int q){
            if(r<p || q<l) return 0;
            if(p<=l && r<=q) return tree[idx];
            int mid = (l+r)/2;
            return (query(2*idx+1,l,mid,p,q) + query(2*idx+2,mid+1,r,p,q));
        }
        private void update(int idx,int l,int r,int index,long val){
            if(l==r) {
                tree[idx] = (tree[idx] + val);
                return;
            }
            int mid = (l+r)/2;
            if(index<=mid){
                update(2*idx+1,l,mid,index,val);
            }else update(2*idx+2,mid+1,r,index,val);
            tree[idx] = (tree[2*idx+1] + tree[2*idx+2]);
        }
    }

    static final long M = 1_000_000_007L;
    static final long INF = Long.MAX_VALUE;
    static final long NEG = Long.MIN_VALUE;
    static final int MAX = (int)1e6;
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
    static int check(int x1,int y1,int x2,int y2){
        if(x1==x2) return 1;
        return 0;
    }
    static void solve(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        List<int[]> points = new ArrayList<>();
        for(int i=0;i<n;i++){
            int x1 = sc.nextInt();
            int y1 = sc.nextInt();
            int x2 = sc.nextInt();
            int y2 = sc.nextInt();
            int type = check(x1,y1,x2,y2);
            if(type==0){
                points.add(new int[]{x1,y1,1,type});
                points.add(new int[]{x2,y2,-1,type});
            }else points.add(new int[]{x1,y1,y2,type});
        }
        Collections.sort(points,(a,b)->{
            if(a[0]==b[0]) {
                if(a[2] == -1 && b[3]==1) return 1;
                if(b[2] == -1 && a[3]==1) return -1;
                return a[1] - b[1];
            }
            return a[0] - b[0];
        });
        SegmentTree sg = new SegmentTree(2*MAX);
        long ans=0;
        for(int[] point : points){
            if(point[3]==0){
                sg.update(point[1]+MAX,point[2]);
            }else ans += sg.query(point[1]+MAX,point[2]+MAX);
        }
        out.append(ans);
    }

}