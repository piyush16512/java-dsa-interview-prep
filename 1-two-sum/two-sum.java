class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];
        for(int i=0; i<=nums.length-1; i++){
            for(int j=0; j<=nums.length-1; j++){
                if(i==j){
                    continue;
                }

                else if(nums[i] + nums[j] == target){
                   // arr = new int[]{i, j};
                    //break;
                    return new int[] {i, j};
                }
            }
            
        }// return arr; 
        return new int[] {-1, -1};
    }
}