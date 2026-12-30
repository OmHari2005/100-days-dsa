class Solution {
    public String kthDistinct(String[] arr, int k) {
        for (int i=0;i<arr.length;i++) {
            int cnt=0;

            for (int j=0;j<arr.length;j++) {
                if (arr[i].equals(arr[j])) {
                    cnt++;
                }
            }

            if (cnt==1) {
                k--;
                if (k==0){
                    return arr[i];
                } 
            }
        }
        return "";
    }
}