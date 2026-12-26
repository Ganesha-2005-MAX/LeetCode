class Solution {
    public long extremumRatioSum(int[] nums) {
        long total = 0;
        int n = nums.length;
        int i =0;

        while(i<n){
            int j =i;
            while(j<n && nums[j] == nums[i]){
                j++;
            }
            long len = j-i;
            total +=len*(len+1)/2;
            i=j;
        }
        return total;
    }
}