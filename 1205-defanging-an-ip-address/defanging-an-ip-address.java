class Solution {
    public String defangIPaddr(String add) {
        String[] arr = add.split("\\.");
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i<arr.length;i++){
            sb.append(arr[i]);
            if(i<arr.length-1){
                sb.append("[.]");
            }
        }
        return sb.toString();
    }
}