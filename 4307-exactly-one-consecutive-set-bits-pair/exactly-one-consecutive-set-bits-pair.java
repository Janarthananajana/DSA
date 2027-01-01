class Solution {
    public boolean consecutiveSetBits(int n) {
        String s = Integer.toBinaryString(n);
        int i=0;
      
        int c = 0;
        while(i<s.length()-1)
        {
           
           if(s.charAt(i)=='1' && s.charAt(i+1)=='1') c++;
            i++;
            
          
           if(c>1) return false;
        }
    
        return c!=0;
    }
}