import java.io.*;
import java.util.*;
public class RangeQueriesandCopies{
    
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
        long val;
        Node left;
        Node right;
        Node(long val){
            this.val = val;
            left = null;
            right = null;
        }
        Node(Node node){
            val = node.val;
            left = node.left;
            right = node.right;
        }
    }
    static class SegmentTree{
        long[] nums;
        int n;
        public Node root;
        SegmentTree(long[] nums,int n){
            this.n = n;
            this.nums = nums;
            
            root = build(0,n-1);
        }
        private Node build(int l,int r){
            if(l==r){
                return new Node(nums[l]);
            }
            int mid = (l+r)/2;
            Node node = new Node(0);
            node.left = build(l,mid);
            node.right = build(mid+1,r);
            node.val = node.left.val + node.right.val;
            return node;
        }
        private long query(Node node,int l,int r,int p,int q){
            if(r < p || l > q || node==null) return 0L;
                
            if(l>=p && r<=q) return node.val;
            int mid = (l+r)/2;
            return query(node.left,l,mid,p,q) + query(node.right,mid+1,r,p,q);
        }

        private Node update(Node node,int l,int r,int idx,long val){
            if(l==r){
                return new Node(val); 
            }
            int mid = (l+r)/2;
            Node nn = new Node(node);
            if(idx<=mid){
                Node left = update(node.left,l,mid,idx,val);
                nn.left = left;
            }
            else{
                Node right = update(node.right,mid+1,r,idx,val);
                nn.right = right;
            }
            nn.val = nn.left.val + nn.right.val;
            return nn;
        }
        public Node update(Node root,int idx,long val){
            return update(root,0,n-1,idx,val);
        }
        public long query(Node root,int l,int r){
            return query(root,0,n-1,l,r);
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
        int q = sc.nextInt();
        long[] nums = sc.nextLongArray(n);
        SegmentTree sg = new SegmentTree(nums,n);
        List<Node> roots = new ArrayList<>();
        roots.add(sg.root);
        while(q-- > 0){
            int type = sc.nextInt();
            int k = sc.nextInt() - 1;
            if(type==1){
                int a = sc.nextInt() - 1;
                long x = sc.nextLong();
                roots.set(k,sg.update(roots.get(k),a,x));
            }else if(type==2){
                int a = sc.nextInt()-1;
                int b = sc.nextInt()-1;
                long ans = sg.query(roots.get(k),a,b);
                out.append(ans+"\n");
            }else{
                roots.add(new Node(roots.get(k)));
            }
        }
    }

}