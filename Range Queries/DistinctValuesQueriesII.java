import java.io.*;
import java.util.*;
public class DistinctValuesQueriesII{
    static class CoordinateCompression{
        List<Integer> nums;
        List<Integer> unq;
        CoordinateCompression(List<Integer> nums){
            this.nums = nums;
            build();
        }
        private void build(){
            Collections.sort(nums);
            unq = new ArrayList<>();
            for(int num : nums){
                if(unq.isEmpty() || unq.get(unq.size()-1)!=num) unq.add(num);
            }
        }
        public int getSize(){
            return unq.size();
        }
        public int search(int num){
            int idx = Collections.binarySearch(unq,num);
            if(idx<0) idx = - idx - 1;
            return idx;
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
    static class Query{
        int l;
        int r;
        int i;
        int t;
        Query(int _l,int _r,int _i,int _t){
            l =_l;
            r = _r;
            i = _i;
            t = _t;
        }
    }

    static final long M = 1_000_000_007L;
    static final long INF = Long.MAX_VALUE;
    static final long NEG = Long.MIN_VALUE;
    static int[] freq;
    static int s;
    static int e;
    static int currT;
    static int unq;
    static List<int[]> updates;
    static int sz = 447;
    static int[] nums;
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
        int[][] temp = new int[q][3];
        nums = new int[n];
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<n;i++) {
            nums[i] = sc.nextInt();
            list.add(nums[i]);
        }
        for(int i=0;i<q;i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            temp[i][0] = a;
            temp[i][1] = b;
            temp[i][2] = c;
            if(a==1) list.add(c);
        }
        CoordinateCompression cc = new CoordinateCompression(list);
        for(int i=0;i<n;i++) nums[i] = cc.search(nums[i]);
        for(int i=0;i<q;i++) if(temp[i][0]==1) temp[i][2] = cc.search(temp[i][2]);
        freq = new int[cc.getSize()+1];
        List<Query> queries = new ArrayList<>();
        updates = new ArrayList<>();
        updates.add(new int[]{n,1,1});
        int time = 0;
        int idx = 0;
        int[] dummy = nums.clone();
        for(int i=0;i<q;i++){
            int a = temp[i][0];
            int b = temp[i][1]-1;
            int c = temp[i][2];
            if(a==1){
                time++;
                updates.add(new int[]{b,c,dummy[b]});
                dummy[b] = c;
            }else{
                queries.add(new Query(b,c-1,idx++,time));
            }
        }
        Collections.sort(queries, (a, b) -> {
            int x = a.l / sz;
            int y = b.l / sz;
        
            if(x != y) return x - y;
        
            int x2 = a.r / sz;
            int y2 = b.r / sz;
        
            if(x2 != y2) {
                return (x % 2 == 0) ? x2 - y2 : y2 - x2;
            }
        
            return (x2 % 2 == 0) ? a.t - b.t : b.t - a.t;
        });
        s = 0;
        e = -1;
        currT = 0;
        unq=0;
        String[] ans = new String[queries.size()];
        for(Query qr : queries){
            
            while(currT < qr.t) addUpdate(++currT);
            while(currT > qr.t) removeUpdate(currT--);

            while(s < qr.l) remove(s++);
            while(e < qr.r) add(++e);
            

            while(s > qr.l) add(--s);
            while(e > qr.r) remove(e--);
            int len = qr.r - qr.l + 1;
            ans[qr.i] =  len == unq ? "YES" : "NO";
        }
        for(String s : ans) out.append(s+"\n");
    }
    static void add(int idx){
        freq[nums[idx]]++;
        if(freq[nums[idx]]==1) unq++;
    }
    static void remove(int idx){
        freq[nums[idx]]--;
        if(freq[nums[idx]]==0) unq--;
    }
    static void removeUpdate(int idx) {
        int[] arr = updates.get(idx);

        int pos = arr[0];
        int oldVal = arr[2];
        int newVal = nums[pos];

        if(pos >= s && pos <= e) {
            remove(pos);
            nums[pos] = oldVal;
            add(pos);
        } else {
            nums[pos] = oldVal;
        }
    }

    static void addUpdate(int idx) {
        int[] arr = updates.get(idx);

        int pos = arr[0];
        int newVal = arr[1];

        if(pos >= s && pos <= e) {
            remove(pos);
            nums[pos] = newVal;
            add(pos);
        } else {
            nums[pos] = newVal;
        }
    }
}