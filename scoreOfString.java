class Solution {
    public int scoreOfString(String s) {
        int sum=0;
        for(int i=1;i<s.length();i++){
            int m=s.charAt(i-1);
            int n=s.charAt(i);
            sum+=Math.abs(n-m);
        }
        return sum;
    }
}