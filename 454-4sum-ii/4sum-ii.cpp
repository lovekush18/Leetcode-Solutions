class Solution {
public:
    int fourSumCount(vector<int>& nums1, vector<int>& nums2, vector<int>& nums3, vector<int>& nums4) {
        
        unordered_map<int,int> map;
        for(int i=0;i<nums1.size();i++){
            for(int j=0;j<nums2.size();j++){
                int sum = nums1[i]+nums2[j];

                if(map.find(sum)!=map.end()){
                    map[sum]++;
                }
                else{
                    map[sum] = 1;
                }
            }
        }

        int count = 0;

         for(int i=0;i<nums3.size();i++){
            for(int j=0;j<nums4.size();j++){
                int sum = nums3[i]+nums4[j];
                int com = -sum;
                if(map.find(com)!=map.end()){
                    count+=map[com];
                }
            }
        }

        return count;
    }
};