class Solution {
    public int[] twoSum(int[] nums, int target) {
        ArrayList<Integer> list=new ArrayList<>(nums.length);

        
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(nums[i]+nums[j]==target && i!=j){
                    list.add(i);

                }

            }

        }
        int[] ans=new int[list.size()];
        for (int i = 0; i <ans.length; i++){
            ans[i]=list.get(i);
        }
        return ans;
        
    }
}

