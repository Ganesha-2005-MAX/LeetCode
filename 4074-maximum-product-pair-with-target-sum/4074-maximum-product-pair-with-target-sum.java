class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i =0; i<nums.length;i++){
            map.put(nums[i],i);
        }
        long p = Long.MIN_VALUE;
        int[] res = new int[]{-1,-1};
        for(int i=0;i<nums.length;i++){
            int com = target-nums[i];
            if(nums[i]>com && map.containsKey(com)){
                long cp = (long)nums[i]*com;
                if(cp>p){
                    p=cp;
                    res[0]=i;
                    res[1]=map.get(com);
                }
            }
        }
        return res;
    }
}