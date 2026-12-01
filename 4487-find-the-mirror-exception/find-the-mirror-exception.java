class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<String> set = new HashSet<>();
        for(int a:nums)
        {
            set.add(String.valueOf(a));
        }
        for(int a:nums)
        {
        
              String rev = new StringBuilder(String.valueOf(a))
                            .reverse()
                            .toString();

            rev = String.valueOf(Integer.parseInt(rev));

            if (!set.contains(rev)) {
                return a;
            }

        }
        return -1;
    }
}