import java.io.*;
import java.util.*;
public class ForestQueriesII{
    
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
    static class Node{
        long[] tree;
        Node(int m){
            tree = new long[4*m];
        }
        Node(long[] tree){
            this.tree = tree;
        }
    }
    static class SegmentTree{
        Node[] tree;
        int n;
        int m;
        SegmentTree(long[][] nums,int n,int m){
            tree = new Node[4*n];
            this.n = n;
            this.m = m;
            build(0,0,n-1,nums);
        }
        private void build(int idx,int l,int r,long[][] nums){
            if(l==r){
                tree[idx] = new Node(m);
                buildInner(0,0,m-1,nums[l],tree[idx].tree);
                return;
            }
            int mid = (l+r)/2;
            build(2*idx+1,l,mid,nums);
            build(2*idx+2,mid+1,r,nums);
            tree[idx] = merge(2*idx+1,2*idx+2);
        }
        private void buildInner(int idx,int l,int r,long[] nums,long[] tree){
            if(l==r){
                tree[idx] = nums[l];
                return;
            }
            int mid = (l+r)/2;
            buildInner(2*idx+1,l,mid,nums,tree);
            buildInner(2*idx+2,mid+1,r,nums,tree);
            tree[idx] = tree[2*idx+1] + tree[2*idx+2];
        }
        private Node merge(int left,int right){
            long[] curr = new long[4*m];
            for(int i=0;i<4*m;i++){
                curr[i] = tree[left].tree[i] + tree[right].tree[i];
            }
            return new Node(curr);
        }

        private void update(int idx,int l,int r,int row,int col){
            if(l==r){
                updateInner(0,0,n-1,col,tree[idx].tree);
                return;
            }
            int mid = (l+r)/2;
            if(row<=mid) update(2*idx+1,l,mid,row,col);
            else update(2*idx+2,mid+1,r,row,col);
            tree[idx] = merge(2*idx+1,2*idx+2);
        }
        private void updateInner(int idx,int l,int r,int index,long[] tree){
            if(l==r){
                tree[idx] = 1 - tree[idx];
                return;
            }
            int mid = (l+r)/2;
            if(index<=mid) updateInner(2*idx+1,l,mid,index,tree);
            else updateInner(2*idx+2,mid+1,r,index,tree);
            tree[idx] = tree[2*idx+1] + tree[2*idx+2];
        }
        private long queryInner(int idx,int l,int r,int p,int q,long[] tree){
            if(r<p || l>q) return 0;
            if(l>=p && r<=q) return tree[idx];
            int mid = (l+r)/2;
            return queryInner(2*idx+1,l,mid,p,q,tree) + queryInner(2*idx+2,mid+1,r,p,q,tree);
        }
        private long query(int idx,int l,int r,int p,int q,int c1,int c2){
            if(r<p || l>q) return 0;
            if(l>=p && r<=q) return queryInner(0,0,m-1,c1,c2,tree[idx].tree);
            int mid = (l+r)/2;
            return query(2*idx+1,l,mid,p,q,c1,c2) + query(2*idx+2,mid+1,r,p,q,c1,c2);
        }
        public void update(int r,int c){
            update(0,0,n-1,r,c);
        }
        public long query(int r1,int r2,int c1,int c2){
            return query(0,0,n-1,r1,r2,c1,c2);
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

    static void solve(FastReader sc, StringBuilder out) throws Exception {
        int n = sc.nextInt();
        int m = sc.nextInt();
        char[][] forest = new char[n][n];
        for(int i = 0; i < n; i++){
            forest[i] = sc.next().toCharArray();
        }
        long[][] nums = new long[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                nums[i][j] = (forest[i][j] == '.'? 0 : 1);
            }
        }
        SegmentTree sg = new SegmentTree(nums,n,n);
        while(m-- > 0){
            int type = sc.nextInt();
            int y1 = sc.nextInt() - 1;
            int x1 = sc.nextInt() - 1;
            if(type==1){
                sg.update(y1,x1);
            }else{
                int y2 = sc.nextInt()-1;
                int x2 = sc.nextInt()-1;
                int r1 = Math.min(y1,y2);
                int r2 = Math.max(y1,y2);
                int c1 = Math.min(x1,x2);
                int c2 = Math.max(x1,x2);
                out.append(sg.query(r1,r2,c1,c2)).append("\n");
            }
        }
    }

}