class Solution {
    public int majorityElement(int[] nums) {
        int maj=nums.length/2;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
            
        }
        for (int num:nums){
            if(map.get(num)>maj){
                return num;
            }
        }
        return -1;
    }
}