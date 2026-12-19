class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str = new StringBuilder();
        boolean flag = false;
        for(String s1 :words)
        {
            str.append(s1);
            if(s.equals(String.valueOf(str)))
            {
                flag=true;
                break;
            }
        }
        return flag;
    }
}