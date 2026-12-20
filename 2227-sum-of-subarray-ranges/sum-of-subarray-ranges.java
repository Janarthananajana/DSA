class Solution {
    public long subArrayRanges(int[] nums) {
      
      long sum =0;
      for(int i=0;i<nums.length;i++)
      {
        int min = Integer.MAX_VALUE;
      int max = Integer.MIN_VALUE;
        for(int j = i;j<nums.length;j++)
        {
            min = Math.min(nums[j],min);
            max = Math.max(nums[j],max);
            sum+=(long)max-min;
        }
      }
      return sum;
    }
}