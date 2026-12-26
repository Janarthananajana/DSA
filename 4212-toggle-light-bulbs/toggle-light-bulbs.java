class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        List<Integer> li = new ArrayList<>();
        for(int a:bulbs)
        {
          arr[a]++;
        }
        for(int i=1;i<=100;i++)
        {
            if(arr[i]%2!=0) li.add(i);
        }
        return li;
    }
}