class Solution {

    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> tempvar = new HashSet<>();
        for(int num : nums){
            if(!tempvar.add(num)){
                return true;
            }
        }
        return false;
    }
}