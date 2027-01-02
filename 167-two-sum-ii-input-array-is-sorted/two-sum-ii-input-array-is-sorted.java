class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        int n = nums.length;
        int[] arr = new int[2];
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            int com = target-nums[i];
            if(map.containsKey(com)){
                arr[0] = i+1;

                arr[1] = map.get(com);
                Arrays.sort(arr);
                return arr;
            }

            map.put(nums[i],i+1);
        }

        Arrays.sort(arr);
        return arr;
    }
}