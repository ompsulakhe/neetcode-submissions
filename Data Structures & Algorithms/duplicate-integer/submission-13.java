class Solution {

    public boolean hasDuplicate(int[] nums) {
        // HashSet<Integer> tempvar = new HashSet<>();
        // for(int i = 0; i < nums.length; i++){
        //     if(!tempvar.add(nums[i])){
        //         return true;
        //     }
        // }
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++){
            if(nums[i]==nums[i-1]){
                return true;
            }
        }
        return false;
    }
}