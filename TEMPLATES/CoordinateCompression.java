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
