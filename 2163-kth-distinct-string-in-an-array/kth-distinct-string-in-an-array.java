class Solution {
    public String kthDistinct(String[] arr, int k) {
       HashMap<String,Integer> map = new HashMap<>();
       for(String ch : arr)
       {
           map.put(ch,map.getOrDefault(ch,0)+1);
       }
       
     
      
       for(String str : arr)
       {
         if(map.get(str)==1)
         {
            k--;
            if(k==0) return str;
         }
       }
       return "";
    }
}