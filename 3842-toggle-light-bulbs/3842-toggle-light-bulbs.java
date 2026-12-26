class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set= new HashSet<>();
        for(int bulb: bulbs){
            if(!set.contains(bulb)){
                set.add(bulb);
            }else{
                set.remove(bulb);
            }
        }
        List<Integer> result= new ArrayList<>(set);
        Collections.sort(result);  
        return result;
    }
}