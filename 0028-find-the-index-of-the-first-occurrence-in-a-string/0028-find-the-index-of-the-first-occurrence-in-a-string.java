class Solution {
    public int strStr(String haystack, String needle) {
        int n= haystack.length() - needle.length();

        for(int i = 0; i<= n; i++){
            int j ;
            for(j = 0; j < needle.length(); j++){
                if(haystack.charAt(i + j) != needle.charAt(j)) {
                    break;
                }
            }
            if(j == needle.length()){
                return i;
            }
        }
        return -1;
    }
}