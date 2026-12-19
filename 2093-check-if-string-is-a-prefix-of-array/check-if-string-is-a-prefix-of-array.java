class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int m = s.length();
        int k = 0;
        for(int i = 0;i<n;i++){
            String a = words[i];
            int l = a.length();
            for(int j =0; j<l; j++){
                if(k<m && s.charAt(k)!=a.charAt(j)){
                    return false;
                }
                else{
                    k++;
                }

            }
            if(k==m){
                return true;
            }
        }
        return false;
    }
}