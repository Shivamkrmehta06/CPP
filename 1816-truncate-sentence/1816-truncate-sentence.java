class Solution {
    public String truncateSentence(String s, int k) {
        String[] words=s.split(" ");
        String[] firstK=Arrays.copyOf(words,k);
        return String.join(" ",firstK);
    }
}