class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map= new HashMap<>();
        int n= nums.length;
        for(int i=0;i<n;i++){
            int key= nums[i];
            if(map.containsKey(key)){
                map.put(key, map.get(key)+1);
            }else{
                map.put(key, 1);
            }
        }
    List<Integer> keys= new ArrayList<>(map.keySet());
    keys.sort((a, b) -> map.get(b) - map.get(a));
    int[]res= new int[k];
    for(int i=0;i<k;i++){
        res[i]= keys.get(i);
    }
    return res;
    }
}