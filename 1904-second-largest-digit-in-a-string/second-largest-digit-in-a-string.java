class Solution {
    public int secondHighest(String s) {
        int lar = Integer.MIN_VALUE;
        int seclar = Integer.MIN_VALUE;
        int n = s.length();
        for(int i = 0;i<n;i++){
            char ch = s.charAt(i);
            int a = ch-'0';
            if(Character.isDigit(ch) && a>lar){
                seclar = lar;
                lar = a;
            }
            if(Character.isDigit(ch) && a>seclar && a!=lar){
                seclar = a;
                

            }

        }
        if(seclar==Integer.MIN_VALUE){
            return -1;
        }
        return seclar;
    }
}