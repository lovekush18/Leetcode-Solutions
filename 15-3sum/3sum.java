class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // List<List<Integer>> list = new ArrayList<>();
        // int n = nums.length;
        // for(int i=0;i<n-2;i++){
        //     for(int j=i+1;j<n-1;j++){
        //         for(int k=j+1;k<n;k++){
                    
        //             if(nums[i]+nums[j]+nums[k]==0){
        //                 List<Integer> tem = new ArrayList<>();

        //                 tem.add(nums[i]);
        //                 tem.add(nums[j]);
        //                 tem.add(nums[k]);

        //                 list.add(tem);

        //             }
        //         }
        //     }
        // }
        // return list;

        List<List<Integer>> listt = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        int  n = nums.length;

        for(int i=0;i<n-1;i++){
            HashMap<Integer,Integer> map = new HashMap<>();
          
            for(int j=i+1;j<n;j++){
                int compli = -(nums[i]+nums[j]);
               
                if(map.containsKey(compli)){
                    ArrayList<Integer> list1 = new ArrayList<>();
                    list1.add(nums[j]);
                    list1.add(nums[i]);

                    list1.add(compli);
                    Collections.sort(list1);
                    set.add(list1);

                } 
                map.put(nums[j],j);
                
            }
        }

        List<List<Integer>> list = new ArrayList<>(set);
        for(int i=0;i<list.size();i++){
            listt.add(list.get(i));
        }
        return listt;
    }
}