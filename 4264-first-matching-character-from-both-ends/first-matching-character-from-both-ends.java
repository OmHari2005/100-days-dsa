class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int cnt=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                return i;
            }
         }
            return -1;
    }
}