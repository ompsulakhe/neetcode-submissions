class Solution {

    public boolean hasDuplicate(int[] nums) {
        // for(int i = 0; i < nums.length; i++){
        //     for(int j = i+1; j < nums.length; j++){
        //         if(nums[i] == nums[j]){
        //             return true;
        //         }
        //     }
        HashSet<Integer> tempvar = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            if(tempvar.contains(nums[i])){
                return true;
            }
            tempvar.add(nums[i]);
        }
        return false;
    }
}