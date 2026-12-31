class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
      boolean flag = true;
      HashMap<Integer,Integer> map = new HashMap<>();
      for(int a:target)
      {
        map.put(a,map.getOrDefault(a,0)+1);
      }
      for(int a:arr)
      {
        if(map.containsKey(a))
        {
             map.put(a,map.getOrDefault(a,0)-1);
        }
      }
      for(int key:map.keySet())
      {
        if(map.get(key)>0) return false;
      }
      return true;
    }
}