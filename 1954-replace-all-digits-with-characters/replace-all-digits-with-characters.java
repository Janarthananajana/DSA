
class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                str.append(s.charAt(i));
            }
            else {
                int number = s.charAt(i) - '0';
                char ch = s.charAt(i - 1);

                str.append((char)(ch + number));
            }
        }

        return str.toString();
    }
}
