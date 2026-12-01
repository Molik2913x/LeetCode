class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> meow = new HashSet<>();
        for(int i =0;i<nums.length ; i++){
            if(meow.contains(nums[i])){
                return true;
            }
            else{
            meow.add(nums[i]);
            }
        }
        return false;
    }
}