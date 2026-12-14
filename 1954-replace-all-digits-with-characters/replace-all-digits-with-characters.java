class Solution {
    public String replaceDigits(String s) {
        return digit(0,s);
    }

    public String digit(int i , String s) {
        if(i==s.length()){
            return "";
        }
        char ch = s.charAt(i);
        if(Character.isDigit(ch)){
            ch = (char)((ch-'0') + s.charAt(i-1));
        }
        return ch + digit(i+1,s);
    }
}