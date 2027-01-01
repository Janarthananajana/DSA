class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        HashSet<String> set = new HashSet<>();
        
        int c = 0;
        for(String s:words)
        {
          StringBuilder str1 = new StringBuilder(s);
          if(set.contains(str1.reverse().toString()))
          {
            c++;
          }
          else
          {
            set.add(s);
          }
        }
        return c;
    }
}