class Solution {
    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int min1= Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for(int a:nums)
        {
            if(a>=max1)
            {
               
                max2=max1;
                 max1 = a;
            }
            else  if(a>max2)
            {
                max2=a;
            }
            if(a<=min1)
            {
                 min2 = min1;
                min1=a;
           
            }
            else if(a<min2)
            {
                min2 = a;
            }
        }
         long p1 = Math.abs((long) max1 * max2);
        long p2 = Math.abs((long) min1 * min2);
        long p3 = Math.abs((long) max1 * min1);

        long maxPair = Math.max(p1, Math.max(p2, p3));

        return maxPair * 100000L;
    }
}