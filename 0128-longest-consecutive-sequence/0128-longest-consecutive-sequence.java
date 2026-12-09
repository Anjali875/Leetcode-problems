class Solution {
    public int longestConsecutive(int[] nums) {
        int n= nums.length;
        HashSet<Integer> set = new HashSet<>();
        for (int x : nums) {
            set.add(x);
        }
        int curr=0;
        int best=0;
        for(int num : set){
            if(!set.contains(num-1)){
                curr=1;
                int x= num;
                while(set.contains(x+1)){
                    x++;
                    curr++;
                }
                best= Math.max(curr, best);
            }
        }
        return best;
    }
}