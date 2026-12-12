class Solution {
    public long maxProduct(int[] nums) {
      Arrays.sort(nums);
     
      int n=nums.length;
      long res1=Math.abs(1L*nums[0]*nums[1]);
      long res2=Math.abs(1L*nums[n-1]*nums[n-2]);
      long res3=Math.abs(1L*nums[0]*nums[n-1]);
      long bp=Math.max(res2,Math.max(res1,res3));
      return bp*100000L;
    }
}