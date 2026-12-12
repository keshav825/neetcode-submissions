class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
         HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:nums){
            if(map.containsKey(num)){
                int fre=map.get(num);
                map.put(num,fre+1);
            }else{
                map.put(num,1);
            }
        }
        ArrayList<Integer>ar=new ArrayList<>(map.keySet());
        Collections.sort(ar,(a,b)->map.get(b)-map.get(a));//b-a sort in descending order
        int ans[]=new int [k];
        for(int i=0;i<k;i++){
            ans[i]=ar.get(i);
        }
        return ans;
    }
}
