
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] rightSum = new long[nums.length];
        HashMap<Long,Integer> map = new HashMap<>();

        rightSum[nums.length-1] = nums[nums.length-1];

        for(int i=nums.length-2; i>=0; i--) {
            rightSum[i] = nums[i] + rightSum[i+1];
        }

        int left = 1;
        int right = nums.length-1;
        long min = Long.MAX_VALUE;
        long leftSum = 0;

        for(int i=0; i<nums.length-1; i++) {
            leftSum += nums[i];

            long avg = Math.abs(leftSum / left - rightSum[i+1] / right);

            left++;
            right--;

            if (!map.containsKey(avg)) {
                map.put(avg, i);
            }
        }

        long sum = 0;
        for(int a:nums) {
            sum += a;
        }

        sum = sum / nums.length;

        if (!map.containsKey(sum)) {
            map.put(sum, nums.length-1);
        }

        for(long key: map.keySet()) {
            min = Math.min(key, min);
        }

        return map.get(min);
    }
}
