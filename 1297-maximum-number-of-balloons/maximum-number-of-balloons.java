class Solution {
    public int maxNumberOfBalloons(String text) {
        char[] ar = new char[26];
        for(char ch:text.toCharArray())
        {
            ar[ch-'a']++;
        }
        int count=0;
        while(ar['b'-'a']>=1 && ar['a'-'a']>=1 && ar['l'-'a']>=2 && ar['o'-'a']>=2 && ar['n'-'a']>=1 )
        {
             count++;
             ar['b'-'a']--;
             ar['a'-'a']--;
             ar['l'-'a']-=2;
             ar['o'-'a']-=2;
             ar['n'-'a']--;

        }
        return count;
    }
}