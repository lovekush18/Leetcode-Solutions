class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {    
        List<List<Integer>> listu = new ArrayList<>();

        HashSet<List<Integer>> set = new HashSet<>();
        int n = nums.length;
        for(int i=0;i<n-2;i++){
            for(int j=i+1;j<n-1;j++){
                HashMap<Long,Integer> map = new HashMap<>();
                for(int k=j+1;k<n;k++){

                    long comp = (long)target - nums[i]-nums[j]-nums[k];
                   
                    if(map.containsKey(comp)){
                         List<Integer> list = new ArrayList<>();
                        list.add(nums[i]);
                        list.add(nums[j]);
                        list.add(nums[k]);
                        list.add((int)comp);
                        Collections.sort(list);
                        
                        set.add(list);

                    }
                    
                    map.put((long)nums[k],k);

                }
                
            }
        }

        List<List<Integer>> listtt = new ArrayList<>(set);
        for(int i=0;i<listtt.size();i++){
            listu.add(listtt.get(i));
        }
        
        return listu;
    }
}