class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int j=1;j<s.length();j+=2){
            char prev=s.charAt(j-1);
            int shiftBy=s.charAt(j)-'0';
            char replaced=(char) (prev+shiftBy);
            sb.setCharAt(j,replaced);
        }
        return sb.toString();
    }
}