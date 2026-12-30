class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>ans=new ArrayList<>();
      boolean[] on =new boolean[101];
      for(int b:bulbs){
        on[b]= !on[b];
      }
      for(int i=0;i<=100;i++){
        if(on[i]){
            ans.add(i);
        }
      }
      return ans;
    }
}
