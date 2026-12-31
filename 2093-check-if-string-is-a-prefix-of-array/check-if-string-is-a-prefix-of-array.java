class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        String[]prefix=new String[n+1];
        prefix[0]="";
        for(int i=0;i<n;i++){
            prefix[i+1]=prefix[i]+words[i];
             if(prefix[i+1].equals(s)){
            return true;
        }
    }
        
          return false;
    }
}