class Solution {
    public int minDeletion(String s, int k) {
        HashMap <Character, Integer> map= new HashMap<>();
        int n= s.length();
        int sum = 0;
        for(int i=0;i<n;i++){
            char key= s.charAt(i);
            if(!map.containsKey(key)){
                map.put(key, 1);
            }else{
                map.put(key, map.get(key)+1);
            }
        }
        List<Integer> list = new ArrayList<>(map.values());
        list.sort(null);
        if(map.size()<=k){
            return 0;
        }else{
            int remove = map.size() - k;
            for (int i = 0; i < remove; i++) {
                sum += list.get(i);
            }

        }
        return sum;
    }
}