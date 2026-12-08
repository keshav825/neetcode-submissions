class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int num : nums) {
            if (hm.containsKey(num)) {
                int fre = hm.get(num);
                hm.put(num, fre + 1);
            } else {
                hm.put(num, 1);
            }
        }
        for(Map.Entry<Integer,Integer>n:hm.entrySet()){
            if(n.getValue()==1){
                return n.getKey();
            }
        }
        return -1;
    }
}
