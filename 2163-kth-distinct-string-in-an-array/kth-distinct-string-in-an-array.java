class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i])){
                int fre = map.get(arr[i]);
                map.put(arr[i],fre+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        ArrayList<String> list = new ArrayList<>(map.keySet());
        for(int i=0;i<list.size();i++){

            if(map.get(list.get(i))==1){
                k--;
            }

            if(k==0){
                return list.get(i);
            }
            
        }
        return "";
        
    }
}