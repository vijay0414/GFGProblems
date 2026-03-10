class Solution {
    public boolean isSubsequence(String s, String t) {
        int c=0;
        int a=0;
        while(c<s.length() && a<t.length())
        {
            if(s.charAt(c)==t.charAt(a))
            {
                c++;
            }
            a++;
        }
        return c==s.length();
    }
}