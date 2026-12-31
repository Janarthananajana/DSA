class Solution {
    public String evaluate(String s, List<List<String>> list) {

        StringBuilder str = new StringBuilder();
        StringBuilder str1 = new StringBuilder();

        HashMap<String, String> map = new HashMap<>();

        for(int i = 0; i < list.size(); i++)
        {
            map.put(list.get(i).get(0), list.get(i).get(1));
        }

        int j = 0;

        while(j < s.length())
        {
            if(s.charAt(j) != '(')
            {
                str.append(s.charAt(j));
                j++;
            }
            else
            {
                j++;

                while(s.charAt(j) != ')')
                {
                    str1.append(s.charAt(j));
                    j++;
                }

                if(map.containsKey(str1.toString()))
                {
                    str.append(map.get(str1.toString()));
                }
                else
                {
                    str.append("?");
                }

                str1.setLength(0);
                j++;
            }
        }

        return str.toString();
    }
}