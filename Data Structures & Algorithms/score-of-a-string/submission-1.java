class Solution {
    public int scoreOfString(String s) {
        int totalSum = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            int asciiOne = s.charAt(i);
            int asciiTwo = s.charAt(i+1);
            totalSum += Math.abs(asciiOne - asciiTwo); 
        }
        return totalSum;
    }
    
}