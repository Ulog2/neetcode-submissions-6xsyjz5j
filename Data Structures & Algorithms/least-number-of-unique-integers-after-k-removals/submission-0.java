class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:arr) map.put(i,map.getOrDefault(i,0)+1);
        int leastNumOfUniqueInts=map.size();
        List<Integer> frequencies=new ArrayList<>(map.values());
        Collections.sort(frequencies);
        for(int freq:frequencies){
            if(freq<=k){
                k-=freq;leastNumOfUniqueInts--;
            }
            else break;
        }
        return leastNumOfUniqueInts;
    }
}
