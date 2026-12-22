class Solution {
    public int minDeletion(String s, int k) {
       int[] ch = new int[26];
       for(char ch1 : s.toCharArray())
       {
         ch[ch1-'a']++;
       }
       
       
       int countChar = 0;
       for(int a:ch)
       {
        if(a!=0) countChar++;
       }
       int del = countChar-k;
       if (countChar == k) return 0;
       int countdelChar =0;
       Arrays.sort(ch);
       for(int i=0;i<ch.length;i++)
       {
         if(ch[i]!=0 && del>0)
         {
           countdelChar+=ch[i];
           del--;
         }
       }
       return countdelChar;

    }
}