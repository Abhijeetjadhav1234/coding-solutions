class Solution {
    public int strStr(String haystack, String needle) {

        int h = haystack.length();
        int n = needle.length();

        if(h < n) {
            return -1;
        }

        for(int i = 0; i <= h - n; i++) {

            String ans = haystack.substring(i, i + n);

            if(needle.equals(ans)) {
                return i;
            }
        }

        return -1;
    }
}
