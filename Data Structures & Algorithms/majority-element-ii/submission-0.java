class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();

        for(int n: nums){
            map.put(n, map.getOrDefault(n,0)+1);
        }
int n = nums.length/3;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() > n) result.add(entry.getKey());
        }
        return result;
    }
}