class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i :nums) set.add(i);
        int max=1;
        if(set.isEmpty()) return 0;
        for(int n : nums){
            if(!set.contains(n-1)){
                int current =n;
                int count=1;
                while(set.contains(current+1)){
                    current++;
                    count++;
                }
                max=Math.max(max,count);
            }
            
        }
        return max;
    }
}
