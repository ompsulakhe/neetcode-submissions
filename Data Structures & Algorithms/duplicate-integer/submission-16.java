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
// class Solution {

//     public boolean hasDuplicate(int[] nums) {
//         int n = nums.length;
//         if (n < 2) return false;

//         // table size: a power of 2, at least 2n
//         int bits = 33 - Integer.numberOfLeadingZeros(n);
//         int[] table = new int[1 << bits];
//         int mask = table.length - 1;
//         boolean seenZero = false;   // 0 marks an empty slot

//         for (int x : nums) {
//             if (x == 0) {
//                 if (seenZero) return true;
//                 seenZero = true;
//                 continue;
//             }
//             int i = (x * 0x9E3779B9) >>> (32 - bits);  // hash
//             while (table[i] != 0) {
//                 if (table[i] == x) return true;
//                 i = (i + 1) & mask;                    // linear probing
//             }
//             table[i] = x;
//         }
//         return false;
//     }
// }