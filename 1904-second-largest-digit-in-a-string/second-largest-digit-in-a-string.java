class Solution {
    public int secondHighest(String s) {
      int largest=-1,second=-1;
      for(int i=0;i<s.length();i++){
         char ch=s.charAt(i);
         if(!Character.isDigit(ch))  continue;
         int d=ch-'0';
         if(d==largest) continue;
         if(d>largest){
            second=largest;
            largest=d;
         }
         else if(d>second){
            second=d;
         }
      }
      return second;
    }
}